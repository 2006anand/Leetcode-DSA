
class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();

        memo = new Boolean[n + 1][m + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        int index = diff + 1000;

        if (memo[i][j][index] != null) {
            return memo[i][j][index];
        }

        boolean result = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < n && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + num)) {
                    result = true;
                    break;
                }
            }
        }

        if (!result && j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < m && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        if (!result && diff > 0 && j < m
                && !Character.isDigit(s2.charAt(j))) {
            result = dfs(i, j + 1, diff - 1);
        }

        if (!result && diff < 0 && i < n
                && !Character.isDigit(s1.charAt(i))) {
            result = dfs(i + 1, j, diff + 1);
        }

        if (!result && diff == 0 && i < n && j < m
                && !Character.isDigit(s1.charAt(i))
                && !Character.isDigit(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {
            result = dfs(i + 1, j + 1, 0);
        }

        memo[i][j][index] = result;
        return result;
    }
}
