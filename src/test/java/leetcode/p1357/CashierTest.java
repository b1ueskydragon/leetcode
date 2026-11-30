package leetcode.p1357;

import org.assertj.core.data.Percentage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CashierTest {

    private static final Percentage PER = Percentage.withPercentage(1e-5);

    @Test
    void testGetBill() {
        final var underTest = new Cashier(
                3,
                50,
                new int[]{1, 2, 3, 4, 5, 6, 7},
                new int[]{100, 200, 300, 400, 300, 200, 100}
        );
        assertThat(underTest.getBill(new int[]{1, 2}, new int[]{1, 2})).isCloseTo(500d, PER);
        assertThat(underTest.getBill(new int[]{3, 7}, new int[]{10, 10})).isCloseTo(4000d, PER);
        // 3rd customer (50% discount)
        assertThat(underTest.getBill(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 1, 1, 1, 1, 1, 1})).isCloseTo(800d, PER);
        assertThat(underTest.getBill(new int[]{4}, new int[]{10})).isCloseTo(4000d, PER);
        assertThat(underTest.getBill(new int[]{7, 3}, new int[]{10, 10})).isCloseTo(4000d, PER);
        // 6th customer (50% discount)
        assertThat(underTest.getBill(new int[]{7, 5, 3, 1, 6, 4, 2}, new int[]{10, 10, 10, 9, 9, 9, 7})).isCloseTo(7350d, PER);
        assertThat(underTest.getBill(new int[]{2, 3, 5}, new int[]{5, 3, 2})).isCloseTo(2500d, PER);
    }

}
