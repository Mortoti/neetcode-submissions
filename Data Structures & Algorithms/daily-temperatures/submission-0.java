class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        // Stack stores indices of days
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
        
        for (int i = 0; i < n; i++) {
            // While current temp is warmer than the temp at the stack's top index
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                result[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }
        
        return result;
    }
}