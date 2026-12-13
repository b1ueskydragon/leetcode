package leetcode.p1844;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class ReplaceDigitsTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @CsvSource({
            "a1c1e1, abcdef",
            "a1b2c3d4e, abbdcfdhe"
    })
    void testReplaceDigits(String s, String replaced) {
        assertThat(underTest.replaceDigits(s)).isEqualTo(replaced);
    }

}
