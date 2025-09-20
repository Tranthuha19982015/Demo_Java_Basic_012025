package Bai1_Collection;

import java.util.ArrayList;
import java.util.List;

public class DemoCollectionList {
    public static void main(String[] args) {
        List<String> listMenu = new ArrayList<>();

        listMenu.add("Dashboard");
        listMenu.add(null);
        listMenu.add("Customers");
        listMenu.add(null);

//        listMenu.remove(1);

        System.out.println(listMenu.size());

        for (int i = 0; i < listMenu.size(); i++) {
            System.out.println(listMenu.get(i));
        }
    }
}
