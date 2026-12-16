package leetcode.p3738;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class LongestSubarrayTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testLongestSubarray(int[] nums, int maxLen) {
        assertThat(underTest.longestSubarray(nums)).isEqualTo(maxLen);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 1, 2}, 4),
                Arguments.of(new int[]{1, 2, 3, 1, 4}, 5),
                Arguments.of(new int[]{1, 2, 3, 1, -1}, 4),
                Arguments.of(new int[]{2, 2, 2, 2, 2}, 5),
                Arguments.of(new int[]{6, -4, -1, -1}, 4),
                Arguments.of(new int[]{3, -4, -2}, 3),
                Arguments.of(new int[]{1, 4, -2, 7, 9}, 5),
                Arguments.of(new int[]{100}, 1),
                Arguments.of(new int[]{-837461920, 192837465, 564738291, -728391045, 102938475, -918273645, 48392017, -564738291, 827364910, -192837465, 0, 837461920}, 5),
                Arguments.of(new int[]{-192837465, 564738291, -827364910, 918273645, -384756192, 728391045, -102938475, 48392017, 837461920, -564738291, 192837465, -918273645}, 5)
        );
    }

}
