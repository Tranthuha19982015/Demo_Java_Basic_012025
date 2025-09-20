package Bai1_Static;

public class TestCases {
    public static void testLoginSuccess(){
        System.out.println("Open browser " + DataConstants.browser);
        System.out.println("Navigate to url " + DataConstants.url);
        System.out.println("Enter email and password...");
        System.out.println("Click Login button");
        System.out.println("Verify...");
    }

    public static void testAddNewCustomer(){
        testLoginSuccess();
        System.out.println("Click menu Customer");
        System.out.println("Click button Add New Customer");
        System.out.println("Input data on form and new customer");
        System.out.println("Click Save button");
        System.out.println("Verify...");
    }

    public static void testAddNewTask(){
        testLoginSuccess();
        DataConstants.clickElement("Menu Task");
        DataConstants.clickElement("Add New Task");
        System.out.println("Input data for task");
        DataConstants.clickElement("Button Save Task");
        System.out.println("Verify...");

    }

    public static void main(String[] args) {
        testLoginSuccess();
        System.out.println("===================================");
        testAddNewCustomer();

        System.out.println("===================================");
        testAddNewTask();


    }
}
