public class Book {

    String bookId;
    String bookName;
    double price;


    public void displayInfo(){
        System.out.printf("%-15s %-20s %-15f\n",bookId,bookName,price);
    }
}
