package Bai1_ArrayList;

import java.util.ArrayList;

public class DemoArrayList {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Dashboard");
        arrayList.add("Customers");
        arrayList.add("Employees");
        arrayList.add("Tasks");
        arrayList.add("Sales");

        arrayList.remove("Tasks");
        arrayList.add(3, "Projects");

        System.out.println("Check value: " + arrayList.contains("Contracts123"));

        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }

//        Mở rộng ArrayList với Object
//        ArrayList<Object> arrayList = new ArrayList<>();
//        arrayList.add(5);
//        arrayList.add("Hà");
//        for (Object o : arrayList) {
//            System.out.println(o);
//        }
    }
}
