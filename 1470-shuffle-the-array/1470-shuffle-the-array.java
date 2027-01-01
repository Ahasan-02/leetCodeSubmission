class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr = new int [n*2];
        int slow=0, fast=n;
        for(int i=0; i<arr.length; i++){
            if(i%2==0){
                arr[i]=nums[slow];
                slow++;
            }else{
                arr[i]=nums[fast];
                fast ++;
            }
        }
        return arr;
    }
}