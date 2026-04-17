package com.cg.local.test.algorithms;

import java.util.Arrays;
import java.util.List;

public class SubListExample {

    private static final List<Integer> intList = Arrays.asList(49, 98, 343, 4, 5);

    public static void main(String[] args) {
        List<Integer> subList = intList.subList(0, 2);
        subList.forEach(System.out::println);
    }

    /*
     * Complete the 'countResponseTimeRegressions' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY responseTimes as parameter.
     * The method is responsible for identifying number of elements
     * from the list who has greater value than
     * the average of previous elements
     */
    public static int countResponseTimeRegressions(List<Integer> responseTimes) {
        int size = responseTimes.size();
        int count = 0;
        for (int index = 0; index < size; index++) {
            double currentValue = responseTimes.get(index)
                    .doubleValue();
            while (index != 0) {
                List<Integer> subListInteger = responseTimes.subList(0, index);
                double arrayAverage = subListInteger.stream()
                        .mapToInt(Integer::intValue)
                        .average()
                        .orElse(0.0);
                if (currentValue > arrayAverage)
                    count++;
            }
        }
        return count;

    }
}
