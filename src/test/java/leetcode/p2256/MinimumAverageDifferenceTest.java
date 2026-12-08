package leetcode.p2256;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class MinimumAverageDifferenceTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testMinimumAverageDifference(int[] nums, int index) {
        assertThat(underTest.minimumAverageDifference(nums)).isEqualTo(index);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of(new int[]{2, 5, 3, 9, 5, 3}, 3),
                Arguments.of(new int[]{0}, 0),
                Arguments.of(new int[]{95510, 97744, 100000, 90781, 97434, 91597, 98197, 100000, 97013, 92415, 95145, 96661, 96147, 94660}, 3)
        );
    }

}
