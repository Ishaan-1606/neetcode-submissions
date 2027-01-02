class Solution {
    public int removeElement(int[] nums, int val) {
        int i=0,j=0,k=nums.length;
        while(i<k){
            if(nums[i]!=val){
                nums[j++]=nums[i++];
            }else i++;
        }
        return j;
    }
}