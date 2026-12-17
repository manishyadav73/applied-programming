class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int n=-1;
        for(int num:arr){
            if( map.get(num)==num){
                n=Math.max(num,n);
            }
        }
        
        return n;
    }
}