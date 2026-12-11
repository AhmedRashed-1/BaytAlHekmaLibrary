# Bayt Al Hekma Library Management System

A Java console application for managing a small community library. The system supports books, magazines, and DVDs, as well as student and teacher members. It allows library staff to add items, register members, display records, borrow items, and return borrowed items while calculating late fees.

## Features

- Add books, magazines, and DVDs to the library catalogue.
- Register students and teachers as library members.
- Display all registered items and members.
- Borrow available items while checking each member's borrowing limit.
- Return items only when they are held by the specified member.
- Calculate late fees automatically based on the item type and number of late days.
- Validate positive IDs, required text, grade range, duplicate records, and array capacity.
- Keep item availability and member borrowing counts synchronized after successful operations.

## OOP Concepts Used

- **Encapsulation:** Class fields are private and accessed through methods.
- **Inheritance:** `Book`, `Magazine`, and `DVD` extend `LibraryItem`; `Student` and `Teacher` extend `Member`.
- **Abstraction:** `LibraryItem` and `Member` are abstract parent classes.
- **Polymorphism:** The library stores different item types in a `LibraryItem` array and different member types in a `Member` array. Overridden methods provide each type's details and rules.
- **Method Overriding:** Child classes implement their own type name, extra details, late fee, or borrowing limit.

## Project Structure

```text
BaytAlHekmaLibrary/
├── src/
│   ├── Main.java
│   ├── Library.java
│   ├── LibraryItem.java
│   ├── Book.java
│   ├── Magazine.java
│   ├── DVD.java
│   ├── Member.java
│   ├── Student.java
│   └── Teacher.java
├── README.md
└── TESTS.md
```

## Requirements

- Java 17 or later.
- Any Java IDE, such as IntelliJ IDEA, or a Java compiler.
- No external libraries or database are required.

## Input Note

The program expects numeric values to be entered in numeric fields (IDs, grades, issue numbers, duration, and late days). It uses basic Scanner methods: `nextInt()` and `nextLine()`.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open `src/Main.java`.
3. Run the `main` method.

Alternatively, compile and run from the project directory:

```bash
javac -d out src/*.java
java -cp out Main
```

## Main Menu

| Option | Operation |
|---|---|
| 1 | Add item |
| 2 | Register member |
| 3 | Display items |
| 4 | Display members |
| 5 | Borrow item |
| 6 | Return item |
| 0 | Exit |

## Library Rules

- The library can store up to 10 items and 10 members.
- Catalogue IDs and membership IDs must be positive and unique within their own records.
- A student may borrow up to 3 items.
- A teacher may borrow up to 5 items.
- An item can be borrowed by only one member at a time.
- A member can return only an item currently registered under their membership ID.
- Failed borrow and return operations do not update the stored records.

## Late Fees

| Item Type | Late Fee Per Day |
|---|---:|
| Book | EGP 0.50 |
| Magazine | EGP 0.25 |
| DVD | EGP 1.00 |

The late fee is calculated by multiplying the item's daily fee by the number of late days. The program displays the amount in EGP with two decimal places.

## Storage

The application uses fixed-size arrays for storing items and members. All information is kept in memory while the program is running; it is not saved after the application closes.