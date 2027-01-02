class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<Integer>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        for (int i = 0; i < strs.length; i++) {

            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            StringBuilder s = new StringBuilder();
            for (char ch : arr) {
                s.append(ch);
            }
            if (map.containsKey(s.toString())) {
                List<Integer> list = map.get(s.toString());
                list.add(i);
            } else {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                map.put(s.toString(), list);
            }
        }
        for (Map.Entry<String, List<Integer>> entry : map.entrySet()) {
            List<Integer> list = entry.getValue();
            List<String> ans = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                int idx = list.get(i);
                ans.add(strs[idx]);
            }
            result.add(ans);
        }

        return result;
    }
}