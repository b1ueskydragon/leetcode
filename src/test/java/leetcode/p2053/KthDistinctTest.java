package leetcode.p2053;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class KthDistinctTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testKthDistinct(String[] arr, int k, String expected) {
        assertThat(underTest.kthDistinct(arr, k)).isEqualTo(expected);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of(new String[]{"d", "b", "c", "b", "c", "a"}, 2, "a"),
                Arguments.of(new String[]{"aaa", "aa", "a"}, 1, "aaa"),
                Arguments.of(new String[]{"a", "b", "a"}, 3, "")
        );
    }

}
