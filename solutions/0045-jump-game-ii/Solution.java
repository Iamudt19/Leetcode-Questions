class Solution {
    public int jump(int[] nums) {
        int s=0;
        if(nums.length==1){
            return 1;
        }
        for(int i=0;i<nums.length;i++){
            int j=i;
            while(j<nums.length){
                j+=nums[i];
                s++;
                if(j==nums.length-1){
                    return s;
                }
            }
        }
        return s;
    }
}