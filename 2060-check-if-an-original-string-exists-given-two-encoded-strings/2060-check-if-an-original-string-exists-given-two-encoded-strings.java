class Solution {

    Integer dp[][][] = new Integer[41][41][1999];

    public boolean solve(int i, int j, int diff, String s1, String s2) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int d = diff + 999;

        if (dp[i][j][d] != null) {
            return dp[i][j][d] == 1;
        }

        boolean ans = false;

        // Parse numbers from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(k + 1, j, diff + num, s1, s2)) {
                    ans = true;
                    break;
                }
            }
        }

        // Parse numbers from s2
        if (!ans && j < s2.length() && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(i, k + 1, diff - num, s1, s2)) {
                    ans = true;
                    break;
                }
            }
        }

        // s1 has extra wildcard characters
        if (!ans && diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            ans = solve(i, j + 1, diff - 1, s1, s2);
        }

        // s2 has extra wildcard characters
        if (!ans && diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            ans = solve(i + 1, j, diff + 1, s1, s2);
        }

        // Match equal characters
        if (!ans && diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            ans = solve(i + 1, j + 1, diff, s1, s2);
        }

        dp[i][j][d] = ans ? 1 : 0;

        return ans;
    }

    public boolean possiblyEquals(String s1, String s2) {
        return solve(0, 0, 0, s1, s2);
    }
}