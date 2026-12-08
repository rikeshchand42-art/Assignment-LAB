import java.util.Arrays;

public class SubsetSum {

    static int nodesExplored = 0;

    static void findSubsets(int[] arr, int index, int sum,
                            int target, String subset) {

        nodesExplored++;

        if (sum == target) {
            System.out.println("{" + subset + "}");
            return;
        }

        if (index == arr.length) {
            return;
        }

       
        if (sum + arr[index] > target) {
            return;
        }

        findSubsets(arr, index + 1, sum + arr[index],
                target, subset + arr[index] + " ");

       
        findSubsets(arr, index + 1, sum,
                target, subset);
    }

   
    static boolean subsetSumDP(int[] arr, int target) {

        int n = arr.length;
        boolean[][] dp = new boolean[n + 1][target + 1];

        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= target; j++) {

                if (arr[i - 1] <= j) {
                    dp[i][j] = dp[i - 1][j]
                            || dp[i - 1][j - arr[i - 1]];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][target];
    }

    public static void main(String[] args) {

        int[] arr1 = {3, 34, 4, 12, 5, 2};
        int target1 = 9;

      
        Arrays.sort(arr1);

        System.out.println("Subset Sum for Target 9:");

        findSubsets(arr1, 0, 0, target1, "");

        System.out.println("Nodes Explored: " + nodesExplored);

        System.out.println("DP Result: "
                + subsetSumDP(arr1, target1));

        System.out.println("\nSubset Sum for Target 5:");

        int[] arr2 = {2, 4, 6, 8};
        int target2 = 5;

        Arrays.sort(arr2);

        nodesExplored = 0;

        findSubsets(arr2, 0, 0, target2, "");

        System.out.println("Nodes Explored: " + nodesExplored);

        System.out.println("DP Result: "
                + subsetSumDP(arr2, target2));
    }
}