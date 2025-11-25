package MiddleTest;

public class Array {
    public static void main(String[] args) {
        double []arr={3.1,2.3,7.1,4.2,10.6,5.2};
        double min=arr[0];
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
            if (arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("\n最小值为："+min);
    }
}
