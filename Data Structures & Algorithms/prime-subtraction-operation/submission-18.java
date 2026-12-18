class Solution {
    public boolean primeSubOperation(int[] nums) {
        
        int prev = 0;
        for(int num : nums) {
            System.out.println(prev);
            if(num <= prev) {
                return false;
            }

            int newNumber = prev + 1;
            while(newNumber < num && !isPrime(num - newNumber)) {
                newNumber++;
            }

            prev = newNumber;
        }

        return true;
    }

    private boolean isPrime(int number) {
        if(number <= 1) {
            return false;
        }

        for(int divisor = 2; divisor < (number+1)/2; divisor++) {
            if(number % divisor == 0) {
                return false;
            }
        }

        return true;
    }
}
