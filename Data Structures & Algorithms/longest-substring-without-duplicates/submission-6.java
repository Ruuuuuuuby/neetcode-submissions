

// class Solution{//abba
//     public int lengthOfLongestSubstring(String s){
//         if(s == null || s.length() == 0){
//             return 0;
//         }        
//         HashMap<Character, Integer> hm = new HashMap<>();
//         int longest = 0;
//         int left = 0;
//         for(int right = 0; right < s.length(); right++){
//             char c = s.charAt(right);
//             if(hm.containsKey(c)){
//                 left = Math.max(left, hm.get(c) + 1);
//             }
//             hm.put(c, right);
//             longest = Math.max(longest, right - left + 1);
//         }
//         return longest;
//     }
// }

class Solution{
    public int lengthOfLongestSubstring(String s){
        // if(s == null || s.length() == 0){
        //     return 0;
        // }
        // int left = 0;
        // int longest = 0;
        // HashMap<Character, Integer> map = new HashMap<>();
        // for(int right = 0; right < s.length(); right++){
        //     char c = s.charAt(right);
        //     if(map.containsKey(c)){
        //         left = Math.max(left, map.get(c) + 1);
        //     }
        //     map.put(c, right);
        //     longest = Math.max(longest, right - left + 1);
        // }
        // return longest;

        if(s == null || s.length() == 0){
            return 0;
        }
        int left = 0;
        int longest = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int right = 0; right < s.length(); right++){
            Character c = s.charAt(right);
            if(map.containsKey(c)){
                left = Math.max(left, map.get(c) + 1);
            }
            map.put(c, right);
            longest = Math.max(longest, right - left + 1);
        }
        return longest;
    }
}

// public class LoginAttempts {
//     public static List<String> findSuspiciousAccounts(ArrayList<String[]> attempts){
//         HashMap<String, Deque<Integer> map = new HashMap<>();
//         HashSet<String> res = new HashSet<>();
//         for(String[] attempt, attempts){
//             String account = attempt[0];
//             int timeStamp = Integer.parseInt(attempt[1]);
//             Deque<Integer> window = map.computeIfAbsent(account, k -> new ArrayDeque<>());
//             if(!window.isEmpty() && timeStamp - window.peekFirst() > 60){
//                 window.pollFirst();
//             }
//             window.offerLast(timestamp);
//             if(window.size() >= 3){
//                 res.add(account);
//             }
//         }
//         return new ArrayList<>(res);
//     }
// }