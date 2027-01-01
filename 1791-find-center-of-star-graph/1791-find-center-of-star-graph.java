class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int cnt[]=new int[n+1];
        for(int ele[]:edges){
            cnt[ele[0]-1]++;
            cnt[ele[1]-1]++;
        }
        for(int i=0;i<n+1;i++){
            if(cnt[i]==n){
                return i+1;
            }
        }
        return -1;
    }
}