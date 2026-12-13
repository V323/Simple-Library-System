public abstract class LibraryItem {
    private String id;
    private String title;
    private boolean borrowed;
    private String borrowerName;

    public LibraryItem() {

    }

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isBorrowed() {
        return this.borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public String getBorrowerName() {
        return this.borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public abstract String getDetails();

    public abstract double calculateLateFee(int daysLate);

    public boolean borrow(String name) {
        if (!isBorrowed() && name != null && !(name.trim()).isEmpty()) {
            this.borrowed = true;
            this.borrowerName = name;
            return true;
        } else {
            System.out.println("This Book Is Already Borrowed");
            return false;
        }
    }

    public double giveBack(int daysLate) {

        if (isBorrowed()) {
            this.borrowed = false;
            this.borrowerName = null;
            if (daysLate > 0)
                return calculateLateFee(daysLate);
            else
                return 0;
        } else
            return 0;

    }

    @Override
    public String toString() {
        return getDetails();
    }

}
