import java.util.Scanner;

public class whhile {
    
    // public static void main(String[] args) {
        
    //     Scanner sc=new Scanner(System.in);
    //     int num=sc.nextInt();
    //     int temp=num;
    //     int rev=0;
       

    //     while (num>0) {
             

    //         int rem=num%10;
    //          rev=(rev*10)+rem;
    //          num =num/10;

            
    //     }
    //     System.out.println(rev);
    // }



    public static int rEV(int num,int rev){
           while (num>0) {
            int rem=num%10;
             rev=(rev*10)+rem;
             num =num/10;
            
           }
           return rev;
    }

    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int rev=0;
        int temp=num;

       int reverse=rEV(num, rev);

       if (temp==reverse) {
        System.out.println("palindrome");
        
       }else{
        System.out.println("not palindrome ");
       }
      

    }
}
