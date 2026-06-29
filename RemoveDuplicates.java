class RemoveDuplicates {
    public static int removeDuplicates(int[] nums) {
        int original=nums.length;
        int count=0;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                count++;
            }
        }
        return original-count;
    }

    public static void main(String args[]){
        int [] nums={0,0,3,3,5,6};
        // int a=removeDuplicates(nums);
        System.out.println(removeDuplicates(nums));


    }
}