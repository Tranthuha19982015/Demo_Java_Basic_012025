package Bai1_FOR;

public class DemoForCaiTien {
    public static void main(String[] args) {
//        Khai báo mảng số nguyên
//        int arr[] = {12, 23, 44, 56, 78};
////        Duyệt giá trị trong mảng
//        for (int i : arr) {
//            System.out.println(i);
//        }

        for (int i = 1; i <= 10; i += 2) {
            if (i % 2 == 1) {
                System.out.println(i + " là số lẻ");
//                break;
            }
            System.out.println("test break");
            break;
        }
    }
}
