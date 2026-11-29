class Solution {
    public String minWindow(String s, String t) {
    if (t.length() > s.length()) {
        return "";
    }

    int[] need = new int[128];               // chars are ASCII → index by the char itself
    for (int i = 0; i < t.length(); i++) {
        need[t.charAt(i)]++;
    }
    int required = 0;                        // number of distinct chars in t
    for (int c = 0; c < 128; c++) {
        if (need[c] > 0) {
            required++;
        }
    }

    int[] window = new int[128];
    int formed = 0;                          // distinct chars currently satisfied
    int left = 0;
    int bestStart = 0;
    int bestLen = Integer.MAX_VALUE;

    for (int right = 0; right < s.length(); right++) {
        // 1. EXPAND: add s[right]
        char c = s.charAt(right);
        window[c]++;
        if (need[c] > 0 && window[c] == need[c]) {
            formed++;                        // c just became fully satisfied
        }

        // 2. SHRINK while the window is still valid
        while (formed == required) {
            int length = right - left + 1;
            if (length < bestLen) {          // record BEFORE removing
                bestLen = length;
                bestStart = left;
            }

            char leftChar = s.charAt(left);
            window[leftChar]--;
            if (need[leftChar] > 0 && window[leftChar] < need[leftChar]) {
                formed--;                    // we just lost a required char → window invalid
            }
            left++;
        }
    }

    if (bestLen == Integer.MAX_VALUE) {
        return "";
    }
    return s.substring(bestStart, bestStart + bestLen);
}
}
