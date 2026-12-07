package leetcode.p2086;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class MinimumBucketsTest {

    private Solution underTest;

    @BeforeEach
    void setUp() {
        underTest = new Solution();
    }

    @ParameterizedTest
    @CsvSource({
            "H..H, 2",
            ".H.H., 1",
            ".HHH., -1",
            "....HH, -1",
            "H, -1",
            "., 0",
            ".H..HH.H.H, 4",
            "HHH...H.H.HH.H, -1",
            ".H.H.H.H.H.H.H.H, 4",
            ".H.H.H.H.H.H.H.H., 4",
            ".H.H.H.H.H.H.H.H......H, 5",
            ".H.H.H.H.H.H.H.H......H....HHH, -1"
    })
    void testMinimumBuckets(String hamsters, int buckets) {
        assertThat(underTest.minimumBuckets(hamsters)).isEqualTo(buckets);
    }

}
