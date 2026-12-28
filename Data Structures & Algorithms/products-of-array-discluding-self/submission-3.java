// class Solution{
//     public int[] productExceptSelf(int[] nums){
//         int n = nums.length;
//         int[] res = new int[n];
//         res[0] = 1;
//         for(int i = 1; i < n; i++){
//             res[i] = res[i - 1] * nums[i - 1];
//         }
//         int productSuffix = 1;
//         for(int i = n - 1; i >= 0; i--){
//             res[i] = res[i] * productSuffix;
//             productSuffix *= nums[i];
//         }
//         return res;
//     }
// }
class Solution{
    public int[] productExceptSelf(int[] nums){
        int n = nums.length;
        int[] res = new int[n];
        res[0] = 1;
        for(int i = 1; i < n; i++){
            res[i] = res[i - 1] * nums[i - 1];        
        }
        int temp = nums[n - 1];
        for(int i = n - 2; i >= 0; i--){
            res[i] = res[i] * temp;
            temp = temp * nums[i];
        }
        return res;
    }

}