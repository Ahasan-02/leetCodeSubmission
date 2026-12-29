class Solution {
    public int maxArea(int[] height) {

        int left=0, right=height.length-1,area=0,max=0;

        while(left<right){

            if(height[left]<height[right] || height[left]==height[right]){
                area = height[left]*(right-left);
                left++;
            }else{
                area = height[right]*(right-left);
                right--;
            }
            
            if(area>max) max=area;

        }
        return max;
        
    }
}