import java.util.Scanner;
public class LibraryManagementSystem {
    static String[] bookNames = new String[100];//it means it can store upto 100 books
    static String[] authorNames = new String[100];//it means it can store upto 100 author names
    static boolean[] issued = new boolean[100];//it means it can store upto 100 boolean status(issued/available).
    static int count = 0;
    //Add Book
    public static void addBook(String book, String author){
        bookNames[count] = book;//bookNames-the array that stores all book names.count-tells us which index to store the book.book-the name entered by user.
        authorNames[count] = author;
        issued[count] = false;  // false-book is Available.true-Book is Issued
        count++;
        System.out.println("Book Added Successfully!");
    }
    //View Book
    public static void viewBook(){
        if(count == 0){
            System.out.println("No Books Available.");
            return;
        }
        System.out.println("\n========Library Books========");
        for (int i=0;i < count; i++){
            System.out.println("\nBook ID : "+(i+1));// here if we print i the output will be started from 0 which we usually dont mark as bbok id we start from 1 tahts why here w euse i+1
            System.out.println("Book Name :"+ bookNames[i]);//as we know the array index start with 0 .so i is used by the program to access the correct array element
            System.out.println("Author : "+ authorNames[i]);//here also the same reason 
            if(issued[i]){  //this line simply means is this book issued?we can also use here if(issued[i]==true)
                System.out.println("Status : Issued");
            }else{
                System.out.println("Status : Available");
            }
        }
    }
    //Search Book
    public static void searchBook(String book){
        boolean found = false;
        for(int i = 0;i < count; i++){
            if(bookNames[i].equalsIgnoreCase(book)){  //equalsignorecase is a string method in java that compares two strings without considering uppercase or lowercase
                System.out.println("\nBook Found");
                System.out.println("Book Name : "+ bookNames[i]);
                System.out.println("Author : "+ authorNames[i]);
                if(issued[i]){
                    System.out.println("Status : Issued");
                }else{
                    System.out.println("Status : Available");
                }
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("No Such Book Found.");
        }
    }
    //Issue Book
    public static void issueBook(String book){
        boolean found = false;
        for(int i =0;i<count;i++){
            if(bookNames[i].equalsIgnoreCase(book)){
                found = true;
                if(issued[i]){
                    System.out.println("Book is already iddued.");
                }else{
                    issued[i] = true;
                    System.out.println("Book Issued Successfully!");
                }
                break;
            }
        }
        if(!found){
            System.out.println("No Such Book Found.");
        }
    }
    public static void returnBook(String book){
        boolean found = false;
        for(int i = 0; i < count; i++){
            if(bookNames[i].equalsIgnoreCase(book)){
                found = true;
                if(!issued[i]){
                    System.out.println("Book is already Available.");
                }else{
                    issued[i] = false;
                    System.out.println("Book Returned Successfully!");
                }
                break;
            }
        }
        if(!found){
            System.out.println("No Such Book Found.");
        }
    }
    //Delete Book
    public static void deleteBook(String book){
        boolean found= false;
        for(int i = 0;i<count;i++){
            if(bookNames[i].equalsIgnoreCase(book)){
                found = true;
                for (int j = i;j<count;j++){
                    bookNames[j]=bookNames[j+1];
                    authorNames[j]=authorNames[j+1];
                    issued[j]=issued[j+1];
                }
                count--;
                System.out.println("Book Deleted Successfully!");
                break;
            }
        }
        if(!found){
            System.out.println("No Such Book Found.");
        }

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int choice;
        do { 
            System.out.println("\n========LIBRARY MANAGEMENT SYSTEM========");
            System.out.println("1.Add Book.");
            System.out.println("2.View Book");
            System.out.println("3.Search Book");
            System.out.println("4.Issue Book");
            System.out.println("5.Return Book");
            System.out.println("6.Delete Book");
            System.out.println("7.Exit");
            System.out.println("Enter Your Choice : ");
            choice =sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    System.out.print("Enter Book Name:");
                    String book=sc.nextLine();
                    System.out.print("Enter Author Name : ");
                    String author = sc.nextLine();
                    addBook(book,author);
                    break;
                    case 2:
                        System.out.println("Enter Book Name to View:");
                        book=sc.nextLine();
                        viewBook();
                    case 3:
                        System.out.print("Enter Book Name to Search : ");
                        book = sc.nextLine();
                        searchBook(book);
                        break;
                        case 4:
                        System.out.print("Enter Book Name to Issue : ");
                        book = sc.nextLine();
                        issueBook(book);
                        break;
                        case 5:
                                System.out.print("Enter Book Name to Return : ");
                                book = sc.nextLine();
                                returnBook(book);
                                break;
                                case 6:
                                    System.out.print("Enter Book Name to Delete : ");
                                    book=sc.nextLine();
                                    deleteBook(book);
                                case 7:
                                    System.out.print("Thank You!");
                                    break;
                                    default:
                                        System.out.println("Invalid Choice!");
            }
        } while (choice != 7);
        sc.close();
    }
}
