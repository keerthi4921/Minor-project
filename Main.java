import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Library library = new Library();

    static String input(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    static int number(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(input(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Register Faculty");
            System.out.println("6. Display All Members");
            System.out.println("7. Search Member");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Issued Books");
            System.out.println("11. Generate Library Report");
            System.out.println("12. Exit");

            int choice = number("Enter Your Choice: ");

            switch (choice) {
                case 1: {
                    int id = number("Book ID: ");
                    String name = input("Book Name: ");
                    String author = input("Author: ");
                    String category = input("Category: ");
                    int copies = number("Available Copies: ");

                    if (copies < 0) {
                        System.out.println("Copies cannot be negative!");
                        break;
                    }
                    library.addBook(new Book(id, name, author,
                            category, copies));
                    break;
                }
                case 2:
                    library.displayBooks();
                    break;
                case 3:
                    library.searchBook(number("Book ID: "));
                    break;
                case 4: {
                    int id = library.generateMemberId();
                    String name = input("Name: ");
                    String contact = input("Contact: ");
                    String dept = input("Department: ");
                    int year = number("Year: ");

                    library.registerMember(
                            new Student(id, name, contact, dept, year));
                    break;
                }
                case 5: {
                    int id = library.generateMemberId();
                    String name = input("Name: ");
                    String contact = input("Contact: ");
                    String dept = input("Department: ");
                    String designation = input("Designation: ");

                    library.registerMember(
                            new Faculty(id, name, contact, dept, designation));
                    break;
                }
                case 6:
                    library.displayMembers();
                    break;
                case 7:
                    library.searchMember(number("Member ID: "));
                    break;
                case 8: {
                    int memberId = number("Member ID: ");
                    int bookId = number("Book ID: ");
                    library.issueBook(bookId, memberId);
                    break;
                }
                case 9: {
                    int memberId = number("Member ID: ");
                    int bookId = number("Book ID: ");
                    library.returnBook(bookId, memberId);
                    break;
                }
                case 10: {
                    int mode = number("1. All Records  2. Active Records: ");
                    if (mode == 1 || mode == 2)
                        library.displayIssuedBooks(mode == 2);
                    else
                        System.out.println("Invalid choice!");
                    break;
                }
                case 11:
                    library.report();
                    break;
                case 12:
                    System.out.println("Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}