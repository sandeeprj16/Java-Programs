
class CyberCab{
    int a;
    int b;
    String c;
    void San(){
        System.out.println(a+b+c);
    }
}
public class Tesla {
    public static void main(String[] args) {
        CyberCab t1=new CyberCab();
        CyberCab t2=new CyberCab();
        t1.a=124;
        t2.b=2345;
        t1.San();
        t2.San();
    }
    
}
