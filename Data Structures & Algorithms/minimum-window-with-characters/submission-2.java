class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> countT = new HashMap<>();
        HashMap<Character, Integer> countS = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            countT.put(t.charAt(i), countT.getOrDefault(t.charAt(i), 0) + 1);
            countS.put(t.charAt(i), 0);
        }

        int left = 0, right = 0;
        int start = 0;
        int minLen = 0;

        while (right < s.length()) {
            char rightChar = s.charAt(right);

            if (countS.containsKey(rightChar)) {
                countS.put(rightChar, countS.get(rightChar) + 1);

                boolean valid = true;
                for (char c : countS.keySet()) {
                    if (countS.get(c) >= countT.get(c)) {
                        continue;
                    } else {
                        valid = false;
                        break;
                    }
                }

                while (valid) {
                    if (right - left + 1 < minLen || minLen == 0) {
                        start = left;
                        minLen = right - left + 1;
                    }

                    char leftChar = s.charAt(left);
                    if (countS.containsKey(leftChar)) {
                        countS.replace(leftChar, countS.get(leftChar) - 1);

                        if (countS.get(leftChar) < countT.get(leftChar)) {
                            valid = false;
                        }
                    }

                    left++;
                }
            }

            right++;
        }

        return s.substring(start, start + minLen);
    }
}
