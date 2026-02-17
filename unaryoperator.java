public class unaryoperator {
    public static void main(String[] args) {
      int m= -8;
    int n=m-- - --m + m--;
    int p=n++ - --m + n--;
    int q= (m+=50);
    int r= (m+n+p+q)*2;
    boolean b=(m+n)<=(q+r-50);
     System.out.println(b);   
     System.out.println(n); 
     System.out.println(p); 
     System.out.println(q); 
     System.out.println(r); 
    }
   
}
