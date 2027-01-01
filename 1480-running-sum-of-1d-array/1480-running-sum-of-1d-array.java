class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;

        int prev[]=new int[n];

        prev[0]=nums[0];

        for(int i=1;i<n;i++){
            prev[i]=prev[i-1]+nums[i];
        }
        return prev;
        
    }
}