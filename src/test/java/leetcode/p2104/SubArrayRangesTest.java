package leetcode.p2104;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class SubArrayRangesTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testSubArrayRanges(int[] nums, long sum) {
        assertThat(underTest.subArrayRanges(nums)).isEqualTo(sum);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3}, 4),
                Arguments.of(new int[]{1, 3, 3}, 4),
                Arguments.of(new int[]{4, -2, -3, 4, 1}, 59),
                Arguments.of(new int[]{3, 2, 4, 5, 3, 2, 1}, 54),
                Arguments.of(new int[]{3, 5, 1, 4, 2, 3}, 48),
                Arguments.of(new int[]{1000000000, -1000000000, -1000000000, -1000000000, -1000000000, 1000000000, 1000000000, 1000000000, 1000000000, 1000000000, 1000000000, 1000000000, -1000000000}, 102000000000L)
        );
    }

}
