class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        int count = 0;
        int totalWeight = 0;
        int capacity = n * n;
        for (int i = 0; i < capacity; i++) {
            if (totalWeight + w <= maxWeight) {
                totalWeight += w;
                count++;
            } else {
                break;
            }
        }
        return count;
    }
}