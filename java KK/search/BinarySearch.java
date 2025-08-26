package search;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        binarySearch(arr, 5);
    }    //return the index
    //return -1 if it does not exist
    static void binarySearch(int[]arr,int target){
       int x=arr.length;
       int y=0;
       int w=arr[(y+x)/2];
       if(arr[(y+x)/2]==target){
        System.out.println((x+y)/2);
        return;
    }
       if(arr[(y+x)/2]!=target){
       while(y<=x){
        if(w<target){
        y=w;
            x--;}
        else if(w>target){
            x=w; 
            y++; }   
        }System.out.println((y+x)/2);
}
else{
    System.out.println("maa chuda");}
}
}


