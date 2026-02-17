class Ferrari{
    int speed=230;
    String color="red";
    public void info(){
        System.out.println(color+" "+speed);
    }
    
}
public class Object {
    public static void main(String[] args) {
        System.out.println("sandy");
        System.out.println(new Ferrari().color);
        Ferrari f1=new Ferrari();
        
        Ferrari f2=new Ferrari();
        f2.info();
        f1.color="pink";
        f1.info();
        // f2.speed=21;
    }
}