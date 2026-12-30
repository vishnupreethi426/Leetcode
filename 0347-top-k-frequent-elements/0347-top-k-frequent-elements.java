class Solution {
    public int[] topKFrequent(int[] nums, int k) {
         HashMap<Integer, Integer> freq = new HashMap<>();

        for (int n : nums) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }
        
        PriorityQueue<Integer> minheap = new PriorityQueue<>((a,b)->freq.get(a)-freq.get(b));
        for(int n : freq.keySet()){
            minheap.offer(n);
            if(minheap.size()>k)
            minheap.poll();
        }
        int res[] = new int[k];
        for(int i=0;i<k;i++){
            res[i] = minheap.poll();
        }
        return res;
    }
}