class Solution {
  public List<List<String>> groupAnagrams(String[] strs) {

    List<List<String>> result = new ArrayList<>();
    HashMap<String, List<Integer>> map = new HashMap<>();

    for (int i = 0; i < strs.length; i++) {

      char[] chars = strs[i].toCharArray();
      Arrays.sort(chars);
      String ans = "";

      for (int j = 0; j < chars.length; j++) {
        ans += chars[j];
      }

      if (map.containsKey(ans)) {
        List<Integer> list = map.get(ans);
        list.add(i);
        map.put(ans, list);
      } else if (!map.containsKey(ans)) {
        List<Integer> list = new ArrayList<>();
        list.add(i);
        map.put(ans, list);
      }
    }

    for (Map.Entry<String, List<Integer>> entrySet : map.entrySet()) {
      List<String> temp = new ArrayList<>();

      List<Integer> list = entrySet.getValue();
      for (int i : list) {
        temp.add(strs[i]);
      }
      result.add(new ArrayList<>(temp));
    }
    return result;
  }
}