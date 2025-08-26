package recursion;

public class binarySearch {
    public static int Binary(int[] arr, int start, int end, int target){
        if (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] > target) {
                return Binary(arr, start, mid - 1, target);
            } else {
                return Binary(arr, mid + 1, end, target);
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        int arr[]={2,3,4,5,7,8};
        int start=0;
        int end=arr.length-1;
        int target= 9;
        System.out.println(Binary(arr,start,end, target));
    }
}
