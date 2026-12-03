class Solution {
    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((x, y) -> y[0] - x[0]);
        if (a > 0)
            heap.offer(new int[] {a, 'a'});
        if (b > 0)
            heap.offer(new int[] {b, 'b'});
        if (c > 0)
            heap.offer(new int[] {c, 'c'});

        StringBuilder sb = new StringBuilder();

        while (!heap.isEmpty())
        {
            int[] first = heap.poll();
            int len = sb.length();

            if (len >= 2 && sb.charAt(len - 1) == first[1] && sb.charAt(len - 2) == first[1]) {
                if (heap.isEmpty()) break;

                int[] second = heap.poll();
                sb.append((char) second[1]);
                second[0]--;
                if (second[0] > 0)
                    heap.offer(second);
                heap.offer(first);
            } else {
                sb.append((char) first[1]);
                first[0]--;
                if (first[0] > 0)
                    heap.offer(first);
            }
        }
        return sb.toString();
    }
}