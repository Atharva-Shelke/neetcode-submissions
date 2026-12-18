class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character,Integer> fmap = new HashMap<>();
        Map<Character,Integer> free = new HashMap<>();
        int seat = 1;
        for(char c:tasks){
            fmap.put(c,fmap.getOrDefault(c,0)+1);
            free.put(c,seat);
        }

        record Pair(int f,char c){};

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            if(a.f()!=b.f()){
                return Integer.compare(b.f(),a.f());
            }
            return Character.compare(b.c(),a.c());
        });

        for(var entry:fmap.entrySet()){
            pq.offer(new Pair(entry.getValue(),entry.getKey()));
        }

        while(!pq.isEmpty()){
            List<Pair> polled = new ArrayList<>();
            boolean assigned = false;
            while(!pq.isEmpty()){
                Pair p1 = pq.poll();
                if(free.get(p1.c())<=seat){
                    if(p1.f()>1){
                        free.put(p1.c(),seat+n+1);
                        pq.offer(new Pair(p1.f()-1,p1.c()));
                    }
                    assigned = true;
                    break;
                }
                else{
                    polled.add(p1);
                }
            }

            int earliestFree = Integer.MAX_VALUE;
            for(Pair p:polled){
                pq.offer(p);
                earliestFree=Math.min(earliestFree,free.get(p.c()));
            }

            if(assigned){
                seat++;
            }
            else{
                seat = earliestFree;
            }
        }
        return seat-1;
    }
}