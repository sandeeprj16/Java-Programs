public class Nested {
    public static void main(String[] args) {
        // String email="sj537376@gmail.com";
        // int pass =12345;
        // if (email=="sj537376@gmail.com") {
        //     if (pass==12345) {
        //         System.out.println("login successful");
        //     }else {
        //         System.out.println("wrong password");
        //     }
        // }else{
        //     System.out.println("invalid email id");
        // }
       // int a=10, b=30, c=20, d=40;

        // if (a>b && a>c ) {
        //     System.out.println("a is larger");
        // }else if (b>a && b>c) {
        //     System.out.println("b is larger");
        // }else if(c>a && c>b)
        // {
        //     System.out.println("c is larger");
        // }
        // else{
        //     System.out.println("d is larger");
        // }

        //wjp to find the max of 3 no. using nested if
        int a=10,b=20,c=30;
        if (a>b ) {
            if(a>c){
                System.out.println(a+"a is largest");
            }else{
                System.out.println(c+"c is largest");
            }
        }else{
           if (b>c) {
            System.out.println(b+"b is largest value");
           }else{
            System.out.println(c+"c is greater");
           }
        }
    }
}
