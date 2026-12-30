class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));

        int totalUnits = 0;
        for(int i = 0; i < boxTypes.length; i++) {
            int boxes = Math.min(boxTypes[i][0], truckSize);
            totalUnits += boxes * boxTypes[i][1];
            truckSize -= boxes;
            if(truckSize == 0) {
                break;
            }
        }
        return totalUnits;
    }
}