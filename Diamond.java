public class Diamond {
    public static void main(String[] args) {

   //Diamond 1


    //     int n=7;
    //     for(int r=1;r<=n;r++){

    //         for(int s=1 ; s<=(n-r);s++){
    //                 System.out.print(" ");
    //             }

    //              for(int k=1 ; k<=((2*r)-1);k++){
    //                 System.out.print("*");
    //             }

            
    //         System.out.println();
    // }

    // for(int r=n-1;r>=1;r--){

    //         for(int s=1 ; s<=(n-r);s++){
    //                 System.out.print(" ");
    //             }

    //              for(int k=1 ; k<=((2*r)-1);k++){
    //                 System.out.print("*");
    //             }

            
    //         System.out.println();
    // }



    //Diamond 2

    int n=9;
        for(int r=6;r<=n;r++){

            for(int s=1 ; s<=(n-r);s++){
                    System.out.print(" ");
                }

                 for(int k=1 ; k<=((2*r)-1);k++){
                    System.out.print("*");
                }

            
            System.out.println();
    }

    for(int r=n-1;r>=1;r--){

            for(int s=1 ; s<=(n-r);s++){
                    System.out.print(" ");
                }

                 for(int k=1 ; k<=((2*r)-1);k++){
                    System.out.print("*");
                }

            
            System.out.println();
    }
    }
    
}
