
 class Thar {
String color;
int speed;
int prize;
double mil;

void Details(){
    System.out.println("color car is " +color+ " speed is " +speed+ "prize " +prize+" milage "+mil);
}
    
}
public class Mahindra {
 public static void main(String[] args) {
    Thar t1=new Thar();
   
    t1.color="blue";
    t1.prize=123;
    t1.speed=1400;
     t1.Details();
    System.out.println("-------");

    Thar t2=new Thar();
    t2.Details();
    t2.color="red";
    //t2.color="blue";
    t2.prize=129;
    t2.speed=1400;
    t2.mil=23.34;
    System.out.println("--------");
 }   
}
