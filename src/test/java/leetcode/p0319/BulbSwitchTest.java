package leetcode.p0319;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class BulbSwitchTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "4, 2",
            "8, 2",
            "9, 3",
            "10, 3",
            "11, 3",
            "12, 3",
            "13, 3",
            "14, 3",
            "15, 3",
            "16, 4",
            "1000000000, 31622",
            "9182987, 3030"
    })
    void testBulbSwitch(int n, int ons) {
        assertThat(underTest.bulbSwitch(n)).isEqualTo(ons);
    }

}
