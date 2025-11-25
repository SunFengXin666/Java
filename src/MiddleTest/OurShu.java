package MiddleTest;

public class OurShu {
    public static void main(String[] args) {
        int count=0;
        for (int i = 0; i <= 1000; i++) {
            if (i%2!=0){
                count+=i;
            }
        }
        System.out.println("1000以内奇数累加和为:"+count);
    }
}
