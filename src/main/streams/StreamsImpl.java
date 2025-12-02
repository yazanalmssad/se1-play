package streams;

import java.util.*;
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
        // TODO: Implementieren
        return Stream.empty();
    }

    @Override
    public List<Integer> filteredNumbers(String filter, int limit) {
        // TODO: Implementieren
        return List.of();
    }

    @Override
    public List<String> filteredNames(List<String> names, String regex) {
        // TODO: Implementieren
        return List.of();
    }

    @Override
    public List<String> sortedNames(List<String> names, int limit) {
        // TODO: Implementieren
        return List.of();
    }

    @Override
    public List<String> sortedNamesByLength(List<String> names) {
        // TODO: Implementieren
        return List.of();
    }

    @Override
    public long calculateOrderValue(List<Order> orders) {
        // TODO: Implementieren
        return 0L;
    }

    @Override
    public List<Order> sortOrdersByValue(List<Order> orders) {
        // TODO: Implementieren
        return List.of();
    }
}
