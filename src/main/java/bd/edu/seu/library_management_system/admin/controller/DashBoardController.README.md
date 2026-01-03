### DashBoardController

- Location: `bd.edu.seu.library_management_system.admin.controller.DashBoardController`
- Purpose: Admin dashboard and book maintenance (edit/update/delete/search).
- Dependencies: `BookService`, `BorrowedService`, `MemberService`

Endpoints

- GET `/` → view `admin/dashboard`
  - Model: `books`, `totalBooks`, `availableBooks`, `totalMember`, `borrowedBooks`, `overdueBooks`.

- GET `/admin/dashboard` → same as `/`.

- GET `/books/edit/{id}` → view `admin/edit-book`
  - Loads `Book` by `id` into model as `book`.

- POST `/books/update` → redirect `/:`
  - Updates `Book` data and optionally image via `BookService.saveBook`.

- GET `/books/delete/{id}` → redirect `/:`
  - Deletes a book by `id` using `BookService.delete`.

- GET `/books` → redirect `/:`
  - Optional query `searchTerm`. If provided, attaches `books` results and `searchTerm` to model before redirect.

Notes

- Views are Thymeleaf templates under `src/main/resources/templates/admin/`.

