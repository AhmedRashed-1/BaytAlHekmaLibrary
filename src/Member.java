public abstract class Member {
    private int membershipId;
    private String name;
    private int borrowedCount;

    public Member(int membershipId, String name) {
        this.membershipId = membershipId;
        this.name = name;
        this.borrowedCount = 0;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getName() {
        return name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public boolean canBorrow() {
        return borrowedCount < getBorrowingLimit();
    }

    public void addBorrowed() {
        if (canBorrow()) {
            borrowedCount++;
        }
    }

    public void removeBorrowed() {
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }

    public String getSummary() {
        return getTypeName() + " | ID: " + membershipId + " | Name: " + name
                + " | " + getExtraDetail() + " | Borrowed: "
                + borrowedCount + "/" + getBorrowingLimit();
    }

    public abstract String getTypeName();

    public abstract int getBorrowingLimit();

    public abstract String getExtraDetail();
}
