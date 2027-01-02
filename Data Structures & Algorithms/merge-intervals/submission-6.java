// // class Solution {
// //     public int[][] merge(int[][] intervals) {
// //         if(intervals.length == 0){
// //             return new int[0][2];//必须有dimension声明
// //         }
// //         List<int[]> res = new ArrayList<>();
// //         Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
// //         res.add(intervals[0]);
        
// //         for(int i = 1; i < intervals.length; i++){
// //             int[] last = res.get(res.size() - 1);
// //             int[] cur = intervals[i];
// //             if(last[1] >= cur[0]){
// //                 last[1] = Math.max(last[1], cur[1]);//因为已经sort过了所以只需要更改last【1】即可
// //             }else{
// //                 res.add(cur);
// //             }

// //         }
// //         return res.toArray(new int[res.size()][]);
// //     }
// // }
// // class Solution {
// //     public int[][] merge(int[][] intervals) {
// //         Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
// //         List<int[]> res = new ArrayList<>();
// //         if(intervals == null || intervals.length == 0){
// //             return new int[0][2];
// //         }
// //         res.add(intervals[0]);
// //         for(int i = 1; i < intervals.length; i++){
// //             int[] last = res.get(res.size() - 1);
// //             int[] cur = intervals[i];
// //             if(last[1] >= cur[0]){
// //                 last[1] = Math.max(last[1], cur[1]);
// //             }else{
// //                 res.add(cur);
// //             }
        
// //         }
// //         return res.toArray(new int[res.size()][]);
// //     }
// //     res.toArray(new int[res.size()][]);
// // }
// class Solution{
//     public int[][] merge(int[][] intervals){
//     if(intervals == null || intervals.length == 0){
//       return new int[0][2];
//     }
//     List<int[]> res = new ArrayList<>();
//     Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
//     res.add(intervals[0]);
//     for(int i = 1; i < intervals.length; i++){
//       int[] last = res.get(res.size() - 1);
//       if(last[1] >= intervals[i][0]){
//         last[1] = Math.max(last[1], intervals[i][1]);
//       }else{
//         res.add(intervals[i]);
//       }
//     }
//     return res.toArray(new int[res.size()][2]);
//   }

// }


// class Solution{
//     public int[][] merge(int[][] intervals){
//         if(intervals == null || intervals.length == 0){
//             return intervals;
//         }
//         ArrayList<int[]> res = new ArrayList<>();
//         Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
//         res.add(intervals[0]);
//         for(int i = 1; i < intervals.length; i++){
//             int[] last = res.get(res.size() - 1);
//             if(intervals[i][0] <= last[1]){
//                 last[1] = Math.max(last[1], intervals[i][1]);
//             }else{
//                 res.add(intervals[i]);
//             }
            
//         }
//         return res.toArray(new int[res.size()][2]);
//         // Arrays.asList(1, 2, 4);
//     }
// }

class Solution{
    public int[][] merge(int[][] intervals){
        if(intervals == null || intervals.length == 0){
            return intervals;
        }
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        // PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        ArrayList<int[]> res = new ArrayList<>();
        res.add(intervals[0]);
        for(int i = 1; i < intervals.length; i++){
            int[] last = res.get(res.size() - 1);
            if(intervals[i][0] <= last[1]){
                last[1] = Math.max(last[1], intervals[i][1]);
            }else{
                res.add(intervals[i]);
            }
        }
        // list to array
        return res.toArray(new int[res.size()][2]);
    }
}
