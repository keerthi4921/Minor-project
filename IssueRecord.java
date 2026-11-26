public class IssueRecord {
    private int recordId;
    private int bookId;
    private int memberId;
    private String bookName;
    private boolean active;

    public IssueRecord(int recordId, int bookId,
                       int memberId, String bookName) {
        this.recordId = recordId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.bookName = bookName;
        this.active = true;
    }

    public int getBookId() { return bookId; }
    public int getMemberId() { return memberId; }
    public boolean isActive() { return active; }

    public void markReturned() {
        active = false;
    }

    public void displayRecord() {
        System.out.println("Record ID: " + recordId);
        System.out.println("Member ID: " + memberId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Status: " +
                (active ? "Issued" : "Returned"));
    }
}