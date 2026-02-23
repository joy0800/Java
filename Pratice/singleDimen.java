package Pratice;
public class singleDimen {
    public static void main(String[] args) {

        
        int j[] = new int[5];
        j[0]=10;
        j[1]=20;
        j[2]=30;
        j[4]=50;
        // int j[] = {10,20,30,0,50}; another to initalize


        /*
        for another to intilaize is 
        int j[];
        j = new int[] {10,20,30,0,50};
         */



        for(int i=0;i<j.length;i++) {
            System.out.println(j[i];) //Output:- [10,20,30,0,50]
        }

        // int sum = j[0] + j[1] + j[2] + j[3] + j[4];
        // System.out,println(sum);  //Output:-110

        // int i=0;
        // while(i<j.length) {
        //     System.out.println(j[i]);Output:- [10,20,30,0,50]
        //     i++;
        // }
    }
}