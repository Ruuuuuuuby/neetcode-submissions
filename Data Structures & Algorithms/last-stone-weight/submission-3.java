

// class Solution{
//     public int lastStoneWeight(int[] stones){
//         PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b - a);
//         //PriorityQueue<Integer> maxHeap =  new PriorityQueue<>(Collections.reverseOrder());

//         for(int n : stones){
//             maxHeap.offer(n);
//         }
//         while(maxHeap.size() > 1){
//             int x = maxHeap.poll();
//             int y = maxHeap.poll();
//             if(x > y){
//                 maxHeap.offer(x - y);
//             }

//         }
//         return maxHeap.isEmpty() ? 0 : maxHeap.peek();
//     }
// }


class Solution{
    public int lastStoneWeight(int[] stones){
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        for(int s : stones){
            maxHeap.offer(s);
        }
        while(maxHeap.size() > 1){
            int y = maxHeap.poll();
            int x = maxHeap.poll();
            if(y > x){
                maxHeap.offer(y - x);
            }
        }
        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }
}