class Solution {
    public int countTriplets(int[] arr) {
        int n=arr.length;
        for(int i=1;i<n;i++){
            arr[i]=arr[i]^arr[i-1];
        }
        int cnt=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j;k<n;k++){
                    int a=0,b=0;
                    if(i>0) a= arr[j-1]^arr[i-1];
                    else if(i==0) a= arr[j-1];
                     b= arr[k]^arr[j-1];
                    if(a==b) cnt++;
                }
            }
        }
        return cnt;
    }
}