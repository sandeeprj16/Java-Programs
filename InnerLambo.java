 class Lambo {
    String colour ;
    int prize;
    int milage;

    void ride(){
        System.out.println("ride....");
    }

}
public class InnerLambo {
    public static void main(String[] args) {
        System.out.println("main start");

        Lambo l1= new Lambo();
        System.out.println("l1 address"+l1);

        System.out.println("-------");

        Lambo l2=new Lambo();
        System.out.println("l2 address"+l2);

        Lambo l3= new Lambo();
        System.out.println("l3 address"+l3);

        l1.colour="red";
        l2.prize=165;
    }
    
}
