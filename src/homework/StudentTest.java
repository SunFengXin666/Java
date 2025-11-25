package homework;

public class StudentTest {
    public static void main(String[] args) {
        Student stu1=new Student();
        stu1.setName("孙风鑫1");
        stu1.setScore(80l);
        Student stu2=new Student("孙风鑫2",90l);
        System.out.println(stu1.getName());
        System.out.println(stu1.getScore());
        System.out.println(stu2.getName());
        System.out.println(stu2.getScore());
    }
}
