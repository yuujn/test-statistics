package com.pluralsight;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        double[] scores = {47, 80, 90, 80, 84, 76.2, 60.5, 89, 99, 100};

        double average = average(scores);
        double high_score = max(scores);
        double low_score = min(scores);
        double median = median(scores);
        System.out.printf(
                "Average: %.2f%nHigh Score: %.2f%nLow Score: %.2f%nMedian: %.2f%n",
                average, high_score, low_score, median
        );
    }

    static double average(double[] data) {
        double sum = 0;
        for (double x : data) {
            sum += x;
        }
        return sum / data.length;
    }

    static double max(double[] data) {
        double max = data[0];
        for (double x : data) {
            if (max < x) {
                max = x;
            }
        }
        return max;
    }

    static double min(double[] data) {
        double min = data[0];
        for (double x : data) {
            if (x < min) {
                min = x;
            }
        }
        return min;
    }

    static double median(double[] data) {
        double[] sorted = Arrays.stream(data).sorted().toArray();
        double median;
        if (sorted.length % 2 == 1) {
            int middle = (sorted.length + 1) / 2;
            median = sorted[middle];
        } else {
            int middle = sorted.length / 2;
            median = (sorted[middle] + sorted[middle + 1]) / 2;
        }
        return median;
    }
}
