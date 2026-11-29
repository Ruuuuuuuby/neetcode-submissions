// class Solution {
//     public int search(int[] nums, int target) {
//         int left = 0;
//         int right = nums.length - 1;
//         while(left <= right){//找一个值而不是边界值的时候用<=
//             int mid = left + (right - left) / 2;
//             if(target == nums[mid]){
//                 return mid;
//             }
//             if(nums[left] <= nums[mid]){//必须用<=因为nums的left=mid时左半部分为有序的
//                 if(nums[left] <= target && target < nums[mid]){//不再取mid
//                     right = mid - 1;//不再取mid因为mid肯定！=right
//                 }else{
//                     left = mid + 1;
//                 }
//             }else{
//                 if(nums[mid] < target && target <= nums[right]){
//                     left = mid + 1;
//                 }else{
//                     right = mid - 1;
//                 }
//             }
//         }
//         return -1;
//     }
// }

class Solution{
    public int search(int[] nums, int target){
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(nums[mid] == target){
                return mid;
            }
            if(nums[left] <= nums[mid]){
                if(nums[left] <= target && target < nums[mid]){
                    right = mid - 1;
                }else{
                    left = mid + 1;
                }
            }else{
                if(nums[mid] < target && target <= nums[right]){
                    left = mid + 1;
                }else{
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}
