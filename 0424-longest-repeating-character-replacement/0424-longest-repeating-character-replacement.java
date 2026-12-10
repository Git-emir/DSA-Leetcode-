class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> hm = new HashMap<>();
        int freq = 0;
        int maxlen = 0;
        int l = 0;
        int r = 0;
        while (r < s.length()) {
            hm.put(s.charAt(r), hm.getOrDefault(s.charAt(r), 0) + 1);
            freq = Math.max(freq, hm.get(s.charAt(r)));
            if ((r - l + 1) - freq > k) {
                hm.put(s.charAt(l), hm.get(s.charAt(l)) - 1);
                l++;
            }
            if ((r - l + 1) - freq <= k) {
                maxlen = Math.max(maxlen, r - l + 1);

            }
            r++;
        }
        return maxlen;

    }
}