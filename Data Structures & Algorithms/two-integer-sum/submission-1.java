class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> cmap = new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            int comp=target-nums[i];
            if(cmap.containsKey(comp)){
                return new int[]{cmap.get(comp),i};
            }
            cmap.put(nums[i],i);
        }
        return new int[]{};
        
    }
}
