/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        long left = 1;
        long right = n;

        while(left < right) {
            long pivot = (left + right) / 2;

            int result = guess((int)pivot);
            if(result == 0) {
                return (int)pivot;
            } else if (result < 0) {
                right = pivot - 1;
            } else {
                left = pivot + 1;
            }
        }

        return (int)left;
    }
}