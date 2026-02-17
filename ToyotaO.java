class Fortuner{
    String color;
    int speed;
    int milage;

    Fortuner(String c,int s,int m){
        System.out.println("const start");
        color=c;
        speed=s;
        milage=m;
        System.out.println("const end");
    }

    void info(){
        System.out.println("color is "+color+"speed is "+speed+"milage is "+milage);
    }
}

public class ToyotaO {
    public static void main(String[] args) {
        System.out.println("main start");
        Fortuner f1=new Fortuner("black",200,8);
        f1.info();
        Fortuner f2=new Fortuner("white", 150, 6);
        f2.info();
        System.out.println("main end");
    }
}
