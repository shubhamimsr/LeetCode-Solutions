class Cashier {
    private int customerId;
    private int n;
    private int discount;
    private Map<Integer, Integer> map;
    private int products[];
    private int prices[];
    
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.customerId = 0;
        map = new HashMap<>();
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;


        for(int i=0; i<products.length; i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0.0;
        customerId++;
        
        for(int i=0; i<product.length; i++){
            int productId = product[i];
            int quantity = amount[i];

            bill += quantity * map.get(productId);
        }
        
        double billWithDiscout = 0.0;
        if(customerId % n == 0){
            // System.out.println(customerId);
            billWithDiscout = bill * (1 - discount * 0.01);     //optimized the discount formula
            return billWithDiscout;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */