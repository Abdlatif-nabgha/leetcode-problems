class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        
        Map<String, Integer> freqMap = new HashMap<>();

        for (String word : words) {
            freqMap.merge(word, 1, Integer::sum);
        }

        PriorityQueue<String> pq = new PriorityQueue<>(
            (a, b) -> {
                int aFreq = freqMap.get(a);
                int bFreq = freqMap.get(b);

                    return aFreq == bFreq ? b.compareTo(a) : Integer.compare(aFreq, bFreq);
            }
        );

        for (String word : freqMap.keySet()) {
            pq.offer(word);
            if (pq.size() > k) {
                pq.poll();
            }
        }

        List<String> topKWords = new ArrayList<>();
        while (!pq.isEmpty()) topKWords.add(pq.poll());
        Collections.reverse(topKWords);
        return topKWords;
     }
}