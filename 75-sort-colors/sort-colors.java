class Solution {
    public void sortColors(int[] a) {
        int n = a.length;
        int low = 0, high = n-1, mid = 0;
        if(n == 1) return;
        while(mid <= high){
       
            if(a[mid] == 1){
                mid++;
            }
            else if(a[mid] == 0){
                int t = a[low];
                a[low] = a[mid];
                a[mid] = t;
                low++; mid++;
            }
            else{
                int t = a[mid];
                a[mid] = a[high];
                a[high] = t;
                high--;
            }
        }
    }
}