import java.util.Scanner;

public class Question1 {
    public static void main(String[] args){

        /*
        1️⃣ Write a program that takes an integer input and generates output like below:
        Input: 4
        Output:
        1
        122
        122333
        1223334444
         */

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number");
        int n = sc.nextInt();

        for(int i = 0 ; i <= n; i++){
            for(int j = 1; j <= i; j++){
                for(int k = 1; k <= j; k++){
                    System.out.print(j);
                }
            }
            System.out.println();
        }


    }
}
