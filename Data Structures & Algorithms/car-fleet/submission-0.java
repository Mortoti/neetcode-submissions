

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        
        // Create index array and sort by position in descending order
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> position[b] - position[a]);
        
        // Process cars from front to back
        double maxTime = 0;
        int fleets = 0;
        
        for (int idx : indices) {
            double time = (double)(target - position[idx]) / speed[idx];
            if (time > maxTime) {
                fleets++;
                maxTime = time;
            }
        }
        
        return fleets;
    }
}