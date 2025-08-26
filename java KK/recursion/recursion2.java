package recursion;

public class recursion2 {
    static void remove_A(char[] str,int start,char[]copy,int i){
        if(start<str.length-1) {
            if (str[start] == 'a') {
            remove_A(str,start+1,copy,i);
            }
            else{
                copy[i]=str[start];
                remove_A(str,start+1,copy,i+1);
            }
            for(int k=0;k<str.length;k++){
                str[k]=copy[k];
            }
        }
    }

    public static void main(String[] args) {
        char[] str = "dafdfa".toCharArray();
        char[] copy = new char[str.length];
        remove_A(str, 0, copy, 0);

        // Printing the modified array
        for (char c : str) {
            if (c != '\0') {
                System.out.print(c);
            }
        }
    }
}
