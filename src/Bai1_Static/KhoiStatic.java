package Bai1_Static;

public class KhoiStatic {
//    Khối static dùng để chạy trước hàm main hoặc trước nhất trong class.
//    Tự động chạy, không gọi lại sử dụng được.
//    Nếu class này được gọi trong class khác thì khối static cũng sẽ chạy.
    static{
        System.out.println("Setup môi trường");
    }

    public static void main(String[] args) {
        System.out.println("Login Test");
    }
}
