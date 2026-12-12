package leetcode.p3732;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class MaxProductTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testMaxProduct(int[] nums, long maxProduct) {
        assertThat(underTest.maxProduct(nums)).isEqualTo(maxProduct);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of(new int[]{-5, 7, 0}, 3500000),
                Arguments.of(new int[]{-4, -2, -1, -3}, 1200000),
                Arguments.of(new int[]{0, 10, 0}, 0),
                Arguments.of(new int[]{100000, 100000, 0, -100000}, 1000000000000000L),
                Arguments.of(new int[]{100000, -100000, -100000}, 1000000000000000L)
        );
    }

}
