class Solution {
    public int maxAbsoluteSum(int[] arr) {
         int n = arr.length;
        int bestMin = arr[0];
        int bestMax = arr[0];
        int res =Math.abs(arr[0]);

        for(int i = 1;i<n;i++){
            int v1 = arr[i];
            int v2 = bestMax + arr[i];
            int v3 = bestMin + arr[i];

            bestMax = Math.max(v1, v2);
            bestMin = Math.min(v1, v3);

            res = Math.max(res, Math.max(bestMax, Math.abs(bestMin)));

        }
        return res;
    }
}