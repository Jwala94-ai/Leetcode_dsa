import java.util.*;

class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> rQ = new ArrayDeque<>();
        Queue<Integer> dQ = new ArrayDeque<>();

        // Store each senator's index in their party's queue
        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') {
                rQ.offer(i);
            } else {
                dQ.offer(i);
            }
        }

        while (!rQ.isEmpty() && !dQ.isEmpty()) {
            int r = rQ.poll();
            int d = dQ.poll();

            // Smaller index acts first and bans the other
            if (r < d) {
                rQ.offer(r + n);  // R wins, goes to next round
            } else {
                dQ.offer(d + n);  // D wins, goes to next round
            }
        }

        // Party with senators left wins
        return rQ.isEmpty() ? "Dire" : "Radiant";
    }
}