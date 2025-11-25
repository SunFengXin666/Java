package Test;

import java.util.Scanner;

public class 综合练习05 {
    public static void main(String[] args) {
        int[]arr=new int[6];
        Scanner scanner=new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            arr[i]=scanner.nextInt();
        }
        int max=0;
        int min=0;
        for (int i=0; i<arr.length;i++){
            if (arr[i]>arr[max]){
               max=i;
            }
        }
        for (int i=0; i<arr.length;i++){
            if (arr[i]<arr[min]){
                min=i;
            }
        }
        arr[max]=0;
        arr[min]=0;
        double sum=0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]!=0){
                sum+=arr[i];
            }
        }
        System.out.println("平均分为:"+sum/4);
    }
}
