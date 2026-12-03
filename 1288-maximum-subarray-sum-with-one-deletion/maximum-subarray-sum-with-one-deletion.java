class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int noDelete = arr[0];
        int oneDelete = Integer.MIN_VALUE;
        int res = arr[0];

        for(int i =1;i<n;i++){
            int prevNoDelete = noDelete;
            int prevOneDelete = oneDelete;

            noDelete = Math.max(noDelete + arr[i], arr[i]);
            int v1;
            if(prevOneDelete == Integer.MIN_VALUE){
                v1 = arr[i];
            }else{
                v1 = prevOneDelete + arr[i];
            }
            oneDelete = Math.max(v1, prevNoDelete);
            res = Math.max(res, Math.max(noDelete, oneDelete));
        }
        return res;
    }
}