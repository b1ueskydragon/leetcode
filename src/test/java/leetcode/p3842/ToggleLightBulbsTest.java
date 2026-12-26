package leetcode.p3842;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class ToggleLightBulbsTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @MethodSource("testSource")
    void testToggleLightBulbs(List<Integer> bulbs, List<Integer> expected) {
        assertThat(underTest.toggleLightBulbs(bulbs)).isEqualTo(expected);
    }

    static Stream<Arguments> testSource() {
        return Stream.of(Arguments.of(List.of(1, 3, 4, 5, 6, 7, 100, 2, 3, 5, 4, 6, 3, 6, 4, 5, 100, 6, 7, 8, 99, 100, 1, 2, 99), List.of(3, 4, 5, 8, 100)), Arguments.of(List.of(100), List.of(100)));
    }

}
