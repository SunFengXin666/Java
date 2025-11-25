package Test;

import java.util.Scanner;

public class 综合练习052 {
    public static void main(String[] args) {
        int[] newArr = scores();
        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]);
        }
        int max=getmax(newArr);
        int min=getmin(newArr);
        int sum=getsum(newArr);
        double avg= (double) (sum - max - min) / (newArr.length-2);
        System.out.println("最高成绩："+max);
        System.out.println("最低成绩:"+min);
        System.out.println("平均成绩成绩："+avg);
    }
public static int getmax(int[] newArr){
    int max=newArr[0];
    for (int i = 0; i < newArr.length; i++) {
        if (newArr[i]>max){
            max=newArr[i];
        }
    }
    return max;
}

    public static int getmin(int[] newArr){
        int min=newArr[0];
        for (int i = 0; i < newArr.length; i++) {
            if (newArr[i]<min){
                min=newArr[i];
            }
        }
        return min;
    }
public static int getsum(int[] newArr){
        int sum=0;
    for (int i = 0; i < newArr.length; i++) {
        sum+=newArr[i];
    }
    return sum;
}

    public static int[] scores(){
        int[] arr=new int[6];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < arr.length;) {
            System.out.println("请输入成绩");
            int score= scanner.nextInt();
            if (score>=0&&score<=100) {
                arr[i] = score;
                i++;
            }
        }
        return arr;
    }
}
