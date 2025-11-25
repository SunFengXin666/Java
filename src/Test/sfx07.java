package Test;

import java.util.Random;

public class sfx07 {
    public static void main(String[] args) {
        Random random = new Random();

       for (int i=0; i<100;i++){
           int x = random.nextInt(20);
           System.out.println(x);
       }
    }
}
