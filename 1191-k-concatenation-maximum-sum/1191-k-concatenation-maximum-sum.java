class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        long sum = 0;
        long curr = 0;
        long max = 0;

        for (int num : arr) {
            sum += num;
        }

        for (int i = 0; i < Math.min(k, 2); i++) {
            for (int num : arr) {
                curr = Math.max(0, curr + num);
                max = Math.max(max, curr);
            }
        }

        if (k > 2 && sum > 0) {
            max += (k - 2) * sum;
        }

        return (int)(max % 1000000007);
    }
}