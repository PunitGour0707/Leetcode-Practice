class Solution {
    public int div(int n){
        int c=0;
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                c++;
                if(i!=n/i)c++;
            }
        }
        return c;
    }
    public int bulbSwitch(int n) {
        // int a=0;
        // for(int i=1;i<=n;i++){
        //     if(div(i)%2!=0)a++;
        // }
        // return a;
        return (int)Math.sqrt(n);
    }
}