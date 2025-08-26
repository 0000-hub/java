package recursion;

public class TotalZero {
          static int zero(int n,int count){

        if(n==0){
            return count;
        }
        if(n%10==0){
            return zero(n/10,count+1);
        }
        return zero(n/10,count);
    }

    public static void main(String[] args) {
        int count =0;
        System.out.println(zero(80030220,count));
    }
}
