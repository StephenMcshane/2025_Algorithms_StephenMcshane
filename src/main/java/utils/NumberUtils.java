package utils;

import java.util.Arrays;

public class NumberUtils {

    /**
     * finds the first position of a given integer in the supplied array
     *
     * @param array  the array of integers to search through
     * @param target the integer value to find
     * @return the position of the first occurrence of the target in the array, or -1 if target is not found.
     * @throws IllegalArgumentException where the supplied array is null or empty
     */
    public static int getPos(int[] array, int target) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Cannot find target value in a null or empty array");
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * finds the last position of a given integer in the supplied array
     *
     * @param array  the array of integers to search through
     * @param target the integer value to find
     * @return the position of the last occurrence of the target in the array
     * @throws IllegalArgumentException where the supplied array is null or empty
     */
    public static int getLastPos(int[] array, int target) {
        int pos = -1;
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Cannot find target value in a null empty array");
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                pos = i;
            }
        }
        return pos;
    }

    /**
     * finds if two supplied arrays are identical(same data in the same order)
     *
     * @param array1 The first of two arrays to check if they are identical
     * @param array2 The second of two arrays to check if they are identical
     * @return the result of whether the two supplied arrays are identical
     * @throws IllegalArgumentException where the supplied arrays are null or empty
     */
    public static boolean isIdentical(int[] array1, int[] array2) {
        boolean identical = true;
        if (array1 == null || array1.length == 0 || array2 == null || array2.length == 0) {
            throw new IllegalArgumentException("Cannot check arrays that are null or empty");
        }
        if (array1.length != array2.length) {
            identical = false;
        }
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                identical = false;
            }
        }
        return identical;
    }

    /**
     * finds if two supplied arrays are equal(same data in a different order)
     *
     * @param array1 The first of two arrays to check if they are equal
     * @param array2 The second of two arrays to check if they are equal
     * @return the result of whether the two supplied arrays are equal
     * @throws IllegalArgumentException where the supplied arrays are null or empty
     */
    public static boolean isEqual(int[] array1, int[] array2) {
        boolean equal = true;
        if (array1 == null || array1.length == 0 || array2 == null || array2.length == 0) {
            throw new IllegalArgumentException("Cannot check arrays that are null or empty");
        }
        Arrays.sort(array1);
        Arrays.sort(array2);
        if (array1.length != array2.length) {
            equal = false;
        }
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                equal = false;
            }
        }
        return equal;
    }

    /**
     * finds if two supplied arrays are equal(same data in a different order)
     *
     * @param array1 The first of two arrays to check if they are equal
     * @param array2 The second of two arrays to check if they are equal
     * @return the result of whether the two supplied arrays are equal
     * @throws IllegalArgumentException where the supplied arrays are null or empty
     */
    public static boolean isSubset(int[] array1, int[] array2) {

        if (array1 == null || array1.length == 0 || array2 == null || array2.length == 0) {
            throw new IllegalArgumentException("Cannot check arrays that are null or empty");
        }
        int arr1Length = array1.length;
        int arr2Length = array2.length;
        boolean numFound = false;
        for (int i = 0; i < arr2Length; i++) {
            for (int j = 0; j < arr1Length; j++) {
                if (array2[i] == array1[j]) {
                    numFound = true;
                    array1[j] = -1;
                    break;
                }
            }
            if (!numFound) {
                return  false;
            }
        }
        return true;
    }

    /**
     * finds the largest number of a supplied array
     * @param array  the array of integers to search through
     * @return the largest integer in the array
     * @throws IllegalArgumentException where the supplied array is null or empty
     */
    public static int getMax(int[] array) {

        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Cannot find target value in a null empty array");
        }
        int max = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= max) {
                max = array[i];
            }
        }
        return max;
    }
}