public class Teacher extends Member {
    private String department;

    public Teacher(int membershipId, String name, String department) {
        super(membershipId, name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getTypeName() {
        return "Teacher";
    }

    @Override
    public int getBorrowingLimit() {
        return 5;
    }

    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }
}
