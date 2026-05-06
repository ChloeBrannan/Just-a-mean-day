package org.example;

import java.util.Arrays;
import java.util.OptionalDouble;

public class Stats {

    public int maximumUsingForLoop(int[] vals) {
        int highest = vals[0];
        for (int i = 0; i < vals.length; i++) {
            if (vals[i] > highest) {
                highest = vals[i];
            }
        }
        return highest;
    }

    public int minimumUsingForLoop(int[] vals) {
        int lowest = vals[0];
        int j = 0;
        while (j < vals.length) {
            if (vals[j] < lowest) {
                lowest = vals[j];
            }
            j++;
        }
        return lowest;
    }

    public int sumUsingForLoop(int[] vals) {
        int runningTotal = 0;
        for (int x : vals) {
            runningTotal = runningTotal + x;
        }
        return runningTotal;
    }

    public int averageUsingForLoop(int[] vals) {
        if (vals.length == 0) {
            return 0;
        }
        int total = sumUsingForLoop(vals);
        int ans = total / vals.length;
        return ans;
    }

    public int maximumUsingStream(int[] vals) {
        return Arrays.stream(vals).max().getAsInt();
    }

    public int minimumUsingStream(int[] vals) {
        return Arrays.stream(vals).reduce((a, b) -> Math.min(a, b)).orElse(0);
    }

    public int sumUsingStream(int[] vals) {
        return Arrays.stream(vals).reduce(0, (a, b) -> a + b);
    }

    public int averageUsingStream(int[] vals) {
        OptionalDouble res = Arrays.stream(vals).average();
        return (int) res.orElse(0.0);
    }
}