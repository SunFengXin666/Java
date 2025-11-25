package 学生管理系统;
import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        ArrayList<Student> arrayList = new ArrayList<>();
        while (true) {
            login(arrayList);
        }

    }

    //添加
    public static void add(ArrayList<Student> arrayList) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入学号：");
        int id = scanner.nextInt();
        System.out.print("请输入姓名：");
        String name = scanner.next();
        System.out.print("请输入年龄：");
        int age = scanner.nextInt();
        System.out.print("请输入地址：");
        String address = scanner.next();
        Student student = new Student(id, name, age, address);
        arrayList.add(student);
    }

    //查询
    public static void select(ArrayList<Student> arrayList) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入姓名：");
        String name = scanner.next();
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i).getName().equals(name)) {
                System.out.println("学号："+arrayList.get(i).getId());
                System.out.println("姓名："+arrayList.get(i).getName());
                System.out.println("年龄："+arrayList.get(i).getAge());
                System.out.println("地址："+arrayList.get(i).getAddress());
            }else
                System.out.println("该学生不存在！");
        }
    }

    //删除
    public static void delete(ArrayList<Student> arrayList) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入学号：");
        int id = scanner.nextInt();
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i).getId() == (id)) {
                arrayList.remove(i);
            }else
                System.out.println("该学生不存在");
        }
    }

    //修改
    public static void update(ArrayList<Student> arrayList) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入学号：");
        int id = scanner.nextInt();
        System.out.print("请输入姓名：");
        String name = scanner.next();
        System.out.print("请输入年龄：");
        int age = scanner.nextInt();
        System.out.print("请输入地址：");
        String address = scanner.next();
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i).getId() == (id)) {
                arrayList.get(i).setId(id);
                arrayList.get(i).setName(name);
                arrayList.get(i).setAge(age);
                arrayList.get(i).setAddress(address);
            }else
                System.out.println("该学生不存在！");
        }
    }

    public static void login(ArrayList<Student> arrayList) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("----------欢迎来到学生管理系统----------");
        System.out.println("-------------1：添加学生--------------");
        System.out.println("-------------2：查找学生--------------");
        System.out.println("-------------3：修改学生--------------");
        System.out.println("-------------4：删除学生--------------");
        System.out.println("-------------5：退出--------------");
        int id = scanner.nextInt();
        switch (id) {
            case 1:
                System.out.println("添加学生");
                add(arrayList);
                break;
            case 2:
                System.out.println("查找学生");
                select(arrayList);
                break;
            case 3:
                System.out.println("修改学生");
                update(arrayList);
                break;
            case 4:
                System.out.println("删除学生");
                delete(arrayList);
                break;
            case 5:
                System.exit(0);
                break;
        }
    }
}
