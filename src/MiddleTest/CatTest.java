package MiddleTest;

import java.util.Objects;
import java.util.Scanner;

public class CatTest {
    public static void main(String[] args) {
        Cat cat1=new Cat();
        cat1.setName("小花");
        cat1.setAge(3);
        cat1.setColor("白色");
        Cat cat = new Cat("cao");
        String b=cat.getName();
        Cat cat3=new Cat();
        String a=cat3.name="哈哈哈";
        System.out.println(a);
        Cat cat2=new Cat();
        cat2.setName("小白");
        cat2.setAge(3);
        cat2.setColor("花色");
        Scanner scanner=new Scanner(System.in);
        String name=scanner.next();
        if(name.equals(cat1.getName())){
            System.out.println("姓名："+cat1.getName());
            System.out.println("年龄："+cat1.getAge());
            System.out.println("颜色："+cat1.getColor());

        } else if (name.equals(cat2.getName())) {
            System.out.println("姓名："+cat2.getName());
            System.out.println("年龄："+cat2.getAge());
            System.out.println("颜色："+cat2.getColor());
        }else
            System.out.println("请重新输入");

    }
}
