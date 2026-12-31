// class Solution{
//     public List<List<String>> groupAnagrams(String[] strs){
//         HashMap<String, List<String>> hs = new HashMap<>();
//         for(String s : strs){
//             int[] count = new int[26];
//             for(int i = 0; i < s.length(); i++){
//                 count[s.charAt(i) - 'a']++;
//             }
//             StringBuilder sb = new StringBuilder();
//             for(int c : count){
//                 sb.append('#');
//                 sb.append(c);
//             }
//             String key = sb.toString();
//             if(!hs.containsKey(key)){
//                 hs.put(key, new ArrayList<>());
//             }
//             hs.get(key).add(s);
//         }
//         return new ArrayList<>(hs.values());
//         //hs.values() -> List<List<String>>
//     }
// }

class Solution{
    public List<List<String>> groupAnagrams(String[] strs){
        HashMap<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            int[] count = new int[26];
            for(Character c : str.toCharArray()){
                count[c - 'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for(int n : count){
                sb.append('#');
                sb.append(n);
            }
            String s = sb.toString();
            if(!map.containsKey(s)){
                map.put(s, new ArrayList<String>());
            }
            map.get(s).add(str);
        }
        return new ArrayList<>(map.values());
    }
}