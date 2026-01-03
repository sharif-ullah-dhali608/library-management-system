### ReturnBookController

- Location: `bd.edu.seu.library_management_system.user.controller.ReturnBookController`
- Purpose: Confirm and process returning a borrowed book; delete borrow.
- Dependencies: `BookService`, `BorrowedService`, `MemberService`

Endpoints

- GET `/return/{id}` → view `/user/html/returnBook` (or redirect on missing)
  - Loads `BorrowedBook` by id as `borrowedBooks` in model.

- POST `/return/book` → redirect `/borrows/list` or error
  - Request param: `borrowedBookId`
  - Calls `returnBook(id)` then deletes the borrow.

- GET `/delete/{id}` → redirect `/borrows`
  - Deletes a borrow by id.

