package recursion;

public class sort {
 static boolean Sorting(int []arr,int start){
    if( start<arr.length-1 && arr[start]<=arr[start+1] ){
       return Sorting(arr,start+1);
    }
    else if(start<arr.length-1&& arr[start]!=arr[start+1]  ){
        return false;
    }
    return true;


}

    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        System.out.println(Sorting(arr,0));
    }



}
