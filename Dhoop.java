
// Checked Exception .... InterruptedException
public class Dhoop {
    public static void main(String[] args) {
        System.out.println(" Main Start");

        for (int r=1;r<=5;r++){
            for(int c=1;c<=5;c++){

                System.out.print("* ");
                
                try {
                    Thread.sleep(400);
                } catch (InterruptedException e) {
                    // TODO: handle exception
                    System.out.println("Handle");
                }
            }
            System.out.println();
        }
        System.out.println("Main end");
    }
}
