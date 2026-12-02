class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        ArrayList<Integer>list=new ArrayList<>(map.keySet());
        Collections.sort(list,(a,b)->map.get(a)-map.get(b));
         int arr[]=new int[k];
         int p=list.size()-1;
         while(k>0){
            k--;
            arr[k]=list.get(p);
            p--;
         }

       return arr;
    }
}