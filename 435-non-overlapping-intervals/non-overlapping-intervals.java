class Solution {
    public int eraseOverlapIntervals(int[][] interval) {
        int n = interval.length;
        int c = 1;
        
        Arrays.sort(interval,(a,b) -> a[1] - b[1]);
        int last = interval[0][1];
        for(int i=1;i<n;i++){
            if(interval[i][0] >= last){
                c++;
                last = interval[i][1];
            }
        }
        return n - c;
    }
}