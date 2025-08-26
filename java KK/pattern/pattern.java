package pattern;
import java.util.Scanner;

public class pattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter input");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=2*n;j++){
                System.out.print("*");
            }
            System.out.println();

        }

        
    }
    
}
