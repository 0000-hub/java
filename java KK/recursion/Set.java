package recursion;

import java.util.ArrayList;

public class Set {
    public static void main(String[] args) {
    subSetRet("","123");
    }
    static void subSet(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        subSet(p+ch,up.substring(1));
        subSet(p,up.substring(1));
    }
    static ArrayList<String> subSetRet(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch=up.charAt(0);
        ArrayList<String> left=subSetRet(p+ch,up.substring(1));
        ArrayList<String> right= subSetRet(p,up.substring(1));
        left.addAll(right);
        return left;
    }
}
