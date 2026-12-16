class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        record Pair(int c, int p){};
        Pair[] proj = new Pair[profits.length];
        for(int i=0;i<proj.length;i++){
            proj[i]=new Pair(capital[i],profits[i]);
        }
        Arrays.sort(proj, (a, b) -> Integer.compare(a.c, b.c));
        int idx = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        while(k>0){
            
            while(idx<proj.length){
                if(proj[idx].c>w){
                    break;
                }
                pq.offer(proj[idx].p);
                idx++;
            }
            if(pq.isEmpty()){
                return w;
            }
            w+=pq.poll();
            k--;
        }
        return w;
    }
}