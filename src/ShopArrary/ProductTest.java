package ShopArrary;

public class ProductTest {
    public static void main(String[] args) {
        Product product1=new Product(001,"苹果",10.5,100);
        Product product2=new Product(002,"香蕉",12,200);
        Product product3=new Product(003,"西瓜",25,3000);
        Product arr[]=new Product[3];
        arr[0]=product1;
        arr[1]=product2;
        arr[2]=product3;
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].getId()+" "+arr[i].getName()+" "+arr[i].getPrice()+" "+arr[i].getKucun());
        }
    }
}
