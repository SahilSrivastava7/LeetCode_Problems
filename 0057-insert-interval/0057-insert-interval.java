class Solution {

    public int[][] insert(int[][] intervals, int[] newInterval) {

       List<int[]> res=new ArrayList<>();
       boolean insert=false;

       for(int i=0;i<intervals.length;i++){
        if(insert==false && newInterval[0]<=intervals[i][0]){
            res.add(newInterval);
            insert=true;
        }
        res.add(intervals[i]);
       }
       if(insert==false){
        res.add(newInterval);
       }
       int[][] arr=res.toArray(new int[res.size()][]);

       return merge(arr);
    }

    public int[][] merge(int[][] intervals){
        
        Arrays.sort(intervals,(a,b) -> a[0]-b[0]);
        List<int[]> res=new ArrayList<>();

        int start1=intervals[0][0];
        int end1=intervals[0][1];

        for(int i=1;i<intervals.length;i++){
            int start2=intervals[i][0];
            int end2=intervals[i][1];
            if(end1>=start2){
                start1=start1;
                end1=Math.max(end1,end2);
            }else{
                res.add(new int[]{start1,end1});
                start1=start2;
                end1=end2;
            }
        }
        res.add(new int[]{start1,end1});

        return res.toArray(new int[res.size()][]);
    }
}