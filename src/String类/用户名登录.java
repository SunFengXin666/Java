package String类;

import java.util.Scanner;

public class 用户名登录 {
    public static void main(String[] args) {
        String username = "qiafeng";
        String password = "123456";
        Scanner scanner = new Scanner(System.in);
        int count = 3;
        while (count > 0) {
            System.out.print("请输入用户名：");
            String userprintname = scanner.next();
            System.out.print("请输入密码：");

            String userprintpwd = scanner.next();
            if (userprintname.equals(username) && userprintpwd.equalsIgnoreCase(password)) {
                System.out.println("成功登录");
                break;
            } else if (count>1)
                System.out.println("密码错误，您还剩下"+(count-1)+"次机会");

            count--;
            if (count == 0) {
                System.out.println("三次机会已使用完");
            }
        }
    }
}
