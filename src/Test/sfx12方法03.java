package Test;

public class sfx12方法03 {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9};
        int copy[] = copyOfRange(arr,3,8);
        for (int i = 0; i < copy.length; i++) {
            System.out.println(copy[i]);
        }

    }

    public static int[] copyOfRange(int[] arr, int from, int to) {
        int[] newArr = new int[to - from];
        int index = 0;
        for (int i = from; i < to; i++) {
            newArr[index] = arr[i];
            index++;
        }
        return newArr;
    }
}
