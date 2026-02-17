class DrDoom{
    DrDoom(){
        System.out.println("A no parameter");
    }
    DrDoom(int a){
        System.out.println("B no parameter");
    }
    DrDoom(double a){
        System.out.println("C no parameter");
    }
    DrDoom(double a, int b){
        System.out.println("D no parameter");
    }
    DrDoom(int i,double j){
        System.out.println("E no parameter");
    }
}
public class ConstructorOverloading {
    public static void main(String[] args) {
        DrDoom d1=new DrDoom();
        DrDoom d2=new DrDoom(10);
        DrDoom d3=new DrDoom(15.6);
        System.out.println("h");
        DrDoom d4=new DrDoom(18.9,34);
        DrDoom d5=new DrDoom(12,43.4);
        System.out.println("f");
    }
}
