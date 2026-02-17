class Rahul{
    Rahul(){

    }
    Rahul(int r){
        
    }
    Rahul(int r,int s){
        
    }
    Rahul(String r,int a){
        
    }
    Rahul(String s){
        System.out.println("RahulBai");
    }
}
public class Constructoroverloading2 {
    public static void main(String[] args) {
        Rahul r1=new Rahul();
        Rahul r2=new Rahul(10);
        Rahul r3=new Rahul("rahul",69);
        Rahul r4=new Rahul("BadBoy");
        System.out.println(r4);
    }
}
