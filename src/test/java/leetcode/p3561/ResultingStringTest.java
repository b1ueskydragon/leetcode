package leetcode.p3561;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class ResultingStringTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @CsvSource({
            "abc, c",
            "adcb, ''",
            "zadb, db",
            "abaaabbb, ''",
            "abacabcb, ac ",
            "abaaabcb, aa",
            "bababababcbbaaabbbcbcbcbcbbbccbbccbababababcbbaaabbbcbcbcbcbbbccbbccbababababcbbaaabbbcbcbcbcbbbccbbccbababababcbbaaabbbcbcbcbcbbbccbbccbababababcbbaaabbbcbcbcbcbbbccbbccbababababcbbaaabbbcbcbcbcbbbccbbccbazbabababcbbaaabbbcbcbcbcbbbccbbccbababababcbbaaabbbcbcbcbcbbbccbbcc, bbbbbbbbbbbbbbbbb",
            "baaaaaaaaaaaaaaaaaaaaaaaaaaaaaaz, aaaaaaaaaaaaaaaaaaaaaaaaaaaa"
    })
    void testResultingString(String s, String result) {
        assertThat(underTest.resultingString(s)).isEqualTo(result);
    }
}
