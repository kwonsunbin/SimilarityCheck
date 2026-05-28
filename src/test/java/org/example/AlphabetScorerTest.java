package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlphabetScorerTest {

    private AlphabetScorer scorer;

    @BeforeEach
    void setUp() {
        scorer = new AlphabetScorer();
    }

    // #1 동일한 알파벳 집합 → 40점
    @Test
    void sameAlphabetSet_returns40() {
        assertEquals(40.0, scorer.score("ABC", "ABC"), 1e-9);
    }

    // #2 대소문자 무관 (toUpperCase 적용) → 40점
    @Test
    void caseInsensitive_returns40() {
        assertEquals(40.0, scorer.score("abc", "ABC"), 1e-9);
    }

    // #3 완전히 다른 알파벳 집합 → 0점
    @Test
    void noCommonLetters_returns0() {
        assertEquals(0.0, scorer.score("AB", "CD"), 1e-9);
    }

    // #4 부분 일치: same=1, total=3 → (1/3) * 40 ≈ 13.333
    @Test
    void partialScore_same1_total3() {
        assertEquals(40.0 / 3, scorer.score("AB", "BC"), 1e-9);
    }

    // #5 부분 일치: same=3, total=5 → (3/5) * 40 = 24.0
    @Test
    void partialScore_same3_total5() {
        assertEquals(24.0, scorer.score("ABCD", "ABCE"), 1e-9);
    }

    // #6 중복 문자는 집합에서 1개로 카운트 → AABB와 AB는 동일 집합 → 40점
    @Test
    void duplicateLettersCountOnce_returns40() {
        assertEquals(40.0, scorer.score("AABB", "AB"), 1e-9);
    }

    // #7 부분집합: same=1, total=2 → (1/2) * 40 = 20.0
    @Test
    void partialScore_same1_total2() {
        assertEquals(20.0, scorer.score("A", "AB"), 1e-9);
    }

    // #8 비알파벳 문자(숫자, 공백, 특수문자) 무시
    @Test
    void nonAlphaCharsIgnored() {
        assertEquals(40.0, scorer.score("ABC123!", "ABC"), 1e-9);
    }

    // #9 양쪽 빈 문자열 (공집합 == 공집합) → 40점
    @Test
    void bothEmpty_returns40() {
        assertEquals(40.0, scorer.score("", ""), 1e-9);
    }

    // #10 한쪽만 알파벳 없음 (공집합 vs 비공집합) → 0점
    @Test
    void oneEmptyAlphabetSet_returns0() {
        assertEquals(0.0, scorer.score("", "A"), 1e-9);
        assertEquals(0.0, scorer.score("A", ""), 1e-9);
    }

    // #11 인자 순서 무관 (대칭성)
    @Test
    void symmetry() {
        assertEquals(scorer.score("ABC", "ABD"), scorer.score("ABD", "ABC"), 1e-9);
        assertEquals(scorer.score("XY", "AB"), scorer.score("AB", "XY"), 1e-9);
    }

    // #12 null 입력 → IllegalArgumentException
    @Test
    void nullInput_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> scorer.score(null, "A"));
        assertThrows(IllegalArgumentException.class, () -> scorer.score("A", null));
    }
}
