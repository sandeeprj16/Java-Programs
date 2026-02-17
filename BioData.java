import java.util.Scanner;

public class BioData {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your Name :");
        String name=sc.nextLine();

        System.out.print("Enter your age :");
        int s=sc.nextInt();

        System.out.print("Enter Gender: ");
        char gen=sc.next().charAt(1);

        System.out.println("ENter Percentage");
        double per=sc.nextDouble();

        System.out.print("Enter your number: ");
        int no=sc.nextInt();
        
        
        System.out.println("----------");
        System.out.println("this is your info which you enter ->");
        System.out.println("Name is: "+name);
        System.out.println("age is: "+s);
        System.out.println("Gender is: "+gen);
        System.out.println("Percentage is: "+per);
        System.out.println("Your number is: "+no);




    }
}
