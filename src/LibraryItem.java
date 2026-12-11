public abstract class LibraryItem {
    private int catalogueId;
    private String title;
    private int borrowerId;

    public LibraryItem(int catalogueId, String title) {
        this.catalogueId = catalogueId;
        this.title = title;
        this.borrowerId = 0;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public boolean isAvailable() {
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable()) {
            return false;
        }

        borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (memberId <= 0 || borrowerId != memberId) {
            return false;
        }

        borrowerId = 0;
        return true;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate < 0) {
            return -1;
        }
        return getDailyLateFee() * daysLate;
    }

    public String getSummary() {
        String availability;
        if (isAvailable()) {
            availability = "Available";
        } else {
            availability = "Borrowed by Member ID: " + borrowerId;
        }

        return getTypeName() + " | ID: " + catalogueId + " | Title: " + title
                + " | " + getExtraDetail() + " | " + availability;
    }

    public abstract String getTypeName();

    public abstract double getDailyLateFee();

    public abstract String getExtraDetail();
}
