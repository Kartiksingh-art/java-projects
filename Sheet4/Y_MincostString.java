import java.io.*;
import java.util.*;
public class Y_MincostString {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] s = br.readLine().trim().toCharArray();
        int[] cost = new int[26];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 26; i++) cost[i] = Integer.parseInt(st.nextToken());

        int n = s.length;
        int next = 0; // index of the next fixed letter
        for (int i = 0; i < n; i++) {
            if (s[i] != '?') continue;
            if (next < i) next = i;
            while (next < n && s[next] == '?') next++;

            boolean hasLeft = i > 0;
            boolean hasRight = next < n;
            if (!hasLeft && !hasRight) { // whole string is '?'
                s[i] = 'a';
                continue;
            }
            int left = hasLeft ? cost[s[i - 1] - 'a'] : cost[s[next] - 'a'];
            int right = hasRight ? cost[s[next] - 'a'] : left;
            int lo = Math.min(left, right);
            int hi = Math.max(left, right);

            for (int c = 0; c < 26; c++) {
                if (cost[c] >= lo && cost[c] <= hi) {
                    s[i] = (char) ('a' + c);
                    break;
                }
            }
        }

        long total = 0; // can reach about 1e11
        for (int i = 1; i < n; i++) {
            total += Math.abs(cost[s[i] - 'a'] - cost[s[i - 1] - 'a']);
        }
        System.out.println(total);
        System.out.println(new String(s));
    }
}
