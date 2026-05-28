package org.example;

import java.util.HashSet;
import java.util.Set;

public class AlphabetScorer {

    public static final double MAX = 40.0;

    public double score(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Input must not be null");
        }

        Set<Character> setA = uppercaseLetterSet(a);
        Set<Character> setB = uppercaseLetterSet(b);

        if (setA.equals(setB)) {
            return MAX;
        }

        Set<Character> union = new HashSet<>(setA);
        union.addAll(setB);

        Set<Character> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);

        int totalCnt = union.size();
        int sameCnt = intersection.size();

        if (sameCnt == 0) {
            return 0.0;
        }

        return ((double) sameCnt / totalCnt) * MAX;
    }

    private Set<Character> uppercaseLetterSet(String s) {
        Set<Character> set = new HashSet<>();
        for (char c : s.toUpperCase().toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                set.add(c);
            }
        }
        return set;
    }
}
