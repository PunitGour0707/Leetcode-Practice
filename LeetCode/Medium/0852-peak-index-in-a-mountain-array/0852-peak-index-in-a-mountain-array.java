class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n=arr.length;
        int low=0,high=n-1,mid;
        while(low<=high){
            mid=low+(high-low)/2;
            if(mid==0) low+=1;
            else if(mid==n-1) high-=1;
            else if( arr[mid-1] <arr[mid] && arr[mid]<arr[mid+1] ){
                low=mid+1;
            }
            else if(arr[mid-1] >arr[mid] && arr[mid]>arr[mid+1] ){
                high=mid-1;
            }
            else{
                return mid;
            }
        }
        return 0;
    }
}