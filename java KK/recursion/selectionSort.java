package recursion;

public class selectionSort {
    static int getMaxindex(int []arr, int start, int last){
        int max = start;
        for(int i=start;i<last;i++){
            if(arr[i]>arr[max]){
                max=i;
            }
        }
        return max;
    }
    static void swap(int []arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
    public static void selection(int []arr,int last){
        if(last==0){
            return;
        }
            int maxIndex=getMaxindex(arr,0,last);
            swap(arr,maxIndex,last);
            selection(arr,last-1);

        }
    }

