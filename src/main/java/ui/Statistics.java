package ui;

import utils.DataGenerator;
import utils.NumberUtils;

import java.util.Arrays;

public class Statistics {
    public static void main(String[] args) {
        int[]numbers1 = {10, 20, 10, 20, 60, 10, 5, 60, 5, 60};
        int[]numbers2 = DataGenerator.getRandomArray(10);


        System.out.println("array1:" + Arrays.toString(numbers1));
        System.out.println("array2:" + Arrays.toString(numbers2));

        int firstPos = NumberUtils.getPos(numbers1,10);
        System.out.println("first occurrence of the number 10 is  at position "+ firstPos);//Returns -1 if the target is not found.

        int lastPos = NumberUtils.getLastPos(numbers1,10);
        System.out.println("first occurrence of the number 10 is  at position "+ lastPos);//Returns -1 if the target is not found.

        boolean identical = NumberUtils.isIdentical(numbers1,numbers2);
        System.out.println("Are these two arrays identical? "+ identical);

        boolean equal = NumberUtils.isEqual(numbers1,numbers2);
        System.out.println("Are these two arrays equal? "+ equal);

        boolean subset = NumberUtils.isSubset(numbers1,numbers2);
        System.out.println("is the second array a subset of the first array? "+ subset);

        int largest = NumberUtils.getMax(numbers1);
        System.out.println("The largest number in the array is  "+ largest);



    }
}