class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int l=-1;
        int sl=-1;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
              int x=c-'0';
              if(x>l){
                sl=l;
                l=x;
              }
              else if(x!=l &&x>sl){
                sl=x;
              }
            }
        }
        return sl;
    }
}