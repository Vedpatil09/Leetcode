class Solution {
    public int minDeletion(String s, int k) {
        int []arr=new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        Arrays.sort(arr);
        //find distinct elements
        int ele=0;
        for(int i=0;i<26;i++){
            if(arr[i]!=0){
                ele++;
            }
        }
        int diff=ele-k;
        if(diff<0)return 0;
        int ans=0;

        for(int i=0;i<26;i++){
           if(arr[i]!=0 && diff!=0){
            ans+=arr[i];
            diff--;
           }
        }
        return ans;
      
    }
}