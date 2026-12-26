class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        ArrayList<int []> list=new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
            int [] curr=intervals[i];
            if(list.isEmpty() || list.get(list.size()-1)[1]<curr[0]){
                list.add(curr);
            }else{
                list.get(list.size()-1)[1]=Math.max(list.get(list.size()-1)[1],curr[1]);
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}