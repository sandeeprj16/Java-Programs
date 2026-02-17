 class Swapping {
    public static void main(String[] args) {
        int a=12;
        int b=67;

        // int temp=a;
        // a=b;
        // b=temp;
        // System.out.println("A value is "+a);
        // System.out.println("B value is "+b);

        System.out.println("---------");
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("A value "+a);    System.out.println("B value "+b);
    }
}
