class Solution {
    public int longestSubstring(String s, int k) {
       
        int maxx=0;
        for(int j=0;j<s.length();j++){
             int [] arr=new int[26];
             boolean flag=false;
            for(int i=j;i<s.length();i++){
                char ch=s.charAt(i);
                arr[ch-'a']++;
                if(arr[ch-'a']>=k){
                    for(int x=0;x<26;x++){
                        if(arr[x]<k && arr[x]>0){
                            flag=false;
                            break;
                        }else flag=true;
                    }
                    if(flag==true){
                        int count=i-j+1;
                        maxx=Math.max(count,maxx);
                        flag=false;
                    }
                }
            }
        }
        return maxx;
    }
}