package recursion;

public class Stream {
    public static void main(String[] args) {
    skipApple("","bapplccappld");
    }

//
//static void skip(String p,String up){
//    if(up.isEmpty()){
//        System.out.println(p);
//        return;
//    }
//    char ch=up.charAt(0);
//    if(up.charAt(0)=='a'){
//        skip(p,up.substring(1));
//    }
//    else{
//        skip(p+ch,up.substring(1));
//    }
//}
//}
static void skipApple(String p,String up) {
    if (up.isEmpty()) {
        System.out.println(p);
        return;
    }
    if (up.startsWith("app")) {
        if (up.startsWith("apple")) {
            skipApple(p+up.charAt(0), up.substring(1));
        } else {
            skipApple(p,up.substring(3));
        }
    } else {
        skipApple(p + up.charAt(0), up.substring(1));
    }
}
}
