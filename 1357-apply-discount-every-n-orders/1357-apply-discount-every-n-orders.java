class Cashier {
    int n;
    int d;
    Map<Integer,Integer> mp;
     int cno=0;
    public Cashier(int n, int d, int[] prod, int[] pri) {
        this.n=n;
        this.d=d;
        mp=new HashMap<>();
        for(int i=0;i<prod.length;i++){
            mp.put(prod[i],pri[i]);
        }
    }
    
    public double getBill(int[] prod, int[] a) {
        int ans=0;
        for(int i=0;i<a.length;i++){
            int p=prod[i];
            int am=a[i];
            ans+=(mp.get(p)*am);
        }
        cno++;
        if(cno%n==0){
          return ((double)ans*((double)(100-d)/100.00));
        }
        
        return (double)(ans);
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */