class Solution {
    public int sumSubarrayMins(int[] arr) {
        return sumMin(arr);
    }
    int sumMin(int[] nums){
        long sum = 0;
        long mod = 1_000_000_007;
        //we use decreasing monotonic stack
        int[] nsl = getNsl(nums);
        int[] nsr = getNsr(nums);
        for(int i = 0;i<nums.length;i++){
            int leftpoints = i - nsl[i];
            int rightpoints = nsr[i] - i;
            long contribution =(long)nums[i]*leftpoints*rightpoints;
            sum = (sum + contribution)%mod;
        }
        return (int)sum;

    }
    int[] getNsl(int[] nums){
        Stack<Integer> s = new Stack<>();
        int[] nsl = new int[nums.length];
        for(int i = 0;i<nums.length;i++){
            while(!s.isEmpty() && nums[s.peek()]>=nums[i]){
                s.pop();
            }
            nsl[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }
        return nsl;
    }
    int[] getNsr(int[] nums){
        Stack<Integer> s = new Stack<>();
        int[] nsr = new int[nums.length];
        for(int i = nums.length-1;i>=0;i--){
            while(!s.isEmpty() && nums[s.peek()]>nums[i]){
                s.pop();
            }
            nsr[i] = s.isEmpty() ? nums.length : s.peek();
            s.push(i);
        }
        return nsr;
    }
}