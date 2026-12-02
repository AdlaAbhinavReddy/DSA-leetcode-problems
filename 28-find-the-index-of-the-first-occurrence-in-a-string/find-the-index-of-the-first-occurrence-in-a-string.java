class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        int hashHay = 0;
        int hashneedle = 0;
        int p = 7, mod = 101;
        int pright = 1, pleft = 1;
        if (m > n)
            return -1;
        for (int i = 0; i < m; i++) {
            hashneedle = (hashneedle + ((needle.charAt(i) - 'a' + 1) * pright) % mod) % mod;
            hashHay = (hashHay + ((haystack.charAt(i) - 'a' + 1) * pright) % mod) % mod;
            pright = (pright * p) % mod;
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i <= n - m; i++) {
            if (hashneedle == hashHay &&
                    haystack.substring(i, i + m).equals(needle)) {
                return i;
            }
            if (i < n - m) {
                hashHay = (hashHay - ((haystack.charAt(i) - 'a' + 1) * pleft) % mod + mod) % mod;
                hashHay = (hashHay + ((haystack.charAt(i + m) - 'a' + 1) * pright) % mod) % mod;
                hashneedle = (hashneedle * p) % mod;
                pleft = (pleft * p) % mod;
                pright = (pright * p) % mod;
            }
        }
        return -1;
    }
}