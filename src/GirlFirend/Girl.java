package GirlFirend;

public class Girl {
    private String name;
    private int age;
    private char sex;
    private String love;

    public Girl(String name, int age, char sex, String love) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.love = love;
    }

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

    public char getSex() {
        return sex;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    public String getLove() {
        return love;
    }

    public void setLove(String love) {
        this.love = love;
    }
   public Girl(){
   }
   public void girlfirend(){
       System.out.println("姓名："+name);
       System.out.println("年龄："+age);
       System.out.println("性别："+sex);
       System.out.println("爱好："+love);
   }
}
