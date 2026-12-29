class MedianFinder {
    PriorityQueue<Integer> pq_max;
    PriorityQueue<Integer> pq_min;

    public MedianFinder() {
        pq_max = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        pq_min = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (pq_max.isEmpty() || pq_max.peek() > num) {
            pq_max.add(num);
        } else {
            pq_min.add(num);
        }

        if (pq_max.size() > pq_min.size() + 1) {
            pq_min.add(pq_max.poll());
        } else if (pq_max.size() < pq_min.size()) {
            pq_max.add(pq_min.poll());
        }
    }

    public double findMedian() {
        if (pq_min.size() == pq_max.size()) {
            return (pq_max.peek() + pq_min.peek()) / 2.0;
        }
        return pq_max.peek();
    }
}
