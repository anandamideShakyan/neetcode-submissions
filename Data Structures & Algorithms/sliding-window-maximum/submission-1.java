class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<int[]> maxEl = new PriorityQueue<>((a,b) -> b[0]-a[0]);
        int len=nums.length;
        int res[] = new int[len-k+1];

        for(int i=0;i<len;i++) {

            maxEl.add(new int[]{nums[i],i});
            if(i>=k-1){
                while(maxEl.peek()[1]<=i-k){
                    maxEl.poll();
                }
                res[i-k+1]=maxEl.peek()[0];
            }
        }
        return res;
    }
}
