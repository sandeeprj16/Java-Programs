class BMW {
    String color; int price; String model;
    BMW(String c,int p,String m){
        color=c;
        price=p;
        model=m;
    }
    void info(){
        System.out.println("color is "+color+" price is "+price+" model is "+model);
    }
}
public class AutomobileO {
    public static void main(String[] args) {
        BMW b1=new BMW("red", 3557, "X5");
        b1.info();
        BMW b2=new BMW("white", 35567, "X9");
        b2.info();
        BMW b3=new BMW("blue", 35457, "CD25");
        b3.info();
        
    }
}
