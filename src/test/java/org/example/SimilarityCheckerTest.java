package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimilarityCheckerTest {

    private SimilarityChecker checker;

    @BeforeEach
    void setUp() {
        checker = new SimilarityChecker();
    }

    // #1 완전 동일 → 100점
    @Test
    void identical_returns100() {
        assertEquals(100.0, checker.similarity("ABC", "ABC"), 1e-9);
    }

    // #2 양쪽 빈 문자열 → 100점 (정책: 60 + 40)
    @Test
    void bothEmpty_returns100() {
        assertEquals(100.0, checker.similarity("", ""), 1e-9);
    }

    // #3 길이 동일 + 알파벳 완전 다름 → 60 + 0 = 60점
    @Test
    void sameLengthDifferentAlphabet_returns60() {
        assertEquals(60.0, checker.similarity("ABC", "XYZ"), 1e-9);
    }

    // #4 길이 다름(부분 점수) + 알파벳 동일 집합 → 40 + 40 = 80점
    // "ABC" vs "ABCC": length=(1-1/3)*60=40, alphabet={A,B,C}=={A,B,C}→40
    @Test
    void partialLengthSameAlphabet_returns80() {
        assertEquals(80.0, checker.similarity("ABC", "ABCC"), 1e-9);
    }

    // #5 길이 2배 차이 + 알파벳 일부 일치 → 0 + (1/4)*40 = 10점
    // "A" vs "ABCD": length=0, alphabet: same={A}, total={A,B,C,D} → (1/4)*40=10
    @Test
    void doubleLengthPartialAlphabet_returns10() {
        assertEquals(10.0, checker.similarity("A", "ABCD"), 1e-9);
    }

    // #6 null 입력 → IllegalArgumentException 위임
    @Test
    void nullInput_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> checker.similarity(null, "A"));
        assertThrows(IllegalArgumentException.class, () -> checker.similarity("A", null));
    }
}
