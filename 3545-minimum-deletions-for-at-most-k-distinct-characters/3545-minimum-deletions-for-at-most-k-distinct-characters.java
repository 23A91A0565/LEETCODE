class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> h=new HashMap<>();
        for(char c:s.toCharArray()){
            h.put(c,h.getOrDefault(c,0)+1);
        }
        ArrayList<Integer> list=new ArrayList<>();
        for(int ele:h.values()){
            list.add(ele);
        }
        Collections.sort(list);
        int req=list.size()-k;
        if(req<=0){
            return 0;
        }
        int res=0;
        int i=0;
        while(req-->0){
            res+=list.get(i);
            i++;
        }
        return res;
    }
}