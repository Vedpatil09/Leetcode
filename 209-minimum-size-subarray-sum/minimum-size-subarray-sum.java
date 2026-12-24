class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min=Integer.MAX_VALUE;
     
        int i=-1;
        int j=-1;
        int sum=0;
        
        while(i<=j){
            if(sum<target){
                if(j==nums.length-1)break;
                j++;
                sum+=nums[j];
                
            }else if(sum>=target){
                
                if(i==nums.length-1)break;
                i++;
                sum-=nums[i];
              min=Math.min(min,j-i+1);
                
                }
                
            
        }
       
        
        if(min==Integer.MAX_VALUE)return 0;
        return min;
    }
}