package Test;

import java.util.Scanner;

public class sfx11方法02 {
    public static void main(String[] args) {
        int[] arr={10,20,30,40};
        int c =getsave(arr);
        System.out.println(c);



    }
    public static int getsave(int[]arr){
        Scanner scanner=new Scanner(System.in);
        int b= scanner.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==b){
                return b;
            }
        }
        return 0;
    }
}
