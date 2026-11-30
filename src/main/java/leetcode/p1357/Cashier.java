package leetcode.p1357;

class Cashier {

    private final int n;
    private final double discountWeight;
    // The elements in products are unique.
    // 1 <= products.length <= 200
    private final int[] idToCost = new int[201];
    private int customer;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountWeight = 1d * (100 - discount) / 100;
        // prices.length == products.length
        for (int i = 0; i < products.length; i++) {
            this.idToCost[products[i]] = prices[i];
        }
        this.customer = 1;
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        // amount.length == product.length
        for (int i = 0; i < product.length; i++) {
            bill += 1d * idToCost[product[i]] * amount[i];
        }
        return bill * (customer++ % n == 0 ? discountWeight : 1d);
    }
}
