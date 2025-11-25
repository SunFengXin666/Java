package Test;

import java.util.Scanner;

public class sfx01 {
    public static void main(String[] args) {
        Scanner rs = new Scanner(System.in);
        int sum = 0;
        int a = rs.nextInt();
        int b = rs.nextInt();
        boolean c=a==b;
        if (a > b) {
            for (int i = b; i <= a; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    sum = sum + 1;
                }
            }
            System.out.println("一共有" + sum);
        } else if (a < b) {
            for (int i = a; i <= b; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    sum = sum + 1;
                }
            }
            System.out.println("一共有" + sum);
        } else if (c) {
            if (a % 3 == 0 && a % 5 == 0) {
                System.out.println("一共有2个");
            }
        }

    }
}
