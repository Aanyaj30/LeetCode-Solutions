// ==========================================================
// 1357. Apply Discount Every n Orders
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 131 ms (Beats 26%)
// Memory     : 85.7 MB (Beats 72%)
// Link       : https://leetcode.com/problems/apply-discount-every-n-orders/
// ==========================================================

class Cashier {
    HashMap<Integer, Integer> map;
    int n, discount, count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        map = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += map.get(product[i]) * amount[i];
        }
        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }
        return bill;
    }
}