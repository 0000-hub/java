package recursion;

public class numberOfSteps {
    public static int Reduce(int n,int steps){
        if(n==0){
            return steps;
        }
        if(n%2==0){
            return Reduce(n/2,steps+1);
        }
        return Reduce(n-1,steps+1);
    }

    public static void main(String[] args) {
        System.out.println(  Reduce(2,0));
    }
}
