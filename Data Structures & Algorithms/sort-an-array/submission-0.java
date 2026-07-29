class Solution {
    public int[] sortArray(int[] nums) {
        int[] ans=new int[nums.length];
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            ans[i]=nums[i];
        }
        return ans;
    }
}