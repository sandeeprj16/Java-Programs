import java.util.Scanner;

public class FinallyKotak {
    
    public static void main(String[] args) {
     
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter indx number");
        int n = sc.nextInt();
        int []arr={12,3,4,5,6,6,6};

       try{
            System.out.println(arr[n]);
       } 
       catch(Exception e){
        System.out.println("IndexOUTOfBound EXception");
       }finally{
        System.out.println("Thank you for visiting sandy lap !");
       }
    }
}
