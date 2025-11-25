package Test;

import java.util.Scanner;

public class 综合练习01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("经济仓请输入:1,头等舱请输入:2");
        int cost= scanner.nextInt();
        System.out.println("请输入月份1-12月");
        int mouth= scanner.nextInt();
        System.out.println("请输入票价");
        int ticket = scanner.nextInt();
        if (mouth>=5&&mouth<=10){
            double price=getprice(ticket,cost,0.85,0.9);
            System.out.println(price);
        }
        else if (mouth>=11||(mouth>=1&&mouth<=4)){
            double price=getprice(ticket,cost,0.65,0.7);
            System.out.println(price);
        }

    }
    public static int getprice(int ticket,int cost,double v0,double v1){
        if (cost==1){
            ticket = (int) ((int)ticket * v0);
        }else if(cost==2) {
            ticket = (int) ((int)ticket * v1);
        }else {
            System.out.println("没有这个仓位");
        }
        return ticket;
    }
}
