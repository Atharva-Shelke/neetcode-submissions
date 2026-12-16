class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int s:stones){
            pq.offer(s);
        }
        while(!pq.isEmpty()){
            int a = pq.poll();
            if(!pq.isEmpty()){
                int b=pq.poll();
                int y=Math.max(a,b);
                int x=Math.min(a,b);
                if(x<y){
                    pq.offer(y-x);
                }
            }
            else{
                return a;
            }
        }
        return 0;
    }
}
