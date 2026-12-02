
class Solution {
    public int repeatedStringMatch(String a, String b) {
        int alen = a.length();
        int blen = b.length();
        int ans = (blen + alen - 1) / alen;
        String repeated = a.repeat(ans);
        if (repeated.contains(b)) {
            return ans;
        }
        repeated += a;
        if (repeated.contains(b)) {
            return ans + 1;
        }
        return -1;
    }
}
