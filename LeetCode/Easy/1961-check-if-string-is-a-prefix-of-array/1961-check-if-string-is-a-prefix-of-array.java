class Solution {
    public boolean isPrefixString(String s, String[] arr) {
        int n=arr.length;
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<n;i++){
            sb.append(arr[i]);
            if(sb.toString().equals(s))return true;
        }
        return false;
    }
}