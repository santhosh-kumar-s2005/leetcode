class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char i:s.toCharArray()){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        int remove=0;
        if(map.size()<=k){
            return remove;
        }
        PriorityQueue<Integer> minheap=new PriorityQueue<>();
        for(char i:map.keySet()){
            minheap.add(map.get(i));
        }
        int si=map.size();
        while(si-k>0){
            remove+=minheap.poll();
            si--;
        }
        return remove;
    }
}