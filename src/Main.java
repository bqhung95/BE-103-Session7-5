import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book[] b = new Book[3];

        for(int i = 0; i < b.length; i++){
            b[i] = new Book();
            System.out.println("Nhập mã sách: ");
            b[i].bookId = sc.nextLine();

            System.out.println("Nhập tên sách: ");
            b[i].bookName = sc.nextLine();

            System.out.println("Nhập giá: ");
            b[i].price = Double.parseDouble(sc.nextLine());

        }
        System.out.println("-----------------------Thông tin sách-----------------------");
        System.out.printf("%-15s %-20s %-15s\n", "Mã sách", "Tên sách", "Giá");
        for(int i = 0; i < b.length; i++){
            b[i].displayInfo();
        }
        System.out.println("----------------------------------------------------");

        sc.close();
    }
}
