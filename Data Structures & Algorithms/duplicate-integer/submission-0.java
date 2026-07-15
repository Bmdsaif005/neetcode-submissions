
class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        boolean dup = false;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(nums[i])){
                dup = true;
                return dup;
            }
            else
            map.put(nums[i],i);
        }
        return dup;
    }
}