class Solution {
    public int[][] insert(int[][] arr, int[] interval) {
        int n = arr.length;
        List<int[]> res = new ArrayList<>();
        boolean insert = false;
        for(int i = 0;i<n;i++){
            int start = arr[i][0];
            if(insert == false && start >= interval[0]){
                res.add(interval);
                insert = true;
            }
            res.add(arr[i]);
        }
        if(!insert){
            res.add(interval);
        }
        List<int[]> merged = new ArrayList<>();
        int m = res.size();
        int start1 = res.get(0)[0];
        int end1 = res.get(0)[1];
        for(int i =1;i<m;i++){
            int start2 = res.get(i)[0];
            int end2 = res.get(i)[1];
            if(end1 >= start2){
                start1 = start1;
                end1 = Math.max(end1, end2);
            }else{
                merged.add(new int[]{start1, end1});
                start1 = start2;
                end1 = end2;
            }
        }
        merged.add(new int[]{start1, end1});
        return merged.toArray(new int[merged.size()][]);
    }
}