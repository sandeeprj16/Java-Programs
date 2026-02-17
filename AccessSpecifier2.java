import myPack.*;

public class AccessSpecifier2 {
    public static void main(String[] args) {
        AccessSpecifier1 s1 = new AccessSpecifier1();

        System.out.println(s1.a);
       // System.out.println(s1.b);  // b has private a.s
        System.out.println(s1.c);
        System.out.println(s1.d);
    }
    
}
