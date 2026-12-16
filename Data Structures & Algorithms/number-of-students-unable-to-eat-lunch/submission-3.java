class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int waitingForCircle = 0;
        int waitingForSquare = 0;

        int sandwichIndex = 0;
        for (int studentIndex = 0; studentIndex < students.length; studentIndex++) {
            if (students[studentIndex] == sandwiches[sandwichIndex]) {
                sandwichIndex++;
            } else {
                if (students[studentIndex] == 0) {
                    waitingForCircle++;
                } else {
                    waitingForSquare++;
                }
            }
        }

        while (sandwichIndex < sandwiches.length
            && ((sandwiches[sandwichIndex] == 0 && waitingForCircle > 0)
                || (sandwiches[sandwichIndex] == 1 && waitingForSquare > 0))) {

            if (sandwiches[sandwichIndex] == 0) {
                waitingForCircle--;
            } else {
                waitingForSquare--;
            }

            sandwichIndex++;
        }

        return sandwiches.length - sandwichIndex;
    }
}