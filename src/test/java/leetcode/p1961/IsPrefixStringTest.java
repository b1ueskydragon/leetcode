package leetcode.p1961;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class IsPrefixStringTest {

    private SolutionV1 v1;
    private SolutionV2 v2;

    @BeforeEach
    void setUp() {
        v1 = new SolutionV1();
        v2 = new SolutionV2();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testV1(String s, String[] words, boolean expected) {
        assertThat(v1.isPrefixString(s, words)).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testV2(String s, String[] words, boolean expected) {
        assertThat(v2.isPrefixString(s, words)).isEqualTo(expected);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of("iloveleetcode", new String[]{"i", "love", "leetcode", "apples"}, true),
                Arguments.of("iloveleetcode", new String[]{"apples", "i", "love", "leetcode"}, false),
                Arguments.of("a", new String[]{"aa", "aaaa", "banana"}, false),
                Arguments.of("ccccccccc", new String[]{"c", "cc"}, false),
                Arguments.of("z", new String[]{"z"}, true),
                Arguments.of("aaaaaaa", new String[]{"aaaaaaa"}, true)
        );
    }

}
