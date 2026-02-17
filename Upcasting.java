
class Father {
    int i =500;
}
class Son extends Father{
int x= 45;
    
}
class Daughter extends Father{
    int y=57;
}
public class Upcasting {
    public static void main(String[] args) {
        System.out.println("main start");
        Father f1=new Son(); //upcasting
        Daughter d1=(Daughter)f1; // ClassCastException
        System.out.println("main end");
    }
}
