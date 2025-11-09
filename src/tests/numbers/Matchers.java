package numbers;

import java.util.*;
import numbers.Numbers.Pair;

public class Matchers {
    
    // Für findAll Tests
    public static boolean matchIgnoreOrder(Set<Integer> expected, List<Integer> actual) {
        if (expected == null && actual == null) return true;
        if (expected == null || actual == null) return false;
        if (expected.size() != actual.size()) return false;
        
        return expected.containsAll(actual);
    }
    
    // Für findSums Tests - KORRIGIERTE Version
    public static boolean matchIgnoreOrder(int[][] expected, Collection<Pair> actual) {
        if (expected == null && actual == null) return true;
        if (expected == null || actual == null) return false;
        if (expected.length != actual.size()) return false;
        
        // Konvertiere beide zu normalisierten Sets (immer kleinere Zahl zuerst)
        Set<String> expectedNormalized = new HashSet<>();
        for (int[] pair : expected) {
            if (pair.length == 2) {
                int a = Math.min(pair[0], pair[1]);
                int b = Math.max(pair[0], pair[1]);
                expectedNormalized.add(a + "," + b);
            }
        }
        
        Set<String> actualNormalized = new HashSet<>();
        for (Pair pair : actual) {
            int a = Math.min(pair.a(), pair.b());
            int b = Math.max(pair.a(), pair.b());
            actualNormalized.add(a + "," + b);
        }
        
        return expectedNormalized.equals(actualNormalized);
    }
    
    public static boolean matchIgnoreOrder(int[][] expected, Set<Set<Integer>> actual) {
        if (expected == null && actual == null) return true;
    if (expected == null || actual == null) return false;
    if (expected.length != actual.size()) return false;
    
    // Konvertiere beide zu normalisierten Sets
    Set<Set<Integer>> expectedNormalized = new HashSet<>();
    for (int[] set : expected) {
        Set<Integer> normalizedSet = new HashSet<>();
        for (int num : set) {
            normalizedSet.add(num);
        }
        expectedNormalized.add(normalizedSet);
    }
    
    return expectedNormalized.equals(actual);
    }
}