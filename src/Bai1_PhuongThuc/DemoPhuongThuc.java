package Bai1_PhuongThuc;

public class DemoPhuongThuc {
    //Hàm không trả về kết quả
    public static void login() {
        System.out.println("Set email");
        System.out.println("Set password");
        System.out.println("Click Login button");
    }

    //Hàm có trả về kết quả
    public static String getHeaderPage() {
        System.out.println("Dùng selenium lấy được cái Header Page.");
        String header = "Customer Summary";

        return header;
    }

    //Hàm không trả về kết quả + có tham số
    public static void login(String email, String password) {
        System.out.println("Set email:" + email);
        System.out.println("Set password:" + password);
        System.out.println("Click Login button");
    }

    //Phương thức  sum trả về kiểu int, là tổng của 2 tham số
    public static int sum(int a, int b) {
        return a + b;
    }

    public static int getCustomerTotal() {
//        Dùng selenium để getCustomerTotal
        int customerTotal = 350;
        return customerTotal;
    }

    public static int getCustomerDeActive() {
//        Dùng selenium để getCustomerTotal
        int customerDeActive = 150;
        return customerDeActive;
    }

    public static void main(String[] args) {
        login();
        String value = getHeaderPage();
        System.out.println(value);

        System.out.println("\n");
        login("admin", "12345A");

        int valueSum = sum(58, 62);
        System.out.println("\nTổng 2 số: " + valueSum);

        System.out.println("Tổng 2 hàm: " + (getCustomerTotal() + getCustomerDeActive()));
    }
}
