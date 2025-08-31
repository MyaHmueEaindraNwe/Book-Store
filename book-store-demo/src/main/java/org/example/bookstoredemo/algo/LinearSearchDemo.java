package org.example.bookstoredemo.algo;
class A{}
public class LinearSearchDemo {
    /*
    Speed & Space
    O(n) = O(5000)
    O(log n)= O(16) =4
    O(n * n)
    bubble sort
    insertion sort
    selection sort

    O(1)

    merge sort - recursive -
    quick sort -
     */
    public static void main(String[] args) {
//        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
//        int searchNum = 3;
//        System.out.println("%s is found at %s.".formatted(searchNum,
//                linearSearch(arr,searchNum)));
        A a1 = new A();
        A a2 = new A();
        A a3 = a1;
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
    }
    public static int linearSearch(int[] arr, int target) {
        int i = 0;
        boolean isFound = false;
        while ( i!= arr.length && !isFound ) {
            isFound = arr[i] == target;
            i++;
        }
        if(i == arr.length){
            return -1;
        }
        return i-1;
    }
}
