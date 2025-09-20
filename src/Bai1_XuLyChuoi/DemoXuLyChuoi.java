package Bai1_XuLyChuoi;

public class DemoXuLyChuoi {
    public static void main(String[] args) {
        String str1 = "Java For Tester";
        String str2 = "Selenium";
        String str3 = " TestNG  ";

        System.out.println("Cắt chuỗi: " + str1.substring(5));
        System.out.println("Cắt chuỗi: " + str1.substring(5, 8));

        System.out.println("Độ dài chuỗi: " + str1.length());

        System.out.println("Vị trí ký tự trong chuỗi: " + str1.indexOf("a"));
        System.out.println("Vị trí ký tự trong chuỗi: " + str1.indexOf("a", 2));

        System.out.println("======================================");
        String tachChuoi[] = str1.split(" ");
        for (String item : tachChuoi) {
            System.out.println(item);
        }

        System.out.println("Chữ in hoa: " + str2.toUpperCase());

        System.out.println("======================================");
        String temp = str1.replace(" ", "-");
        System.out.println("Thay thế: " + temp);

        System.out.println("Kiểm tra rỗng: " + str2.isEmpty());

        System.out.println("======================================");
        char mangChar[] = str2.toCharArray();
        for (char item : mangChar) {
            System.out.println(item);
        }
        System.out.println("======================================");
        System.out.println("Không bỏ khoảng trắng: " + str3);
        System.out.println("Bỏ khoảng trắng: " + str3.trim());

        System.out.println("======================================");
//        Chuyển kiểu dữ liệu khác sang dạng chuỗi
        System.out.println(String.valueOf(12345) + 5);

//        Chuyển kiểu dữ liệu chuỗi về dạng số
        System.out.println(Integer.parseInt("12345") + 5);

        System.out.println("======================================");
//        Tách số từ trong chuỗi
        String strTasks = "Tasks assigned to me: 78";
        System.out.println(strTasks.substring(strTasks.length() - 2));

        System.out.println("======================================");
        int itemTotal = strTasks.split(" ").length;

        System.out.println(itemTotal);

        String listItem[] = strTasks.split(" ");

        System.out.println(listItem[4]);

    }
}
