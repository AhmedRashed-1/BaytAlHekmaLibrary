public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String getTypeName() {
        return "Magazine";
    }

    @Override
    public double getDailyLateFee() {
        return 0.25;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}
