package org.example;

public class SimilarityChecker {

    private final LengthScorer lengthScorer = new LengthScorer();
    private final AlphabetScorer alphabetScorer = new AlphabetScorer();

    public double similarity(String a, String b) {
        return lengthScorer.score(a, b) + alphabetScorer.score(a, b);
    }
}
