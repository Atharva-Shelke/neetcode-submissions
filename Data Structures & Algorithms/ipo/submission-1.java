class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        // record Pair(int c, int p){};
        // Pair[] proj = new Pair[profits.length];
        int[][] proj = new int[profits.length][2];

        for(int i=0;i<proj.length;i++){
            // proj[i]=new Pair(capital[i],profits[i]);
            proj[i][0]=capital[i];
            proj[i][1]=profits[i];
        }

        Arrays.sort(proj, (a,b)-> Integer.compare(a[0], b[0]));

        int idx = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        
        while(k>0){
            
            while(idx<proj.length){
                if(proj[idx][0]>w){
                    break;
                }
                pq.offer(proj[idx][1]);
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