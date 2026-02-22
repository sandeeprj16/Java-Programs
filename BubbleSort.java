public class BubbleSort {
    static void printArray(int array[]){
       for (int i = 0; i < array.length; i++) {
        System.out.print(array[i]+ " ");
       }
       System.out.println();
    }
    

    public static void main(String[] args) {
        System.out.println("Bubble Sorting");
        int array[]={9,4,8,6,7,2,1};

        // time complexity =O(n^2)
        // bade value ko last me dalna

        for (int i = 0; i < array.length-1; i++) {
            for(int j=0;j<array.length-1-i;j++){
                if(array[j]>array[j+1]){
                    int tempVar=array[j];
                    array[j]=array[j+1];
                    array[j+1]=tempVar;
                }
            }
        }
        printArray(array);
    }
}




//sandeepcm