package org.example;

import java.util.Arrays;

public class Stats {

    public int maximumUsingForLoop(int[] vals) {
        int highest = vals[0];
        for (int x : vals) {
            if (x > highest) {
                highest = x;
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
        return total / vals.length;
    }

    public int maximumUsingStream(int[] vals) {
        return Arrays.stream(vals).max().orElse(0);
    }

    public int minimumUsingStream(int[] vals) {
        return Arrays.stream(vals).reduce(Math::min).orElse(0);
    }

    public int sumUsingStream(int[] vals) {
        return Arrays.stream(vals).reduce(0, Integer::sum);
    }

    public int averageUsingStream(int[] vals) {
        return (int) Arrays.stream(vals).average().orElse(0.0);
    }
}