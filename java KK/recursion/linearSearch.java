package recursion;

public class linearSearch {
    static boolean find(int []arr,int target,int index){
        if(index==arr.length){
            return false;
        }
        return arr[index]==target||find(arr,target,index+1);
    }

    public static void main(String[] args) {
        int []arr={1,23,43,54,23};
        System.out.println(find(arr,54,0));  
    }
}
