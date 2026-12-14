class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        record Pair(int freq, int ele){};
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            if(a.freq()!=b.freq()){
                return Integer.compare(a.freq(), b.freq());
            }
            return Integer.compare(a.ele(),b.ele());
        });

        Map<Integer,Integer> fmap = new HashMap<>();
        for(int num:nums){
            fmap.put(num,fmap.getOrDefault(num,0)+1);
        }

        for(var entry:fmap.entrySet()){
            int e = entry.getKey();
            int f = entry.getValue();
            Pair curr =new Pair(f,e);
            if(pq.size()<k){
                pq.offer(curr);
                continue;
            }

            if(curr.freq()<pq.peek().freq()){
                continue;
            }
            pq.poll();
            pq.offer(curr);
        }

        int[] res = new int[k];
        for(int i=0;i<k;i++){
            res[i]=pq.poll().ele();
        }
        return res;

    }
}
