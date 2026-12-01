class Cashier {
    int person=0;
    int n=1;
    double discount;
    HashMap<Integer,Integer> map=new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=((double)(100-discount))/100;
        int size=products.length;
        for(int i=0;i<size;i++)
        {
            this.map.put(products[i],prices[i]);
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        double actualbill=0;
        this.person++;
        for(int i=0;i<product.length;i++)
        {
            actualbill+=(map.get(product[i])*amount[i]);
        }
        return (person%n==0)?actualbill*discount:actualbill;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */