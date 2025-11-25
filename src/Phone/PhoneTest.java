package Phone;

import ShopArrary.Product;

public class PhoneTest {
    public static void main(String[] args) {
    Phone phone1=new Phone("小米",1999,"白色");
    Phone phone2 =new Phone("苹果",2500,"红色");
    Phone phone3=new Phone("华为",19999,"黑色");
    Phone arr[]=new Phone[3];
    arr[0]=phone1;
    arr[1]=phone2;
    arr[2]=phone3;
    double avg=(phone1.getPrice()+phone2.getPrice()+phone3.getPrice()/3);
        System.out.println(avg);
    }
}