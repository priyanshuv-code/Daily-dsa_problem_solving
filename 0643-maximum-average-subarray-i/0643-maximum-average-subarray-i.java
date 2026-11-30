class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int ans=Integer.MIN_VALUE;
        int i=0;
        int j=0;
        int sum=0;
        while(j<nums.length){
            sum+=nums[j];
            if(j-i+1>k){
                sum-=nums[i];
                i++;
            }
            if(j-i+1==k)ans=Math.max(ans,sum);
            j++;
        }
        return (double)ans/k;
    }
}