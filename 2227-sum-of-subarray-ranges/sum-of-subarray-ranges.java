class Solution {
    public long subArrayRanges(int[] nums) {
        long max = sumMax(nums);
        long min = sumMin(nums);
        return max - min;
    }
    long sumMin(int[] nums){
        long sumMin = 0;
        int[] nsl = getNsl(nums);
        int[] nsr = getNsr(nums);
        for(int i = 0;i<nums.length;i++){
            long leftpoints = i - nsl[i];
            long rightpoints = nsr[i] - i;
            long contribution = (long)nums[i] * leftpoints*rightpoints;
            sumMin += contribution;
        }
        return sumMin;
    }
    long sumMax(int[] nums){
        long sumMax = 0;
        int[] nsl = getNgl(nums);
        int[] nsr = getNgr(nums);
        for(int i = 0;i<nums.length;i++){
            long leftpoints = i - nsl[i];
            long rightpoints = nsr[i] - i;
            long contribution = (long)nums[i] * leftpoints*rightpoints;
            sumMax += contribution;
        }
        return sumMax;
    }
    int[] getNsl(int[] nums){
        //increasing monotonic stack
        int n = nums.length;
        int[] nsl = new int[n];
        Stack<Integer> s = new Stack<>();
        for(int i = 0;i<n;i++){
            while(!s.isEmpty() && nums[s.peek()]>=nums[i]){
                s.pop();
            }
            nsl[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }
        return nsl;
    }
    int[] getNsr(int[] nums){
        //decreasing monotonic stack
        int n = nums.length;
        int[] nsl = new int[n];
        Stack<Integer> s = new Stack<>();
        for(int i = n-1;i>=0;i--){
            while(!s.isEmpty() && nums[s.peek()]>nums[i]){
                s.pop();
            }
            nsl[i] = s.isEmpty() ? n : s.peek();
            s.push(i);
        }
        return nsl;
    }
    int[] getNgl(int[] nums){
        //increasing monotonic stack
        int n = nums.length;
        int[] nsl = new int[n];
        Stack<Integer> s = new Stack<>();
        for(int i = 0;i<n;i++){
            while(!s.isEmpty() && nums[s.peek()]<=nums[i]){
                s.pop();
            }
            nsl[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }
        return nsl;
    }
    int[] getNgr(int[] nums){
        //decreasing monotonic stack
        int n = nums.length;
        int[] nsl = new int[n];
        Stack<Integer> s = new Stack<>();
        for(int i = n-1;i>=0;i--){
            while(!s.isEmpty() && nums[s.peek()]<nums[i]){
                s.pop();
            }
            nsl[i] = s.isEmpty() ? n : s.peek();
            s.push(i);
        }
        return nsl;
    }
}