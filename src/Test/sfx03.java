package Test;

import java.util.Scanner;

public class sfx03 {
    public static void main(String[] args) {
        Scanner rs = new Scanner(System.in);
        int chushu= rs.nextInt();
        int beichushu= rs.nextInt();
        int count=0;
        do {
            chushu=chushu-beichushu;
            count++;
        }while (chushu>=beichushu);
        System.out.println("商"+count);
        System.out.println("余数"+chushu);
    }
}
