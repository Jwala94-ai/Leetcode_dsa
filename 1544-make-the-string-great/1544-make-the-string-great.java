class Solution {
    public String makeGood(String s) {
        String t = s, x = "";
        int n = s.length(), i;
        while (!s.equals(x)) {
            s = t;
            t = "";
            n = s.length();
            for (i = 0; i < n - 1; i++) {
                if (Math.abs(s.charAt(i) - s.charAt(i + 1)) == 32) i++;
                else t += s.charAt(i);
            }
            if (i == n - 1) t += s.charAt(i);
            x = t;
        }
        return t;
    }
}