public class terneryoperator {
    public static void main(String[] args) {
        // int a = 7;
        // int b = 21 ;

    //     int min=(a<b)? a : b ;
    //      int max=(a>b)? a: b ;
    //     System.out.println(min);
    //     System.out.println((a>b)? a : a);
    //      System.out.println((a>b)? a : "ary");

    int price=800, bal=1500;
    String res=(price<=bal)?"kharidunga":"tu bhikari h";
    System.out.println(res);
    System.out.println("--------");
    double d=("rahul"=="sandy")? 16.10:30.06;
    System.out.println(d);
     System.out.println("--------");
     System.out.println(('A'==65)?420:706);
      System.out.println("--------");
      System.out.println((500<70)?500: "vadapav");
       System.out.println("--------");


       int s = 10 ;
       int r = 21 ;
       int j=69 ;

       int max = (s>r)?(s>j?s:j):(r>j)?r:j ;
        System.out.println(max);
    }
}
