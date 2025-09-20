package Bai1_Array;

public class DemoArray2 {
    static void min(int arr[]) {
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        System.out.println(min);
    }

    public static void main(String[] args) {
        int b[] = {33, 6, 2, 8};
        min(b); //truyền mảng tới phương thức
    }
}
