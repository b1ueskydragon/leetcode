package leetcode.p3545;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class MinDeletionTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @CsvSource({
            "abc, 2, 1",
            "aabb, 2, 0",
            "yyyzz, 1, 2",
            "abzhhaqg, 4, 2",
            "abaaaaacaaaaba, 2, 1"
    })
    void testMinDeletion(String s, int k, int expected) {
        assertThat(underTest.minDeletion(s, k)).isEqualTo(expected);
    }
}
