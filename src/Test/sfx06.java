package Test;

import java.util.Scanner;

public class sfx06 {
    public static void main(String[] args) {
        Scanner rs = new Scanner(System.in);
        boolean flag=true;
        int x = rs.nextInt();
        for(int i=2;i<x;i++){
            if (x%i==0) {
                flag = false;
                break;
            }
        }
        if (flag==true){
            System.out.println("是质数");
        }else
            System.out.println("不是质数");
    }
}
