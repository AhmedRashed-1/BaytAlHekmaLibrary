public class Library {
    private LibraryItem[] items;
    private Member[] members;
    private int itemCount;
    private int memberCount;

    public Library() {
        items = new LibraryItem[10];
        members = new Member[10];
        itemCount = 0;
        memberCount = 0;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Cannot add an empty item.");
            return false;
        }
        if (itemCount == items.length) {
            System.out.println("The item catalogue is full.");
            return false;
        }
        if (findItem(item.getCatalogueId()) != null) {
            System.out.println("An item with this catalogue ID already exists.");
            return false;
        }

        items[itemCount] = item;
        itemCount++;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Cannot register an empty member.");
            return false;
        }
        if (memberCount == members.length) {
            System.out.println("The member register is full.");
            return false;
        }
        if (findMember(member.getMembershipId()) != null) {
            System.out.println("A member with this membership ID already exists.");
            return false;
        }

        members[memberCount] = member;
        memberCount++;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueId() == id) {
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Member ID was not found.");
            return false;
        }
        if (item == null) {
            System.out.println("Item ID was not found.");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("This item is already borrowed.");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("This member has reached the borrowing limit.");
            return false;
        }

        if (item.borrowBy(memberId)) {
            member.addBorrowed();
            return true;
        }

        System.out.println("The borrowing operation could not be completed.");
        return false;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Member ID was not found.");
            return -1;
        }
        if (item == null) {
            System.out.println("Item ID was not found.");
            return -1;
        }
        if (daysLate < 0) {
            System.out.println("Late days cannot be negative.");
            return -1;
        }
        if (item.getBorrowerId() != memberId) {
            System.out.println("This member does not currently hold this item.");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);
        if (item.returnBy(memberId)) {
            member.removeBorrowed();
            return fee;
        }

        System.out.println("The return operation could not be completed.");
        return -1;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items have been added yet.");
            return;
        }

        System.out.println("\n========== LIBRARY ITEMS ==========");
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members have been registered yet.");
            return;
        }

        System.out.println("\n========== LIBRARY MEMBERS ==========");
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}
