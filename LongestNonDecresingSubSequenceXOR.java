public class LongestNonDecresingSubSequenceXOR {
    public static void main(String[] args) {

        int Array[] = {1, 2, 3, 4};
        int M = 3;

        int n = Array.length;
        int maxLength = 0;

        int[][] dp = new int[n][1 << 5];

        for (int i = 0; i < n; i++) {

            dp[i][Array[i]] = 1;

            for (int j = 0; j < i; j++) {

                if (Array[j] <= Array[i]) {

                    for (int x = 0; x < (1 << 5); x++) {

                        if (dp[j][x] > 0) {

                            int newXOR = x ^ Array[i];

                            if (dp[j][x] + 1 > dp[i][newXOR]) {
                                dp[i][newXOR] = dp[j][x] + 1;
                            }
                        }
                    }
                }
            }

            for (int x = M; x < (1 << 5); x++) {
                if (dp[i][x] > maxLength) {
                    maxLength = dp[i][x];
                }
            }
        }

        System.out.println(maxLength);
    }
}