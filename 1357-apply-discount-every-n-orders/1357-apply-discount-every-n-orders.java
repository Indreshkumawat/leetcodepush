class Cashier {
    int n;
    int discount;
    int []products;
    int []prices;
    int count = 0;
    Map<Integer,Integer> mp;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        mp = new HashMap<>();
        for(int i = 0;i<products.length;i++){
            mp.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for(int i = 0;i<product.length;i++){
            bill += amount[i]*mp.get(product[i]);
        }
        if(count == n){
            bill = bill * ((100.0 - discount) / 100.0);
            count = 0;
        }

        return bill;

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */