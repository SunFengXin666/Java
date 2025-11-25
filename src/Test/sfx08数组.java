package Test;

import java.util.Random;

public class sfx08数组 {
    public static void main(String[] args) {
        Random random = new Random();
        int ar1 = 0;
        double ar2 = 0;
        int count = 0;
        int[] ra = new int[10];
        for (int i = 0; i < 10; i++) {
            ra[i] = random.nextInt(100) + 1;
            System.out.println(ra[i]);
        }
        for (int i = 0; i < ra.length; i++) {
            ar1 = ar1 + ra[i];

        }

            ar2 = (double) ar1 / ra.length;

        System.out.println(ar1);
        System.out.println(ar2);
        for (int i = 0; i < ra.length; i++) {
            if (ra[i] < ar2) {
                count++;
            }

        }
        System.out.println(count);
    }
}
