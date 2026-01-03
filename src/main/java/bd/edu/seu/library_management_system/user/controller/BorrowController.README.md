### BorrowController

- Location: `bd.edu.seu.library_management_system.user.controller.BorrowController`
- Purpose: Create borrow records.
- Dependencies: `BookService`, `MemberService`, `BorrowedService`

Endpoints

- GET `/borrow/add` → view `user/html/borrows`
  - Model: `borrow` (new `BorrowedBook`), `books`, `members`, `title`.

- POST `/borrow/add` → redirect `/borrows/list` on success
  - Request params: `bookId`, `memberId`.
  - Errors redirect to `/borrows/new?error=...` with message.

