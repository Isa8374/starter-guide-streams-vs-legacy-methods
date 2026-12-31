package guide;

import java.util.*;
import java.util.function.LongSupplier;
import java.util.stream.*;

public class Benchmark {

    // Stores the results, so Java cannot skip the calculation
    static volatile long sink;

    static long loop(List<Integer> list) {
        long sum = 0;
        for (int n : list) {
            if (n % 2 == 0) {
                sum += (long) n * n;
            }
        }
        return sum;
    }

    // Works with Integer and Long objects
    static long boxed(List<Integer> list) {
        return list.stream().filter(n -> n % 2 == 0)
            .map(n -> (long) n * n).reduce(0L, Long::sum);
    }

    // Works with int and long values, which is faster
    static long primitive(List<Integer> list) {
        return list.stream()
            .mapToInt(n -> n)
            .filter(n -> n % 2 == 0)
            .mapToLong(n -> (long) n * n)
            .sum();
    }

    static long parallel(List<Integer> list) {
        return list.parallelStream().mapToInt(n -> n).filter(n -> n % 2 == 0)
            .mapToLong(n -> (long) n * n).sum();
    }

    static double measure(LongSupplier code, int callsPerSample) {
        double[] samples = new double[31];
        for (int s = 0; s < samples.length; s++) {
            long start = System.nanoTime();
            for (int i = 0; i < callsPerSample; i++) {
                sink = code.getAsLong();
            }
            samples[s] = (System.nanoTime() - start) / 1000.0 / callsPerSample;
        }
        Arrays.sort(samples);
        return samples[samples.length / 2];
    }

    public static void main(String[] args) {
        System.out.println("Java " + Runtime.version() + ", "
            + Runtime.getRuntime().availableProcessors() + " logical processors");
        int[] sizes = {100, 10_000, 1_000_000};
        // The first round is only a warm-up
        for (int round = 0; round < 3; round++) {
            for (int size : sizes) {
                List<Integer> numbers = new Random(42).ints(size, 0, 1000).boxed()
                    .collect(Collectors.toCollection(ArrayList::new));
                long expected = loop(numbers);
                if (boxed(numbers) != expected || primitive(numbers) != expected
                    || parallel(numbers) != expected) {
                    throw new AssertionError();
                }
                int calls = Math.max(1, 1_000_000 / size);
                double a = measure(() -> loop(numbers), calls);
                double b = measure(() -> boxed(numbers), calls);
                double c = measure(() -> primitive(numbers), calls);
                double d = measure(() -> parallel(numbers), calls);
                if (round > 0) {
                    System.out.printf(Locale.ROOT,
                        "round %d n=%,9d loop %.2f boxed %.2f primitive %.2f parallel %.2f us%n",
                        round, size, a, b, c, d);
                }
            }
        }
    }
}
