import java.util.*;

public class Library extends LibraryOperations {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryMember> members = new ArrayList<>();
    private HashMap<Integer, Book> bookMap = new HashMap<>();
    private LinkedHashMap<Integer, IssueRecord> records =
            new LinkedHashMap<>();
    private HashSet<Integer> issuedBookIds = new HashSet<>();

    private int nextMemberId = 1001;
    private int nextRecordId = 1;

    public int generateMemberId() {
        return nextMemberId++;
    }

    public void addBook(Book book) {
        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Duplicate Book ID!");
            return;
        }
        books.add(book);
        bookMap.put(book.getBookId(), book);
        System.out.println("Book Added Successfully!");
    }

    public void displayBooks() {
        if (books.isEmpty())
            System.out.println("No books registered.");

        for (Book book : books) {
            book.displayBook();
            if (book.getAvailableCopies() == 0)
                System.out.println("Status: Unavailable");
            System.out.println("----------------");
        }
        System.out.println("Total Books: " + books.size());
    }

    public void searchBook(int id) {
        Book book = bookMap.get(id);
        if (book == null)
            System.out.println("Book not found!");
        else
            book.displayBook();
    }

    public void registerMember(LibraryMember member) {
        if (findMember(member.getMemberId()) != null) {
            System.out.println("Duplicate Member ID!");
            return;
        }
        members.add(member);
        System.out.println("Member registered! ID: "
                + member.getMemberId());
    }

    private LibraryMember findMember(int id) {
        for (LibraryMember member : members) {
            if (member.getMemberId() == id)
                return member;
        }
        return null;
    }

    public void displayMembers() {
        for (LibraryMember member : members) {
            member.displayMemberDetails();
            System.out.println("----------------");
        }
        System.out.println("Total Members: " + members.size());
    }

    public void searchMember(int id) {
        LibraryMember member = findMember(id);
        if (member == null)
            System.out.println("Member not found!");
        else
            member.displayMemberDetails();
    }

    public void issueBook(int bookId, int memberId) {
        Book book = bookMap.get(bookId);
        LibraryMember member = findMember(memberId);

        if (book == null || member == null) {
            System.out.println("Book or member not found!");
            return;
        }

        if (book.getAvailableCopies() == 0) {
            System.out.println("Book unavailable!");
            return;
        }

        for (IssueRecord r : records.values()) {
            if (r.isActive() && r.getBookId() == bookId
                    && r.getMemberId() == memberId) {
                System.out.println("Book already issued to member!");
                return;
            }
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(
                nextRecordId, bookId, memberId, book.getBookName());

        records.put(nextRecordId++, record);
        issuedBookIds.add(bookId);

        System.out.println("Book Issued Successfully!");
        System.out.println("Member: " + member.getMemberName());
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: "
                + book.getAvailableCopies());
    }

    public void returnBook(int bookId, int memberId) {
        for (IssueRecord r : records.values()) {
            if (r.isActive() && r.getBookId() == bookId
                    && r.getMemberId() == memberId) {

                Book book = bookMap.get(bookId);
                book.setAvailableCopies(book.getAvailableCopies() + 1);
                r.markReturned();

                boolean stillIssued = false;
                for (IssueRecord other : records.values()) {
                    if (other.isActive() && other.getBookId() == bookId)
                        stillIssued = true;
                }

                if (!stillIssued)
                    issuedBookIds.remove(bookId);

                System.out.println("Book Returned Successfully!");
                System.out.println("Available Copies: "
                        + book.getAvailableCopies());
                return;
            }
        }
        System.out.println("No active issue record found!");
    }

    public void displayIssuedBooks(boolean activeOnly) {
        boolean found = false;
        for (IssueRecord r : records.values()) {
            if (!activeOnly || r.isActive()) {
                r.displayRecord();
                System.out.println("----------------");
                found = true;
            }
        }
        if (!found)
            System.out.println("No matching issue records.");
    }

    public void report() {
        int active = 0;
        long copies = 0;

        for (IssueRecord r : records.values())
            if (r.isActive()) active++;

        for (Book b : books) {
            copies += b.getAvailableCopies();
            if (b.getAvailableCopies() == 0)
                System.out.println("Unavailable: " + b.getBookName());
        }

        System.out.println("Total Books: " + books.size());
        System.out.println("Total Members: " + members.size());
        System.out.println("Active Issues: " + active);
        System.out.println("Available Copies: " + copies);
        System.out.println("Issued Book IDs: " + issuedBookIds);
    }
}