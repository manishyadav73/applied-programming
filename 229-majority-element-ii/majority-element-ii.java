class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer>list=new ArrayList<>();
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int m:map.keySet()){
            if(map.get(m)>nums.length/3){
                list.add(m);
            }
        }
        return list;
    }
}