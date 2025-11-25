package Test;

import java.util.Random;

public class 综合练习03 {
    public static void main(String[] args) {
        String list;
        String list1="";
        Random random = new Random();
        int a=random.nextInt(10)+1;
        for (int i = 0; i <= 4; i++) {

            int result;

            if (random.nextInt() % 2 == 0) {
                result = random.nextInt(25) + 65;
            } else
                result = random.nextInt(25) + 97;
            list= String.valueOf((char) (result));
            list1=list1+list;

        }
        System.out.print(list1+a);
    }
}
