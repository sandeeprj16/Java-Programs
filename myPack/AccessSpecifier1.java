
public class AccessSpecifier1 {
    public int a=05;
   private int b=16;
   protected int c=01;
    int d=14;

    public void test1(){
        System.out.println("1 public"+a);
    }
    private void test2(){
        System.out.println("2 private");
    }
    protected void test3(){
        System.out.println("3 protected");
    }
    void test4(){
        System.out.println("4 normal");
    }
    
 
    public static void main(String[] args) {
        AccessSpecifier1 g1=new AccessSpecifier1();
        System.out.println(g1.a);
        System.out.println(g1.b);
        System.out.println(g1.c);
        System.out.println(g1.d);
        g1.test1();
    }
}
