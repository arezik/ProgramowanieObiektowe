package zad20;

public class Magazine extends LibraryItem {
    private static final int LOAN_DAYS = 7;
    private int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public int getLoanDays() {
        return LOAN_DAYS;
    }
}
