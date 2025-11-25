package String类;

import java.util.Scanner;

public class 金额转换 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入金额:");
        int money = scanner.nextInt();
        while (true) {
            if (money >= 0 && money <= 9999999) {
                NumBIg(money);
                break;
            } else
                System.out.println("金额无效");
            break;
        }
    }

    public static String NumBIg(int i) {
        String str[] = {"壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖", "拾"};
        int y = i;
        int z = i;
        int count = 0;
        int X = 1;
        int m=0;
        while (z != 0) {
            z = z / 10;
            count++;
        }
        for (int j = 0; j < count-1; j++) {
            X=X*10;
        }
        for (; count > 0; count--) {
            m = y / X;
            y=y-m*X;
            X = X / 10;
            System.out.print(str[m-1]);
            switch (count){
                case 1:
                    System.out.print(" 元 ");
                    break;
                case 2:
                    System.out.print(" 拾 ");
                    break;
                case 3:
                    System.out.print(" 佰 ");
                    break;
                case 4:
                    System.out.print(" 仟 ");
                    break;
                case 5:
                    System.out.print(" 万 ");
                    break;
                case 6:
                    System.out.print(" 拾 ");
                    break;
                case 7:
                    System.out.print(" 佰 ");
                    break;

            }
        }

        return str[1];
    }
}