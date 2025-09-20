package Bai1_Variables;

public class LearnVariables {

    String address = "Hà Nội"; //biến toàn cục
    int zip_code = 12345; //biến toàn cục

    static String phone = "0965994307"; //Biến static

    public void sayHello() {
        int number = 100; //biến cục bộ
        int a = 5;
        int b;
        b = a + number;
        System.out.println(b);
        System.out.println(address);

        System.out.println(phone); //C1
        System.out.println(LearnVariables.phone); //C2: biến static được gọi thông qua Class
    }

    public void getInfor() {
        // System.out.println(number);
        System.out.println(zip_code);
    }

    public static void main(String[] args) {
        System.out.println(phone);

        LearnVariables lv = new LearnVariables();

        lv.zip_code = lv.zip_code + 5;
        System.out.println(lv.address);
        System.out.println(lv.zip_code);
    }
}
