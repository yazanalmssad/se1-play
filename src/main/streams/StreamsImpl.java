package streams;

import java.util.*;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsImpl implements Streams {

    private final Random random = new Random();

    @Override
    public Stream<Integer> tenRandomNumbers() {
        // Erste Implementierung - wir werden sie gleich verbessern
        return Stream.generate(() -> random.nextInt(1000))
                .limit(10);
    }

    @Override
    public Stream<Integer> tenEvenRandomNumbers() {
        return random.ints(0, 1000) // Unendlicher Stream von Ints [0, 1000)
                .filter(n -> n % 2 == 0) // Nur gerade Zahlen
                .limit(10) // Auf 10 begrenzen
                .boxed(); // IntStream → Stream<Integer>
    }

    @Override
    public Stream<Integer> tenSortedEvenRandomNumbers() {
        return random.ints(0, 1000) // Unendlicher Stream [0, 1000)
                .filter(n -> n % 2 == 0) // Nur gerade Zahlen
                .distinct() // Keine Duplikate
                .limit(10) // Auf 10 begrenzen
                .sorted() // Aufsteigend sortieren
                .boxed(); // IntStream → Stream<Integer>
    }

    @Override
    public List<Integer> filteredNumbers(String filter, int limit) {
        // 1. Parameter validieren
        if (filter == null || filter.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    String.format("filter null, empty or unknown: \"%s\"", filter));
        }

        if (limit < 0) {
            throw new IllegalArgumentException(
                    String.format("negative limit: %d", limit));
        }

        // 2. Filter-Funktion holen
        Function<Integer, Boolean> filterFunction = filterFunctions.get(filter);
        if (filterFunction == null) {
            throw new IllegalArgumentException(
                    String.format("filter null, empty or unknown: \"%s\"", filter));
        }

        // 3. Stream mit distinct() für prime3
        Stream<Integer> stream = random.ints(0, 1000)
                .boxed()
                .filter(filterFunction::apply);

        // Für prime3 distinct() hinzufügen (sonst bekommen wir Duplikate)
        if ("prime3".equals(filter)) {
            stream = stream.distinct();
        }

        return stream.limit(limit)
                .collect(Collectors.toList());
    }

    @Override
    public List<String> filteredNames(List<String> names, String regex) {
        // Parameter validieren
        if (names == null || regex == null) {
            throw new IllegalArgumentException("names or regex argument is null.");
        }
        if (regex.isEmpty()) {
            throw new IllegalArgumentException("regex must not be empty");
        }

        // Pattern kompilieren
        Pattern pattern = Pattern.compile(regex);

        // Filtern
        return names.stream()
                .filter(name -> pattern.matcher(name).find())
                .collect(Collectors.toList());
    }

    @Override
    public List<String> sortedNames(List<String> names, int limit) {
        // Parameter validieren - EXAKT wie in Tests erwartet
        if (names == null) {
            throw new IllegalArgumentException("names argument is null.");
        }
        if (limit < 0) {
            throw new IllegalArgumentException(
                    String.format("limit argument is negative: %d.", limit));
        }

        // Alphabetisch sortieren und auf limit begrenzen
        return names.stream()
                .sorted() // Natural order (alphabetisch)
                .limit(limit) // Auf Anzahl limit begrenzen
                .collect(Collectors.toList());
    }

    @Override
    public List<String> sortedNamesByLength(List<String> names) {
        // Parameter validieren
        if (names == null) {
            throw new IllegalArgumentException("names argument is null.");
        }

        // Sortieren: zuerst nach Länge, dann alphabetisch bei gleicher Länge
        return names.stream()
                .sorted(Comparator
                        .comparingInt(String::length) // Primär: Länge
                        .thenComparing(Comparator.naturalOrder())) // Sekundär: alphabetisch
                .collect(Collectors.toList());
    }

    @Override
    public long calculateOrderValue(List<Order> orders) {
        // Parameter validieren
        if (orders == null) {
            throw new IllegalArgumentException("orders argument is null.");
        }

        // Gesamtwert berechnen: Einheiten × Stückpreis für jede Bestellung
        return orders.stream()
                .mapToLong(order -> order.units() * order.unitPrice())
                .sum();
    }

    @Override
    public List<Order> sortOrdersByValue(List<Order> orders) {
        // Parameter validieren
        if (orders == null) {
            throw new IllegalArgumentException("orders argument is null.");
        }

        // Nach Bestellwert sortieren (höchster zuerst = absteigend)
        return orders.stream()
                .sorted(Comparator
                        .comparingLong((Order order) -> order.units() * order.unitPrice())
                        .reversed()) // .reversed() für absteigende Sortierung
                .collect(Collectors.toList());
    }
}
