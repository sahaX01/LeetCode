class Cashier {
    int n;
    int customerNumber = 0;
    int discount = 0;
    HashMap<Integer,Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i=0; i<products.length; i++){
            int id = products[i];
            int price = prices[i];
            map.put(id, price);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for(int i=0; i<product.length; i++){
            int id = product[i];
            int items = amount[i];
            bill = bill + map.get(id) * items;
        }
        customerNumber++;

        if(customerNumber == n){
            customerNumber = 0;
            return bill * ((100.0 - discount) / 100);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */