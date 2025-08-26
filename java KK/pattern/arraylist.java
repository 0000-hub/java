package pattern;
import java.util.ArrayList;



public class arraylist {
    static void
     reverseList(ArrayList<Integer> list){
        int i=0,j=list.size()-1;
    
        while(i<j){
            Integer temp=Integer.valueOf(list.get(i));
            list.set(i,list.get(j));
            list.set(j, temp);
            i++;
            j--;
        } 

        }
    
    public static void main(String[] args) {
        Integer i=Integer.valueOf(4);
        System.out.println(i);
        ArrayList<Integer>l1=new ArrayList<Integer>();
        l1.add(4);
        l1.add(6);
        l1.add(7);
        l1.add(9);
        // for(int j=0;j<l1.size();j++){
        //     System.out.println(l1.get(j));

        // }
        
        System.out.println(l1);
            // l1.add(1,100);
            // System.out.println(l1);
            // l1.set(1,10);
            // System.out.println(l1);
       reverseList(l1);
        System.out.println(l1);
    }
}
