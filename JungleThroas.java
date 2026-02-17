
//throws 
public class JungleThroas {

    public static void mogli() throws InterruptedException,ArithmeticException{
        for(int i=0;i<=10;i++){
            System.out.println(i);
        }
    } 
    public static void main(String[] args) {
        try{
            mogli();
    }catch(Exception e){
        System.out.println("handle error");
    }
}
}