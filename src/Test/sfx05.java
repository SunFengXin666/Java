package Test;

import java.util.Scanner;

public class sfx05 {
    public static void main(String[] args) {
        Scanner rs = new Scanner(System.in);
        int x= rs.nextInt();
        for (int i=0;i<=x;i++){
            if(i*i==x){
                System.out.println(i);
                break;

            } else if (i*i>x) {
                System.out.println(i-1);
                break;
            }
        }
    }
}
