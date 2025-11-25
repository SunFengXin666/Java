package String类;

public class 手机号截取 {
    public static void main(String[] args) {
//        String phone="15601447368";
//        String start=phone.substring(0,3);
//        String end=phone.substring(7);
//        String ph=start+"****"+end;
//        System.out.println(ph);
//        String id ="371424200306250334";
//        char cardid=id.charAt(16);
//        int a=cardid;
//        if (a%2!=0){
//            System.out.println("男");
//        }else
//            System.out.println("女");
        String mgc[]={"操你妈","傻逼"};
        String talks="你是不是傻逼，我操你妈";
        for (int i = 0; i < mgc.length; i++) {
            talks=talks.replace(mgc[i],"***");
        }
        System.out.println(talks);
    }
}
