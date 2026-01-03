### BookDetailsController

- Location: `bd.edu.seu.library_management_system.user.controller.BookDetailsController`
- Purpose: Displays a specific book’s details page.
- Dependencies: `BookService`

Endpoints

- GET `/view/details/{id}` → view `user/html/bookDetails`
  - Loads book by `id` into model as `book`.
  - Also adds all books as `books` to show related content.
  - If not found, sets `errorMessage` and still returns the details view.

