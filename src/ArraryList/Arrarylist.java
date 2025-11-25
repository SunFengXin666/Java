package ArraryList;

import java.util.ArrayList;
import java.util.Scanner;

public class Arrarylist {
    public static void main(String[] args) {
        User user1 = new User("1001", "孙风鑫1", "123456");
        User user2 = new User("1002", "孙风鑫2", "123456");
        User user3 = new User("1003", "孙风鑫3", "123456");
        ArrayList<User> arrayList = new ArrayList<>();
        arrayList.add(user1);
        arrayList.add(user2);
        arrayList.add(user3);
        Scanner scanner = new Scanner(System.in);
        String num = scanner.next();
        boolean flag=getnum(arrayList,num);
        System.out.println(flag);
    }

    public static boolean getnum(ArrayList<User> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            User user = list.get(i);
            String uid = user.getId();
            if (uid.equals(id)){
                return true;
            }
        }
        return false;
    }
}
