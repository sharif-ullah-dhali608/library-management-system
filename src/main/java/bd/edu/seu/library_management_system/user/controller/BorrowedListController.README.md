### BorrowedListController

- Location: `bd.edu.seu.library_management_system.user.controller.BorrowedListController`
- Purpose: List borrow records and fetch a single borrow as JSON.
- Dependencies: `BorrowedService`, `BookService`, `MemberService`

Endpoints

- GET `borrows/list` → view `user/html/borrowsList`
  - Model: `borrows`, `book`, `member`.

- GET `borrows/list/{id}` → JSON 200 or 404
  - Returns a single `BorrowedBook` by id as JSON.

