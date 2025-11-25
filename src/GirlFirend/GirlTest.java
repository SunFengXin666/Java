package GirlFirend;

public class GirlTest {
    public static void main(String[] args) {
        Girl gilrarry[]=new Girl[4];
        gilrarry[0]=new Girl("小美",18,'女',"钓鱼");
        gilrarry[1]=new Girl("小强",19,'女',"吃饭");
        gilrarry[2]=new Girl("小张",20,'女',"睡觉");
        gilrarry[3]=new Girl("小黑",27,'女',"喝酒");
        int avg=(gilrarry[0].getAge()+gilrarry[1].getAge()+gilrarry[2].getAge()+gilrarry[3].getAge())/4;
        for (int i = 0; i < gilrarry.length; i++) {
            if (gilrarry[i].getAge()<avg){
                gilrarry[i].girlfirend();
            }
        }
    }
}
