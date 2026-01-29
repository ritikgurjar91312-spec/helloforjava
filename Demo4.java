public class Demo4 {
    public static void main(String[] args){
        String a = "Ritik";
        String b = "Yash";

       int c = a.compareTo(b);

       if(c>0){
        System.out.println("positive");
       }else if(c<0){
        System.out.println("Negative");
       }else {
        System.out.println("equal");
       }

    }
}
