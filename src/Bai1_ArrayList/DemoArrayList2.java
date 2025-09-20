package Bai1_ArrayList;

import java.util.ArrayList;

public class DemoArrayList2 {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Dashboard");
        arrayList.add("Customers");
        arrayList.add("Employees");
        arrayList.add("Tasks");
        arrayList.add("Sales");
        arrayList.add("Employees");

        arrayList.remove("Tasks");
        arrayList.add(3, "Projects");

        System.out.println("Check value: " + arrayList.contains("Contracts123"));

        System.out.println(arrayList.indexOf("Employees")); //Tìm vị trí xuất hiện đầu tiên của giá trị
        System.out.println(arrayList.lastIndexOf("Employees")); //Tìm vị trí xuất hiện cuối cùng của giá trị


        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }
        System.out.println("=============================");

        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.addAll(arrayList); //Thêm nguyên arrayList vào arrayList2

        arrayList2.add("Reports");

        arrayList2.removeAll(arrayList); //Xóa những bản ghi được chỉ định
        arrayList2.retainAll(arrayList); //Xóa những bản ghi không được chỉ định

        for (int i = 0; i < arrayList2.size(); i++) {
            System.out.println(arrayList2.get(i));
        }
        System.out.println("+++++++++++++++++++++++++++++++++");
//        chuyển List thành Mảng
//        Object[] mangMenu = arrayList.toArray(); //C1
        String[] mangMenu = arrayList.toArray(new String[arrayList.size()]); //C2
        for (Object item : mangMenu) {
            System.out.println(item);
        }
    }
}
