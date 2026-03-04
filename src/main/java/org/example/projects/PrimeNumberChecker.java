package org.example.projects;

public class PrimeNumberChecker {

    //will return true if n is prime, otherwise false
    public static boolean isPrime(int n) {
        //0 and 1 and negatives are not prime
        if (n <= 1){
            return false;
        }
        //Try every number from 2 up to n -1
        for (int i = 2; i < n; i++)  {
            if (n % i == 0) {
                return false;
            }

        }
        //if not false above must be prime
        return true;
    }


}
