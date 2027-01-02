package leetcode.p1796;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class SecondHighestTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @CsvSource({
            "95250, 5",
            "0123456789, 8",
            "abc1111, -1",
            "abc11110, 0",
            "abcawsfweb, -1",
            "1, -1",
            "9999, -1"
    })
    void testSecondHighest(String s, int expected) {
        assertThat(underTest.secondHighest(s)).isEqualTo(expected);
    }

}
