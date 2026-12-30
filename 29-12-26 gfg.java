import java.util.*;
class Solution {
    public int minSubsets(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int ans = 0;
        for (int num : arr) {
            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);
            ans = Math.max(ans, count);
        }
        return ans;
    }
}
