package leetcode.p1791;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class FindCenterTest {

    private SolutionV1 v1;
    private SolutionV2 v2;

    @BeforeEach
    void setUp() {
        v1 = new SolutionV1();
        v2 = new SolutionV2();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testV1(int[][] edges, int center) {
        assertThat(v1.findCenter(edges)).isEqualTo(center);
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testV2(int[][] edges, int center) {
        assertThat(v2.findCenter(edges)).isEqualTo(center);
    }


    static Stream<Arguments> testSource() {
        return Stream.of(
                Arguments.of(
                        new int[][]{{1, 2}, {5, 1}, {1, 3}, {1, 4}, {6, 1}, {7, 1}},
                        1
                )
        );
    }

}
