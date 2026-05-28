package org.example;

public class LengthScorer {

    public static final double MAX = 60.0;

    public double score(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Input must not be null");
        }

        int lenA = a.length();
        int lenB = b.length();

        if (lenA == lenB) {
            return MAX;
        }

        int longer = Math.max(lenA, lenB);
        int shorter = Math.min(lenA, lenB);

        // shorter == 0 일 때 longer >= 2*0 이 항상 참이므로 자연스럽게 0점 처리됨
        if (longer >= 2 * shorter) {
            return 0.0;
        }

        int gap = longer - shorter;
        return (1.0 - (double) gap / shorter) * MAX;
    }
}
