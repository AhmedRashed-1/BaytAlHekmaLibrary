public class DVD extends LibraryItem {
    private int durationMinutes;

    public DVD(int catalogueId, String title, int durationMinutes) {
        super(catalogueId, title);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String getTypeName() {
        return "DVD";
    }

    @Override
    public double getDailyLateFee() {
        return 1.00;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + durationMinutes + " minutes";
    }
}
