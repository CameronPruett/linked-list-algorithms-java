import java.util.*;

/**
 * Primes is a program that will compute prime numbers using the sieve of Eratosthenes.
 **/
public class Primes {

    private static final Scanner input = new Scanner(System.in);

    public static void main(String args[]) {
        int max;
        System.out.println("Please enter the maximum value to test for primality");
        max = getInt("   It should be an integer value greater than or equal to 2.");

        // Step 2: Create candidates list
        ListInterface<Integer> candidates = new LList<>();
        for (int i = 2; i <= max; i++) {
            candidates.add(i);
        }

        // Step 3: Print candidates list
        System.out.println("Initial candidates: " + candidates);

        // Step 4: Create primes and composites lists
        ListInterface<Integer> primes = new LList<>();
        ListInterface<Integer> composites = new LList<>();

        // Step 5: Remove first value from candidates & store in prime
        Integer prime = candidates.remove(1);

        // Step 6: Print discovered prime
        System.out.println("Discovered prime: " + prime);

        // Step 7: Add it to primes list
        primes.add(prime);

        // Step 8: Print all three lists
        System.out.println("Primes: " + primes);
        System.out.println("Candidates: " + candidates);
        System.out.println("Composites: " + composites);

        // Step 10: Remove multiples of prime
        getComposites(candidates, composites, prime);

        // Step 11: Call reverse on all three lists
        candidates.reverse();
        primes.reverse();
        composites.reverse();
        System.out.println("\nAfter reversing:");
        System.out.println("Primes: " + primes);
        System.out.println("Candidates: " + candidates);
        System.out.println("Composites: " + composites);

        // Step 12: Call cycle on all three lists
        candidates.cycle();
        primes.cycle();
        composites.cycle();
        System.out.println("\nAfter cycling:");
        System.out.println("Primes: " + primes);
        System.out.println("Candidates: " + candidates);
        System.out.println("Composites: " + composites);
    }

    /**
     * getComposites - Remove the composite values from possibles list and
     * put them in the composites list.
     */
    public static void getComposites(ListInterface<Integer> candidates,
                                     ListInterface<Integer> composites,
                                     Integer prime) {
        int index = 1;

        while (index <= candidates.getLength()) {
            Integer current = candidates.getEntry(index);

            if (current % prime == 0) {
                composites.add(current);
                candidates.remove(index);
            } else {
                index++;
            }
        }
    }

    /**
     * Get an integer value.
     *
     * @return An integer.
     */
    private static int getInt(String rangePrompt) {
        int result = 10; // Default value is 10
        try {
            System.out.println(rangePrompt);
            result = input.nextInt();

        } catch (NumberFormatException e) {
            System.out.println("Could not convert input to an integer");
            System.out.println(e.getMessage());
            System.out.println("Will use 10 as the default value");
        } catch (Exception e) {
            System.out.println("There was an error with System.in");
            System.out.println(e.getMessage());
            System.out.println("Will use 10 as the default value");
        }
        return result;
    }
}
