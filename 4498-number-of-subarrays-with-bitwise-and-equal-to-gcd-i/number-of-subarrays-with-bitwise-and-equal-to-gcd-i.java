
import java.util.*;

class Solution {

    public long countSubarrays(int[] nums) {

        Map<Long, Long> prev = new HashMap<>();
        long ans = 0;

        for (int x : nums) {

            Map<Long, Long> curr = new HashMap<>();

            curr.put(encode(x, x), 1L);

            for (Map.Entry<Long, Long> entry : prev.entrySet()) {

                long key = entry.getKey();
                long count = entry.getValue();

                int and = (int)(key >>> 32);
                int gcd = (int)key;

                int newAnd = and & x;
                int newGcd = gcd(gcd, x);

                long newKey = encode(newAnd, newGcd);

                curr.merge(newKey, count, Long::sum);
            }

            for (Map.Entry<Long, Long> entry : curr.entrySet()) {

                long key = entry.getKey();

                int and = (int)(key >>> 32);
                int gcd = (int)key;

                if (and == gcd) {
                    ans += entry.getValue();
                }
            }

            prev = curr;
        }

        return ans;
    }

    private long encode(int and, int gcd) {
        return ((long)and << 32) | (gcd & 0xffffffffL);
    }

    private int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
