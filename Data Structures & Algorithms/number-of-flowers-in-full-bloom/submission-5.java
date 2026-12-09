class Solution {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {

        // Time: O(nlogn + mlogm) where n is the number of flowers, and m is the number of people
        // Space: O(n+m)
        Arrays.sort(flowers, (a, b) -> a[0] - b[0]);

        Map<Integer, List<Integer>> peopleArrivalToIndexs = new HashMap<>();
        for (int i = 0; i < people.length; i++) {
            int arrival = people[i];
            if (!peopleArrivalToIndexs.containsKey(arrival)) {
                peopleArrivalToIndexs.put(arrival, new LinkedList<>());
            }
            peopleArrivalToIndexs.get(arrival).add(i);
        }

        Arrays.sort(people);
        int[] result = new int[people.length];
        PriorityQueue<int[]> flowersBlooming = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        int flowerIndex = 0;
        for (int arrivalTime : people) {
            while (flowerIndex < flowers.length && flowers[flowerIndex][0] <= arrivalTime) {
                flowersBlooming.add(flowers[flowerIndex]);
                flowerIndex++;
            }

            while (!flowersBlooming.isEmpty() && flowersBlooming.peek()[1] < arrivalTime) {
                flowersBlooming.poll();
            }

            result[peopleArrivalToIndexs.get(arrivalTime).getFirst()] = flowersBlooming.size();
            peopleArrivalToIndexs.get(arrivalTime).removeFirst();
        }

        return result;
    }
}
