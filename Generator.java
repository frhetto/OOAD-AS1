/*
 * Nijat Alisoy 17366
 * Assignment 1
 * CRN: 20966
 * Date : 02/09/2026
 *
 * This program generates random numbers using different
 * built in Java random number generators and calculates
 * descriptive statistics for each case
 */

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Generator { // class definition

    // constants to identify which random generator to use
    public static final int JAVA_RANDOM = 1;
    public static final int MATH_RANDOM = 2;
    public static final int THREAD_LOCAL_RANDOM = 3;

    // class attribute
    private Random random;

    // constructor
    public Generator() {
        random = new Random(); // object instantiation
    }

    /**
     * Generates n random numbers in the range [0,1)
     * depending on the selected random number generator.
     */

    public ArrayList<Double> populate(int n, int randNumGen) { 
        ArrayList<Double> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            double value;

            if (randNumGen == JAVA_RANDOM) {
                value = random.nextDouble();
            } else if (randNumGen == MATH_RANDOM) {
                value = Math.random();
            } else {
                value = ThreadLocalRandom.current().nextDouble();
            }

            list.add(value);
        }

        return list;
    }

    /**
     * Calculates basic statistics for the given list:
     * n, mean, sample standard deviation, min and max
     */
    public ArrayList<Double> statistics(ArrayList<Double> randomValues) {
        int n = randomValues.size();

        double sum = 0.0;
        double min = randomValues.get(0);
        double max = randomValues.get(0);

        for (double v : randomValues) {
            sum += v;

            if (v < min) {
                min = v;
            }
            if (v > max) {
                max = v;
            }
        }

        double mean = sum / n;

        // Standard deviation
        double varianceSum = 0.0;
        for (double v : randomValues) {
            varianceSum += Math.pow(v - mean, 2);
        }

        double stdDev = Math.sqrt(varianceSum / (n - 1));

        ArrayList<Double> results = new ArrayList<>();
        results.add((double) n);
        results.add(mean);
        results.add(stdDev);
        results.add(min);
        results.add(max);

        return results;
    }

    /**
     * Prints results in table format
     */
    public void display(ArrayList<Double> results, boolean headerOn) {

        if (headerOn) {
            System.out.printf("%-12s %-12s %-12s %-12s %-12s%n",
                    "n", "mean", "std dev", "min", "max");
            System.out.println("------------------------------------------------------------");
        }

        System.out.printf("%-12.0f %-12f %-12f %-12f %-12f%n",
                results.get(0),
                results.get(1),
                results.get(2),
                results.get(3),
                results.get(4));
    }



        // helper method to print generator name
    private String getGeneratorName(int gen) {
        if (gen == JAVA_RANDOM) return "java.util.Random";
        if (gen == MATH_RANDOM) return "Math.random()";
        return "ThreadLocalRandom";
    }


    /**
     * Runs the program for all required combinations
     * of sample sizes and random generators
     */
    public void execute() {

        int[] nValues = {10, 1000, 100000};
        int[] generators = {JAVA_RANDOM, MATH_RANDOM, THREAD_LOCAL_RANDOM};

        boolean headerPrinted = false;

        for (int n : nValues) {
            for (int gen : generators) {

                System.out.println();
                System.out.println("Generator: " + getGeneratorName(gen) + " | n = " + n);

                ArrayList<Double> values = populate(n, gen);
                ArrayList<Double> stats = statistics(values);

                display(stats, !headerPrinted);
                headerPrinted = true;
            }
        }
    }

    // main method 
    public static void main(String[] args) {
        Generator g = new Generator();
        g.execute();
    }
}
