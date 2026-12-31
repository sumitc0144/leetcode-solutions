class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int first=nums[nums.length-1];
        int second=0;
        int third=0;
        int i;
        
        boolean foundsecond=false;
        for(i=0;i<nums.length-1;i++){
                if(nums[i]<first){
                    second=nums[i];
                    foundsecond=true;
                }
        }
        
        if(!foundsecond)
            return first;


        boolean foundthird=false;
        for(i=0;i<nums.length-1;i++){
            if(nums[i]<second){
                     third=nums[i];
                    foundthird=true;
            }
        }
            
        
        if(!foundthird)
            return first;
        
        return third;
    }
}