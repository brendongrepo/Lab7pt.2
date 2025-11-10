import java.util.Arrays;

/**
 * ArrayMethods:
 *  1) Counts how many elements are stored in the array.
 *  2) Calculates the sum of all values in the array.
 *  3) Computes and returns the average of the array's values.
 *  4) Determines the largest (maximum) element in the array.
 *  5) Determines the index of the largest (maximum) element in the array.
 *  6) Prints an integer array in a formatted style.
 *
 * @author Brendon Grepo, bgrepo@student.sdccd.edu
 * @version v1.1
 * @since 11/9/2025
 */
public class ArrayMethods {
    //instance field
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Default constructor that initializes the array used for all method
     * operations in this class. The values are preset.
     */
    public ArrayMethods(){
    }
    //methods
    /**
     * Counts how many elements are in myArray using an enhanced for loop.
     * @return the number of elements in the array
     */
    public int count() {
        int elementCount = 0;
        for (int ignoredElement : myArray) {
            elementCount++;
        }
        return elementCount;
    }

    /**
     * Sums all elements in myArray.
     * @return the sum of the array elements
     */
    public int sum() {
        int runningSum = 0;
        for (int value : myArray) {
            runningSum += value;
        }
        return runningSum;
    }

    /**
     * Computes the average of myArray.
     * @return the average as a double
     */
    public double average() {
        return (double) sum() / count();
    }

    /**
     * Finds the largest value in myArray.
     * @return the maximum value
     */
    public int findMax() {
        int maxValue = myArray[0];
        for (int value : myArray) {
            if (value > maxValue) {
                maxValue = value;
            }
        }
        return maxValue;
    }

    /**
     * Finds the index of the largest value in myArray.
     * If multiple equal maxima exist, returns the left-most index.
     * @return the index of the maximum value
     */
    public int findIndexOfMax() {
        int maxIndex = 0;
        for (int index = 1; index < myArray.length; index++) {
            if (myArray[index] > myArray[maxIndex]) {
                maxIndex = index;
            }
        }
        return maxIndex;
    }

    /**
    prints an int array, nicely formatted
    @param inArray int array to print
     */
    public void print(int[ ] inArray)
    {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }
    //part 2
    /**
     * Returns the last index at which target appears in myArray.
     * If the target does not appear, returns -1.
     *
     * @param target the value to search for
     * @return the last index of target, or -1 if not found
     */
    public int findLast(int target) {
        for (int index = myArray.length - 1; index >= 0; index--) {
            if (myArray[index] == target) {
                return index;
            }
        }
        return -1;
    }

    /**
     * Finds all occurrences of target in myArray and returns an array
     * containing the indices where target occurs. This uses two passes:
     * one to count matches and one to collect indices.
     *
     * @param target the value to search for
     * @return a new int[] containing the indices of all matches
     */
    public int[] findAll(int target) {
        int matchCount = 0;
        for (int value : myArray) {
            if (value == target) {
                matchCount++;
            }
        }
        int[] indices = new int[matchCount];
        int writePos = 0;
        for (int index = 0; index < myArray.length; index++) {
            if (myArray[index] == target) {
                indices[writePos++] = index;
            }
        }
        return indices;
    }

    /**
     * Creates and returns a deep copy of myArray.
     * @return a new int[] containing the same values as myArray
     */
    public int[] copyArray() {
        int[] copy = new int[myArray.length];
        for (int index = 0; index < myArray.length; index++) {
            copy[index] = myArray[index];
        }
        return copy;
    }

    /**
     * Provides direct access to the internal array reference.
     * Mutating the returned array will mutate this object's state.
     *
     * @return the internal myArray reference
     */
    public int[] getArray() {
        return myArray;
    }

    /**
     * Reverses the contents of the provided array in place.
     *
     * @param array the array to reverse
     */
    public void reverseArray(int[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }
}