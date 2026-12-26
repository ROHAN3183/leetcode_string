class Solution {
    public String intToRoman(int num) {
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();
        String result = "";
        map.put(1000, "M");
        map.put(900, "CM");
        map.put(500, "D");
        map.put(400, "CD");
        map.put(100, "C");
        map.put(90, "XC");
        map.put(50, "L");
        map.put(40, "XL");
        map.put(10, "X");
        map.put(9, "IX");
        map.put(5, "V");
        map.put(4, "IV");
        map.put(1, "I");

        while (num > 0) {
            String ans = "";
            int times = 0;
            for (Map.Entry<Integer, String> entrySet : map.entrySet()) {

                if (num / entrySet.getKey() != 0) {

                    ans = entrySet.getValue();
                    times = num / entrySet.getKey();
                    num = num % entrySet.getKey();
                    break;
                }

            }

            for (int i = 0; i < times; i++) {
                result += ans;
            }

        }

        return result;
    }
}