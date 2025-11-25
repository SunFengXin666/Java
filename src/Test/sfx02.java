package Test;

import java.util.Scanner;

public class sfx02 {
    public static void main(String[] args) {
        Scanner rs = new Scanner(System.in);
         int x= rs.nextInt();
         int y=x;
         int num = 0;
         while(x!=0){
             int ge = x%10;
             x=x/10;
             num=num *10+ge;

         }
        if(num==y){
            System.out.println("这个数字是回文数");
        }else
            System.out.println("这个数字不是回文数");
    }
}
