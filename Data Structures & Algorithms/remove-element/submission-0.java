class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;
        int ind = 0;
        for (int i=0; i<nums.length; i++) {
            if (nums[i] != val) {
                k+=1;
                nums[ind] = nums[i];
                ind++;
            }
        }
        return k;
    }
}