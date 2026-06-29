
import java.util.Scanner;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Book Name:");
        String book=sc.nextLine();
        System.out.println("Enter Author name:");
        String author=sc.nextLine();
        System.out.println("\nBook Details");
        System.out.println("Book :"+book);
        System.out.println("Author :"+ author);
        sc.close();
    }
}
