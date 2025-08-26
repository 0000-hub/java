package recursion;

public class maze {
    public static void main(String[] args) {
        path(3,3,"");
    }
    static int count(int row , int col){
        if(row==1  ||  col==1){
            return 1;
        }

            int i = count(row-1,col);

            int j= count(row,col-1);

        return i+j;
    }
    static void path(int row , int col, String p){
        if(row==1  && col==1){
            System.out.println(p);
        }
        char ch='D';
        char ch2='R';
        if(row>1) {
            path(row - 1, col, p + ch);
        }
        if(col>1){
        path(row,col-1,p+ch2);
    }
    }
}
