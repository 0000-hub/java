package recursion;

import java.util.Arrays;

public class Quicksort {
    static void swap(int []arr,int start,int end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }
    static void quickSort(int []arr,int low,int hi){
        if(low>=hi){
            return;
        }
        int start=low;
        int end=hi;
        int mid =start+(end-start)/2;
        int pivot=arr[mid];
        while(start<=end){
            while(arr[start]<pivot){
            start++;
            }
            while(arr[end]>pivot){
            end--;
            }
            if(start<=end){
                swap(arr,start,end);
            start++;
            end--;
            }
        }
        quickSort(arr,low,end);
        quickSort(arr,start,hi);
    }


    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 29, 1};
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
   }}
//package recursion;
//
//import java.util.Arrays;
//
//public class Quicksort {
//    static void swap(int []arr, int start, int end) {
//        int temp = arr[start];
//        arr[start] = arr[end];
//        arr[end] = temp;
//    }
//
//    static void quickSort(int []arr, int low, int hi) {
//        if (low >= hi) {
//            return;
//        }
//
//        int start = low;
//        int end = hi;
//        int mid = start + (end - start) / 2;
//        int pivot = arr[mid];
//
//        while (start <= end) {
//            while (arr[start] < pivot) {
//                start++;
//            }
//            while (arr[end] > pivot) {
//                end--;
//            }
//            if (start <= end) {
//                swap(arr, start, end);
//                start++;
//                end--;
//            }
//        }
//
//        // Recursively sort the partitions
//        quickSort(arr, low, end);
//        quickSort(arr, start, hi);
//    }
//
//    public static void main(String[] args) {
//        int[] arr = {5, 4, 3, 2, 11};
//        quickSort(arr, 0, arr.length - 1);
//        System.out.println(Arrays.toString(arr));
//    }
//}
