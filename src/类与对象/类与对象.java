package 类与对象;

public class 类与对象 {
    private String name;
    private int age1=20;
    private int age;
    String gender;
    public void setName(String name){
        this.name=name;
    }
    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age>18&&age<50){
            this.age=age;
        }else
            System.out.println("非法参数");
    }

    public int getAge() {
        return age;
    }

    public void sleep(){
        System.out.println("睡觉");
    }
//    public void method(){
//        age1=10;
//        System.out.println(age1);
//        System.out.println(this.age1);
//    }
}
