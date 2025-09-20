package Bai1_Array;

public class DemoArray {
    public static void main(String[] args) {

//        Khai báo mảng
        int mangSoNguyen[];

//        Khởi tạo mảng
        mangSoNguyen = new int[10];

//        Khai báo và khởi tạo mảng
        int mangSoNguyen2[] = new int[5];

//        Khai báo và khởi tạo mảng chuỗi
        String mangChuoi[] = new String[10];

//        Gán giá trị vào mảng
        mangChuoi[0] = "Dashboard"; //Gán giá trị vào vị trí thứ nhất (bắt đầu là 0)
        mangChuoi[1] = "Customer"; //Gán giá trị vào vị trí thứ hai
        mangChuoi[7] = "Tasks";

//        Truy xuất giá trị thủ công từng vị trí
        System.out.println(mangChuoi[0]);
        System.out.println(mangChuoi[1]);

        System.out.println("==========================");

//        Duyệt mảng để lấy giá trị ra
        for (int i = 0; i < mangChuoi.length; i++) {
            System.out.println(mangChuoi[i]);
        }

        System.out.println("==========================");
//        Khai báo + khởi tạo + gán giá trị cho mảng a
        int a[] = {22, 4, 5, 6};
//        a[4] = 100;

//        in mảng a ra màn hình
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + ", ");
        }

    }
}
