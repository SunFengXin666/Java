package Test;

import java.util.Scanner;

public class 综合练习06 {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        int num= scanner.nextInt();
        int num1=num;
        int num2;
        int num3=0;
        int[] arr=new int[100];
        int count=0;
        while(num!=0){
            num=num/10;
            count++;
        }
        for (int i = 0; i <count; i++) {
            num2=num1%10;
            num1=num1/10;
            arr[i]=num2;
        }
        for (int i = 0; i < count; i++) {
            arr[i]=(arr[i]+5)%10;
        }
        for (int i = 0; i<count; i++) {
            num3=num3*10+arr[i];
        }
        System.out.println(num3);
    }
}
