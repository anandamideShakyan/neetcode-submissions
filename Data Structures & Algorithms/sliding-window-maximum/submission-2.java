class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<int[]> maxQ = new PriorityQueue<>((a,b)-> b[0]-a[0]);
        int len=nums.length;
        int res[] = new int[len-k+1];

        for(int i=0;i<len;i++) {
            maxQ.add(new int[]{nums[i],i});

            if(i>=k-1){
                while(maxQ.peek()[1] <= i-k) maxQ.poll();
                res[i-k+1]=maxQ.peek()[0];
            }


        }
        return res;
    }
}
