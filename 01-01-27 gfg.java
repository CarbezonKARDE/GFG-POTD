class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> tails = new ArrayList<>();
        for (int x : arr) {
            int l = 0, r = tails.size();
            while (l < r) {
                int mid = l + (r - l) / 2;
                if (tails.get(mid) > x) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            if (l == tails.size()) {
                tails.add(x);
            } else {
                tails.set(l, x);
            }
        }
        return tails.size();
    }
}
