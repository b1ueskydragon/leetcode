package leetcode.p2295;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class ArrayChangeTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testArrayChange(int[] nums, int[][] operations, int[] expected) {
        assertThat(underTest.arrayChange(nums, operations)).isEqualTo(expected);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of(
                        new int[]{1, 2, 4, 6},
                        new int[][]{{1, 3}, {4, 7}, {6, 1}},
                        new int[]{3, 2, 7, 1}
                ),
                Arguments.of(
                        new int[]{1, 2},
                        new int[][]{{1, 3}, {2, 1}, {3, 2}, {2, 1000000}, {1000000, 999}, {999, 1000000}, {1, 99999}},
                        new int[]{1000000, 99999}
                )
        );
    }

}
