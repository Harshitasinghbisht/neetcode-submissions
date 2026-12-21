class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
      
      for(String word:strs){
        int[]feq=  new int[26];
        for(char ch :word.toCharArray()){
            feq[ch-'a']++;
        }
        String key=Arrays.toString(feq);
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
      }
      return new ArrayList<>(map.values());
    }
}
