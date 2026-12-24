class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        // Store enqueueTime, processingTime, originalIndex
        int[][] arr = new int[n][3];
        for(int i = 0; i < n; i++) {
            arr[i][0] = tasks[i][0];
            arr[i][1] = tasks[i][1];
            arr[i][2] = i;
        }

        // Sort by enqueue time
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        // Min Heap: processingTime, then originalIndex
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if(a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        int[] ans = new int[n];
        long time = 0;
        int i = 0;
        int idx = 0;

        while(idx < n) {
            // If no task is available, jump to next enqueue time
            if(pq.isEmpty()) {
                time = Math.max(time, arr[i][0]);
            }
            // Add all available tasks
            while(i < n && arr[i][0] <= time) {
                pq.offer(arr[i]);
                i++;
            }
            // Select shortest processing time
            int[] task = pq.poll();

            ans[idx++] = task[2];

            // CPU finishes this task
            time += task[1];
        }
        return ans;
    }
}