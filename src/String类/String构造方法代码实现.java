package String类;

public class String构造方法代码实现 {
    public static void main(String[] args) {
        String name="孙风鑫";
        System.out.println(name);
        String name1=new String();
        char ch1[]={'a','b','c','d'};
        String s1=new String(ch1);
        System.out.println(s1);
        byte b1[]={97,98,99,100};
        String s2=new String(b1);
        System.out.println(s2);
    }
}
