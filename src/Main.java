import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library();
        int choice;

        do {
            displayMenu();
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addItem(library);
                    break;
                case 2:
                    registerMember(library);
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    borrowItem(library);
                    break;
                case 6:
                    returnItem(library);
                    break;
                case 0:
                    System.out.println("Thank you for using Bayt Al Hekma Library System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid menu option. Please choose from 0 to 6.");
            }

            System.out.println();
        } while (choice != 0);

        input.close();
    }

    private static void displayMenu() {
        System.out.println("========== BAYT AL HEKMA LIBRARY ==========");
        System.out.println("1. Add Item");
        System.out.println("2. Register Member");
        System.out.println("3. Display Items");
        System.out.println("4. Display Members");
        System.out.println("5. Borrow Item");
        System.out.println("6. Return Item");
        System.out.println("0. Exit");
    }

    private static void addItem(Library library) {
        System.out.println("\nChoose item type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
        int type = readInt("Enter item type: ");

        if (type < 1 || type > 3) {
            System.out.println("Invalid item type.");
            return;
        }

        int id = readPositiveInt("Enter catalogue ID: ");
        if (library.findItem(id) != null) {
            System.out.println("An item with this catalogue ID already exists.");
            return;
        }

        String title = readNonBlank("Enter title: ");
        LibraryItem item;

        if (type == 1) {
            String author = readNonBlank("Enter author: ");
            item = new Book(id, title, author);
        } else if (type == 2) {
            int issue = readPositiveInt("Enter issue number: ");
            item = new Magazine(id, title, issue);
        } else {
            int duration = readPositiveInt("Enter duration in minutes: ");
            item = new DVD(id, title, duration);
        }

        if (library.addItem(item)) {
            System.out.println("Item added successfully: " + item.getSummary());
        }
    }

    private static void registerMember(Library library) {
        System.out.println("\nChoose member type:");
        System.out.println("1. Student");
        System.out.println("2. Teacher");
        int type = readInt("Enter member type: ");

        if (type != 1 && type != 2) {
            System.out.println("Invalid member type.");
            return;
        }

        int id = readPositiveInt("Enter membership ID: ");
        if (library.findMember(id) != null) {
            System.out.println("A member with this membership ID already exists.");
            return;
        }

        String name = readNonBlank("Enter member name: ");
        Member member;

        if (type == 1) {
            int grade;
            do {
                grade = readInt("Enter grade (1-12): ");
                if (grade < 1 || grade > 12) {
                    System.out.println("Grade must be from 1 to 12.");
                }
            } while (grade < 1 || grade > 12);
            member = new Student(id, name, grade);
        } else {
            String department = readNonBlank("Enter department: ");
            member = new Teacher(id, name, department);
        }

        if (library.registerMember(member)) {
            System.out.println("Member registered successfully: " + member.getSummary());
        }
    }

    private static void borrowItem(Library library) {
        int memberId = readPositiveInt("Enter member ID: ");
        int itemId = readPositiveInt("Enter item ID: ");

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item borrowed successfully.");
        }
    }

    private static void returnItem(Library library) {
        int memberId = readPositiveInt("Enter member ID: ");
        int itemId = readPositiveInt("Enter item ID: ");
        int daysLate = readNonNegativeInt("Enter number of late days: ");

        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.println("Item returned successfully. Late fee: EGP " + fee);
        }
    }

    private static int readInt(String message) {
        System.out.print(message);
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    private static int readPositiveInt(String message) {
        int value;
        do {
            value = readInt(message);
            if (value <= 0) {
                System.out.println("Value must be greater than 0.");
            }
        } while (value <= 0);
        return value;
    }

    private static int readNonNegativeInt(String message) {
        int value;
        do {
            value = readInt(message);
            if (value < 0) {
                System.out.println("Value cannot be negative.");
            }
        } while (value < 0);
        return value;
    }

    private static String readNonBlank(String message) {
        String value;
        do {
            System.out.print(message);
            value = input.nextLine();
            if (value.equals("")) {
                System.out.println("This field cannot be blank.");
            }
        } while (value.equals(""));
        return value;
    }
}
