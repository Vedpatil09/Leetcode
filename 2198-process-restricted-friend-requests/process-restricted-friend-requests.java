class Solution {

    int[] parent;

    int find(int x) {
        if (parent[x] == x)
            return x;

        return parent[x] = find(parent[x]);
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean canMerge = true;

            // Check every restriction
            for (int[] r : restrictions) {

                int a = find(r[0]);
                int b = find(r[1]);

                // Would merging u and v violate this restriction?
                if ((a == pu && b == pv) || (a == pv && b == pu)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                parent[pu] = pv;
                ans[i] = true;
            }
        }

        return ans;
    }
}