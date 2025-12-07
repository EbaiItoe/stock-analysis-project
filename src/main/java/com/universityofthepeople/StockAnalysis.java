package com.universityofthepeople;

import java.util.ArrayList;

public class StockAnalysis {

    // Method to calculate average price (float array)
    public static double calculateAveragePrice(float[] stockPrices) {
        double sum = 0.0;
        for (float price : stockPrices) {
            sum += price;
        }
        return sum / stockPrices.length;
    }

    // Method to find maximum price (float array)
    public static float findMaximumPrice(float[] stockPrices) {
        float maxPrice = stockPrices[0];
        for (float price : stockPrices) {
            if (price > maxPrice) {
                maxPrice = price;
            }
        }
        return maxPrice;
    }

    // Method to count occurrences of a specific price (float array)
    public static int countOccurrences(float[] stockPrices, float targetPrice) {
        int count = 0;
        for (float price : stockPrices) {
            if (price == targetPrice) {
                count++;
            }
        }
        return count;
    }

    // Method to compute cumulative sum using ArrayList<Float>
    public static ArrayList<Float> computeCumulativeSum(ArrayList<Float> stockPrices) {
        ArrayList<Float> cumulativeSumList = new ArrayList<>();
        float runningSum = 0.0f;
        for (float price : stockPrices) {
            runningSum += price;
            cumulativeSumList.add(runningSum);
        }
        return cumulativeSumList;
    }

    // Main method for testing
    public static void main(String[] args) {
        // Example float array of stock prices (10 days)
        float[] stockPricesArray = {100.5f, 105.2f, 102.8f, 110.0f, 115.75f,
                108.3f, 120.6f, 125.4f, 118.9f, 122.1f};

        // Example ArrayList of stock prices
        ArrayList<Float> stockPricesList = new ArrayList<>();
        for (float price : stockPricesArray) {
            stockPricesList.add(price);
        }

        // Testing methods
        System.out.println("Average Price: " + calculateAveragePrice(stockPricesArray));
        System.out.println("Maximum Price: " + findMaximumPrice(stockPricesArray));
        System.out.println("Occurrences of 115.75: " + countOccurrences(stockPricesArray, 115.75f));
        System.out.println("Cumulative Sum: " + computeCumulativeSum(stockPricesList));
    }
}
