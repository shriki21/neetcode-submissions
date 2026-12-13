class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maxCount = 0;
        int length = nums.length;
        for (int num: nums) {
            if(num == 0){
                maxCount = Math.max(count, maxCount);
                count=0;
            } else {
                count+=1;
            }
        }
        
        return Math.max(count, maxCount);
    }
}