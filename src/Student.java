public class Student extends Member {
    private int grade;

    public Student(int membershipId, String name, int grade) {
        super(membershipId, name);
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String getTypeName() {
        return "Student";
    }

    @Override
    public int getBorrowingLimit() {
        return 3;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
