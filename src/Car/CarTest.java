package Car;

import java.util.Scanner;

public class CarTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Car cararry[] =new Car[3];
        for (int i = 0; i < cararry.length; i++) {
            String brand=scanner.next();
            double price=scanner.nextDouble();
            String color= scanner.next();
            cararry[i]=new Car();
            cararry[i].setBrand(brand);
            cararry[i].setPrice(price);
            cararry[i].setColor(color);
        }
        for (int i = 0; i < cararry.length; i++) {
            System.out.println(cararry[i].getBrand()+" "+cararry[i].getPrice()+" "+cararry[i].getColor());
        }
    }
}
