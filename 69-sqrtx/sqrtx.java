class Solution {
    public int mySqrt(int x) {
        if(x<2)return x;
        int n=1;
        int low=0;
        int high=x/2;
       while(low<=high){
           int mid=low+(high-low)/2;
           long sq=(long)mid*mid;
           if(sq==x)return mid;
           else if(sq<x){
            low=mid+1;
           }else{
            high=mid-1;
           }
       }
          return high;
    }
}