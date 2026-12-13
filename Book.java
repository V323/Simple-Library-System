public class Book extends LibraryItem {

    private String Author;

    public String getAuthor() {
        return this.Author;
    }

    public void setAuthor(String Author) {
        this.Author = Author;
    }

    public Book() {

    }

    public Book(String id, String Author, String title) {
        super(id, title);
        setAuthor(Author);
        setBorrowed(false);
        setBorrowerName(null);
    }

    @Override
    public String getDetails() {
        String details = "ISBN : " + getId() + " Title : " + getTitle() + " Author : " + getAuthor();
        if (isBorrowed()) {
            details += " | Borrowed By : " + getBorrowerName();
        } else
            details += " | Available";
        return details;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate > 0) {
            double fee = daysLate * 12.5;
            return fee;
        } else
            return 0;
    }

}
