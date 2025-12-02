package numbers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class NumbersImpl implements Numbers {

    // Singleton-Instanz
    private static NumbersImpl instance;

    // Privater Konstruktor für Singleton
    private NumbersImpl() {
    }

    // Statische Methode zur Rückgabe der Singleton-Instanz
    static NumbersImpl getInstance() {
        if (instance == null) {
            instance = new NumbersImpl();
        }
        return instance;
    }

    // Aufgabe 1: Summe aller Zahlen
    @Override
    public long sum(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        long total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    // Aufgabe 2: Summe der positiven geraden Zahlen
    @Override
    public long sum_positive_even_numbers(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        long sum = 0;
        for (int num : numbers) {
            if (num > 0 && num % 2 == 0) {
                sum += num;
            }
        }
        return sum;
    }

    // Aufgabe 3: Rekursive Summe
    @Override
    public long sum_recursive(int[] numbers, int i) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        if (i >= numbers.length)
            return 0;
        return numbers[i] + sum_recursive(numbers, i + 1);
    }

    // Aufgabe 4: Erste Position finden
    @Override
    public int findFirst(int[] numbers, int x) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x)
                return i;
        }
        return -1;
    }

    // Aufgabe 5: Letzte Position finden
    @Override
    public int findLast(int[] numbers, int x) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        for (int i = numbers.length - 1; i >= 0; i--) {
            if (numbers[i] == x)
                return i;
        }
        return -1;
    }

    // Aufgabe 6: Alle Positionen finden
    @Override
    public List<Integer> findAll(int[] numbers, int x) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) {
                result.add(i);
            }
        }
        return result;
    }

    // Aufgabe 7: Zahlenpaare finden die sich zur Summe addieren
    @Override
    public Set<Pair> findSums(int[] numbers, int sum) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        
        Set<Pair> result = new HashSet<>();
        Set<Integer> seen = new HashSet<>();
        
        for (int number : numbers) {
            int complement = sum - number;
            if (seen.contains(complement)) {
                // Füge Paar in konsistenter Reihenfolge hinzu
                int a = Math.min(number, complement);
                int b = Math.max(number, complement);
                result.add(new Pair(a, b));
            }
            seen.add(number);
        }
        
        return result;
    }

    // Aufgabe 8: Alle Kombinationen finden die sich zur Summe addieren
    @Override
    public Set<Set<Integer>> findAllSums(int[] numbers, int sum) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        
        Set<Set<Integer>> result = new HashSet<>();
        List<Integer> filtered = new ArrayList<>();
        
        // Filter und sortiere Zahlen
        for (int num : numbers) {
            if (num <= sum) {
                filtered.add(num);
            }
        }
        Collections.sort(filtered);
        
        int[] arr = filtered.stream().mapToInt(i -> i).toArray();
        backtrack(arr, sum, 0, new ArrayList<>(), result);
        
        return result;
    }

    // Backtracking-Hilfsmethode für findAllSums
    private void backtrack(int[] numbers, int target, int index, 
                          List<Integer> current, Set<Set<Integer>> result) {
        if (target < 0) return;
        if (target == 0) {
            result.add(new HashSet<>(current));
            return;
        }
        
        for (int i = index; i < numbers.length; i++) {
            if (numbers[i] > target) break;
            
            current.add(numbers[i]);
            backtrack(numbers, target - numbers[i], i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}