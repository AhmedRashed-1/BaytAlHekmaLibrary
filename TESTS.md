# Test Cases

The following test cases are based on the assignment requirements. The core library rules were checked with a temporary local test harness (40 assertions passed). The temporary test harness is not part of the submitted project. Numeric fields are tested with valid numeric input; the program assumes the user enters numbers in numeric fields.

| # | Test Case | Expected Result | Actual Result |
|---|---|---|---|
| 1 | Register a member, add a book, borrow it, then return it 6 days late. | Borrow and return succeed. The book becomes available, the member's count decreases, and the fee is EGP 3.00. | Passed in local verification |
| 2 | Return a borrowed book with 0 late days. | Return succeeds, both records update, and the fee is EGP 0.00. | Passed in local verification |
| 3 | Try to borrow an item that is already borrowed. | The operation is rejected and neither record changes. | Passed in local verification |
| 4 | Try to return an item using a different member ID. | The operation is rejected and neither record changes. | Passed in local verification |
| 5 | Let a student borrow 3 items, then try to borrow a fourth. | The fourth borrowing attempt is rejected. | Passed in local verification |
| 6 | Let a teacher borrow 5 items, then try to borrow a sixth. | The sixth borrowing attempt is rejected. | Passed in local verification |
| 7 | Return a magazine 4 days late. | Return succeeds and the fee is EGP 1.00. | Passed in local verification |
| 8 | Return a DVD 10 days late. | Return succeeds and the fee is EGP 10.00. | Passed in local verification |
| 9 | Enter a valid number in each numeric field. | The program reads the number and continues normally. | Not applicable: this version assumes valid numeric input, as agreed for this project. |
| 10 | Try to add a duplicate ID or add a record when the related array is full. | The new record is rejected and existing records remain unchanged. | Passed in local verification |
