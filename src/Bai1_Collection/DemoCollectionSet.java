package Bai1_Collection;

import java.util.Set;
import java.util.HashSet;

public class DemoCollectionSet {
    public static void main(String[] args) {
        Set<String> listSession = new HashSet<>();

        listSession.add("42424242");
        listSession.add("353565646");
        listSession.add("ssfdsfsd");

        listSession.remove("353565646");

        System.out.println(listSession.contains("354353463"));

        for(String session:listSession){
            System.out.println(session);
        }
    }
}
