// public class forloop {
//  public static void main(String args[]){
//     for (int i=1; i<=20;i=i+2){
//         System.out.println(i);
//     }
//  }
// }

// public class forloop {
//  public static void main(String args[]){
//     for (int i=1; i<=20;i=i+2){
//         if (i==1) {
//             System.out.println(i);
//         }
//     }
//  }
// }

//print table of any number :
// import java.util.Scanner;
// public class forloop {
//  public static void main(String args[]){
//     Scanner sc =new Scanner(System.in);
//     int num=sc.nextInt();

//     for (int i=1; i<=10;i++){
//         System.out.println(num+" X "+i+" ="+(num*i));
//  }
//  }}

//to print no from 80 to 50 in reverse order :
// public class forloop {
//  public static void main(String args[]){
//     for (int i=80; i>=50;i--){
//         System.out.println(i);
//  }
//  }}

//print table of 12
// import java.util.Scanner;
// public class forloop {
//  public static void main(String args[]){
//     Scanner sc =new Scanner(System.in);
//     int num=sc.nextInt();
//     for (int i=1; i<=10;i++){
//         System.out.println(num+" X "+i+" ="+(num*i));
//  }
//  }}

//print no. which divisible by 6 from 30 to 60
// public class forloop {
//     public static void main(String[] args) {
//         for(int i=30; i<=60; i++){
//             if (i%6==0) {
//                 System.out.println(i);
//             }
//         }
//     }
//     }

// print no. from -30 to -50
// public class forloop {
// public static void main(String[] args) {
//     for(int i=-30; i>=-50;i--){
//         System.out.println(i);
//     }
// }
// }

//print odd no. from 40 to 20
// public class forloop {

//     public static void main(String[] args) {
//         for(int i=40;i>=20;i--){
//             if (i%2!=0) {
//                 System.out.println(i);
//             }
//         }
//     }
// }

//to print odd no. from -30 to 0
// public class forloop {
//     public static void main(String[] args) {
//         for(int i=-30; i<=0;i++)
//         if (i%2!=0) {
//             System.out.println(i);
//         }
//     }
// }

//print even no. from 20 to 40
// public class forloop {
// public static void main(String[] args) {
//     for(int i=20; i<=40; i++){
//         if (i%2==0) {
//             System.out.println(i);
//         }
//     }
// }
// }

// print multiple of 10 from 0 to 100
// public class forloop {
//     public static void main(String[] args) {
//         for(int i=0; i<=100;i++){
//             if (i%10==0){
//                 System.out.println(i);
//             }
//         }
//     }
// }

//print no. divisible by 3 from 90 to 60
// public class forloop {
// public static void main(String[] args) {
//     for(int i=90;i>=60;i--){
//         if (i%3==0) {
//             System.out.println(i);
//         }
//     }
// }    
// }

//print no. -150 to 100
// public class forloop {
// public static void main(String[] args) {
//     for(int s=-150; s<=100;s++){
//         System.out.println(s);
//     }
// }    
// }

//print A to Z
// public class forloop {
// public static void main(String[] args) {
//     for(char s='A'; s<='Z';s++){
//         System.out.println(s);
//     }
// }    
// }

// print A to Z with anather method 


// HOMEWORK ->

// 1] Print 20 to 40
// public class forloop {
//     public static void main(String[] args) {
//         for(int s=20; s<=40; s++){
//             System.out.println(s);
//         }
//     }
// }

// while
// public class forloop {
//     public static void main(String[] args) {
//         int i=20;
//         while (i<=40) {
//             System.out.println(i);
//             i++;
//         }
//     }
// }

// do while
// public class forloop {
//     public static void main(String[] args) {
//         int i=20;
//         do {
//             System.out.println(i);
//             i++;
//         } while (i<=40);
//     }
// }

// 2] print even no. from 60 to 80
// public class forloop {
// public static void main(String[] args) {
//     for (int s=60; s<=80; s+=2){
//         System.out.println(s);
//     }
// }    
// }

// while
// public class forloop {
//     public static void main(String[] args) {
//         int s=60;
//         while (s<=80) {
//             System.out.println(s);
//             s++;
//         }
//     }
// }

// do while
// public class forloop {
//     public static void main(String[] args) {
//         int i=60;
//         do {
//             System.out.println(i);i++;
//         } while (i<=80);
//     }
// }

// 3] print a table using scanner 
// import java.util.Scanner;
// public class forloop {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner(System.in);
//         System.out.print("enter no: ");
//         int s=sc.nextInt();
//         for(int i=1; i<=10;i++){
//             System.out.println(i*s);
//         }
//     }
// }

// while

// import java.util.Scanner;
// public class forloop {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner(System.in);
//         int i =sc.nextInt();
//         int s=1;
//         while (s<=10) {
//             System.out.println(i*s);
//             s++;
//         }
//     }
// }

// do while

