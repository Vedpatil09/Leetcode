class Solution {
    List<List<Integer>> ans=new ArrayList<>(); 
    public List<List<Integer>> permuteUnique(int[] nums) {
        boolean [] visited=new boolean[nums.length];
        HashSet<List<Integer>> set=new HashSet<>();
        f(nums,visited,set,new ArrayList<>());
        return ans;
    }
    public void f(int[] nums,boolean []visited,HashSet<List<Integer>> set,List<Integer> list){
        if(nums.length==list.size()){
            if(set.add(new ArrayList<>(list))){
                ans.add(new ArrayList<>(list));
                return;
            }
            
        }

        for(int i=0;i<nums.length;i++){
            if(visited[i]==true)continue;

            visited[i]=true;
            list.add(nums[i]);

            f(nums,visited,set,list);

            visited[i]=false;
            list.remove(list.size()-1);            
        }
    }
}