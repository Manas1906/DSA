package Basics;

//O(n) - Linear time examples
public class LinearTime {
    // Finding an element in an unsorted array
    public int linearSearch(int[] arr, int target){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

// Calculating sum of all elements in an array
    public int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum = sum + num;
        }
        return sum;
    }

// Finding max element
    public int maxArray(int[] arr){
        int max=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max=arr[i];
            }
        }
        return max;
    }

// Printing all elements in an array
    public void printAll(int[] arr){
        for (int num : arr) {
            System.out.println(num);
        }
    }
}
