package Bai1_Array;

public class DemoArrayForEach {
    public static void main(String[] args) {
        int mang[] = {3, 4, 53, 56, 2, 78, 2};
        for (int item : mang) {
            System.out.print(item + " ");
        }

        System.out.println("==========================");
        for (int i = 4; i <= 6; i++) {
            System.out.print(mang[i] + " ");
        }
    }
}
