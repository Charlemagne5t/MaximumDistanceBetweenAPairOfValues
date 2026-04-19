class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int res = 0;
        for (int i = 0; i < n1; i++) {
            if (n2 - 1 - i <= res) {
                break;
            }
            int t = nums1[i];
            if (i >= n2) {
                continue;
            }
            int l = i;
            int r = n2 - 1;
            int m;
            int ind = -1;
            while (l <= r) {
                m = l + (r - l) / 2;
                if (nums2[m] >= t) {
                    ind = m;
                    l = m + 1;
                } else r = m - 1;
            }
            if (ind != -1) {
                res = Math.max(res, ind - i);
            }
        }

        return res;
    }
}