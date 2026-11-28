class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int res[]=new int[m+n];
        int i=0;
        int j=0;
        int idx=0;

        while(i <m && j<n){
            if(nums1[i] < nums2[j]){
                res[idx]=nums1[i];
                idx++;
                i++;
            }else{
                res[idx]=nums2[j];
                idx++;
                j++;
            }
            
        }
        while(j < n){
                res[idx]=nums2[j];
                idx++;
                j++;
            }
        while( i< m){
                res[idx]=nums1[i];
                idx++;
                i++;
        }
       
        for (int x = 0; x < m + n; x++) {
            nums1[x] = res[x];
        }
        
    }
}