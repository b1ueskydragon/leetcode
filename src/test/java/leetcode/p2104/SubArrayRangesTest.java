package leetcode.p2104;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class SubArrayRangesTest {

    private SolutionV1 v1;
    private SolutionV2 v2;

    @BeforeEach
    void setUp() {
        v1 = new SolutionV1();
        v2 = new SolutionV2();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testV1(int[] nums, long sum) {
        assertThat(v1.subArrayRanges(nums)).isEqualTo(sum);
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testV2(int[] nums, long sum) {
        assertThat(v2.subArrayRanges(nums)).isEqualTo(sum);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3}, 4),
                Arguments.of(new int[]{1, 3, 3}, 4),
                Arguments.of(new int[]{4, -2, -3, 4, 1}, 59),
                Arguments.of(new int[]{3, 2, 4, 5, 3, 2, 1}, 54),
                Arguments.of(new int[]{3, 5, 1, 4, 2, 3}, 48),
                Arguments.of(new int[]{1000000000, -1000000000, -1000000000, -1000000000, -1000000000, 1000000000, 1000000000, 1000000000, 1000000000, 1000000000, 1000000000, 1000000000, -1000000000}, 102000000000L),
                Arguments.of(new int[]{2, 1, 3}, 5),
                Arguments.of(new int[]{3, 5, 1, 6, 2, 3}, 64)
        );
    }

}
