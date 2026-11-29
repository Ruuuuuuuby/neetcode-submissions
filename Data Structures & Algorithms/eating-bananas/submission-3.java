
// class Solution{
//     public int minEatingSpeed(int[] piles, int h){
//         int left = 1;
//         int right = 0;
//         for(int pile : piles){
//             right = Math.max(right, pile);
//         }
//         while(left < right){
//             int hours = 0;
//             int mid = left + (right - left) / 2;
//             for(int pile : piles){
//                 hours += (pile + mid - 1) / mid;
//             }
//             if(hours > h){
//                 left = mid + 1;
//             }else{
//                 right = mid;
//             }

//         }
//         return left;
//     }
// }

class Solution{
    public int minEatingSpeed(int[] piles, int h){
        int left = 1;
        int right = 0;
        for(int pile : piles){
            right = Math.max(right, pile);
        }
        while(left <= right){
            int mid = left + (right - left) / 2;
            // int hours = 0;
            long hours = 0;
            for(int pile : piles){
                hours = hours + (pile + mid - 1) / mid;
            }
            if(hours > h){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return left;
    }
}
