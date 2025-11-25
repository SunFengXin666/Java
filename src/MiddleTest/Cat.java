package MiddleTest;

public class Cat {
     String name;
     int age;
     String color;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    public Cat(){}
    public void printInfo(){
        System.out.println("姓名:"+name);
        System.out.println("年龄:"+age);
        System.out.println("颜色:"+color);
    }

    public Cat(String name) {
        this.name = name;
    }
}
