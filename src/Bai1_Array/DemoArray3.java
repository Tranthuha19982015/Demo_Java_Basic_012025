package Bai1_Array;

public class DemoArray3 {
    public static void main(String[] args) {
        String listMenu[] = {"Dashboard", "Customers", "Projects", "Tasks"};

        for(String item:listMenu){
            if(item.equals("Tasks")){
                System.out.println("TCs Pass");
            }
        }
    }
}
