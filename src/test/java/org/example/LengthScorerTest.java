package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LengthScorerTest {

    private LengthScorer scorer;

    @BeforeEach
    void setUp() {
        scorer = new LengthScorer();
    }

    // #1 길이가 같으면 60점
    @Test
    void sameLength_returns60() {
        assertEquals(60.0, scorer.score("ABC", "ABC"), 1e-9);
    }

    // #2 양쪽 빈 문자열 (0 == 0) → 60점
    @Test
    void bothEmpty_returns60() {
        assertEquals(60.0, scorer.score("", ""), 1e-9);
    }

    // #3 한쪽만 빈 문자열 → 한쪽 길이가 0이면 2배 이상 조건 해당 → 0점
    @Test
    void oneEmpty_returns0() {
        assertEquals(0.0, scorer.score("", "A"), 1e-9);
        assertEquals(0.0, scorer.score("A", ""), 1e-9);
    }

    // #4 정확히 2배 차이 (경계값 — 0점 규칙)
    @Test
    void exactlyTwiceLength_returns0() {
        assertEquals(0.0, scorer.score("AB", "ABCD"), 1e-9);
    }

    // #5 2배 초과
    @Test
    void moreThanTwiceLength_returns0() {
        assertEquals(0.0, scorer.score("A", "ABC"), 1e-9);
    }

    // #6 부분 점수: gap=1, short=3 → (1 - 1/3) * 60 = 40.0
    @Test
    void partialScore_gap1_short3() {
        assertEquals(40.0, scorer.score("ABC", "ABCD"), 1e-9);
    }

    // #7 부분 점수: gap=1, short=4 → (1 - 1/4) * 60 = 45.0
    @Test
    void partialScore_gap1_short4() {
        assertEquals(45.0, scorer.score("ABCD", "ABCDE"), 1e-9);
    }

    // #8 부분 점수: gap=1, short=2 → (1 - 1/2) * 60 = 30.0
    @Test
    void partialScore_gap1_short2() {
        assertEquals(30.0, scorer.score("AB", "ABC"), 1e-9);
    }

    // #9 인자 순서 무관 (대칭성)
    @Test
    void symmetry() {
        assertEquals(scorer.score("ABC", "ABCD"), scorer.score("ABCD", "ABC"), 1e-9);
        assertEquals(scorer.score("A", "ABCDE"), scorer.score("ABCDE", "A"), 1e-9);
    }

    // #10 null 첫 번째 인자 → IllegalArgumentException
    @Test
    void nullFirstArg_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> scorer.score(null, "A"));
    }

    // #11 null 두 번째 인자 → IllegalArgumentException
    @Test
    void nullSecondArg_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> scorer.score("A", null));
    }
}