// import java.util.Scanner;
// public class forloop {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int s=sc.nextInt();int i=1;
//         do {
//             System.out.println(i*s);
//             i++;
//         } while (i<=10);
//     }
// }

// 4] print no -10 to 0
// public class forloop {
//     public static void main(String[] args) {
//         for (int i =-10;i<=0;i++){
//             System.out.println(i);
//         }
//     }
// }

// while
// public class forloop {
//     public static void main(String[] args) {
//         int i=-10;
//         while (i<=0) {
//             System.out.println(i);
//             i++;
//         }
//     }
// }

// do while
// public class forloop {
//     public static void main(String[] args) {
//         int i=-10;
//         do {
//             System.out.println(i);i++;
//         } while (i<=0);
//     }
// }

// 5] print even no -40 to -30
// public class forloop {
//     public static void main(String[] args) {
//         for(int i=-40;i<=-30;i+=2){
//             System.out.println(i);
//         }
//     }
// }

// while
// public class forloop {
//     public static void main(String[] args) {
//         int i=-40;
//         while (i<=-30) {
//             System.out.println(i);
//             i++;
//         }
//     }
// }

// do while
// public class forloop {
//     public static void main(String[] args) {
//         int i=-40;
//         do {
//             System.out.println(i);i++;
//         } while (i<=-30);
//     }
// }

// 6] print odd no 70 to 50
// public class forloop {
//     public static void main(String[] args) {
//         for(int i=70;i>=50;i--){
//             if (i%2==1) {
//                 System.out.println(i);
//             }
//         }
//     }
// }

//while
//  class forloop {
//     public static void main(String[] args) {
//         int i=70;
//         while (i>=50) {
//                 if(i%2==1){
//             System.out.println(i);
//                 }
//             i--;
//         }
//     }
// }

// do while
//  class forloop {
//     public static void main(String[] args) {
//         int i=71;
//         do {
                
//             System.out.println(i);i-=2;
//         } while (i>=50);
//     }
// }

// 7] odd no 0 to 20 in reverse order
// public class forloop {
//     public static void main(String[] args) {
//         for(int i =20; i>=0;i--){
//             if (i%2==1) {
//                 System.out.println(i);
//             }
//         }
//     }
// }

// while 
// public class forloop {
//     public static void main(String[] args) {
//         int i=19;
//         while (i>=0) {
//             System.out.println(i);
//             i-=2;
//         }
//     }
// }

// do while
// public class forloop {
//     public static void main(String[] args) {
//         int i=90;
//         do {
//             System.out.println(i);i-=2;
//         } while (i>=0);
//     }
// }

// 8] print Z to A
//  class forloop {
//     public static void main(String[] args) {
//         for(char i='Z';i>='A';i--){
//             System.out.println(i);
//         }
//     }
// }

// while
// public class forloop {
//     public static void main(String[] args) {
//         char i='Z';
//         while (i>='A') {
//             System.out.println(i);i--;
//         }
//     }
// }

// do while
//  class forloop {
//     public static void main(String[] args) {
//         char i='A';
//         do {
//             System.out.println(i);i--;
//         } while (i<='Z');
//     }
// }

// 9] print A to Z using char
// public class forloop {
//     public static void main(String[] args) {
//         for(char i=65;i<=90;i++){
//             System.out.println(i);
//         }
//     }
// }

// while
// public class forloop {
//     public static void main(String[] args) {
//         char i=65;
//         while (i<=90) {
//             System.out.println((char) i);
//             i++;
//         }
//     }
// }

// do while
//  class forloop {
//     public static void main(String[] args) {
//         char i=65;
//         do {
//             System.out.println((char)i);i++;
//         } while (i<=90);
//     }
// }


// public class forloop {

//     public static void main(String[] args) {
//         char ch='Z';
//         while (ch>='A') {
//             System.out.println(ch+" -->"+(int)ch);
//             ch--;
//         }
//     }
// }

// to find sum of Nth natural numbers
// public class forloop {

//     public static void main(String[] args) {
//         int sum=0;
//         int num=5;
//         for(int i=1;i<5;i++){
//             sum=sum+i;
            
//         }
//         System.out.println(sum);
//     }
// }

//to find factorial of number

// import java.util.Scanner;

// public class forloop {

//     public static void main(String[] args) {
//         System.out.println("enter number");
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
// x
//          int fact=1;
       
//         for(int i=1;i<=num;i++){
         
//            fact = fact * i ;
           
//         }
//         System.out.println(fact); 
//     }
// }

//FIBONACCI SERIES

import java.util.Scanner;

public class forloop {

    public static void main(String[] args) {
        System.out.println("enter number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

         int n1=0;
         int n2=1;
         System.out.println(n1); 
         System.out.println(n2); 
       
        for(int i=1;i<=num;i++){
         int n3;
          
          
           
           n3=n1+n2;
           n1=n2;
           n2=n3;

           System.out.println(n3); 
           
        }
        
    }
}