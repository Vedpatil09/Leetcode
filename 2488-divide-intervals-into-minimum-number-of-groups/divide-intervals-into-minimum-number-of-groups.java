class Solution {
    public int minGroups(int[][] intervals) {
        int [] arrival=new int[intervals.length];
        int [] departure =new int[intervals.length];
        for(int i=0;i<intervals.length;i++){
            arrival[i]=intervals[i][0];
            departure[i]=intervals[i][1];

        }
        Arrays.sort(arrival);
        Arrays.sort(departure);
        int i=0;
        int j=0;
        int count=0;
        int max=0;

        while(i<arrival.length){
            if(arrival[i]<=departure[j]){
                count++;
                max=Math.max(max,count);
                i++;
            }else{
                count--;
                j++;
            }
        }
        return max;
    }
}