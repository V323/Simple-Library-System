public class Magazine extends LibraryItem {

    private int issueNumber;

    public Magazine() {

    }

    public Magazine(String id, String Title, int issueNumber) {
        super(id, Title);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return this.issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public String getDetails() {
        String details = "ID : " + getId() + " Title : " + getTitle() + " Issue Number : " + getIssueNumber();
        if (isBorrowed()) {
            details += " | Borrowed By : " + getBorrowerName();
        } else
            details += " | Available";
        return details;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate > 0) {
            double fee = daysLate * 7.5;
            return fee;
        } else
            return 0;
    }

}
