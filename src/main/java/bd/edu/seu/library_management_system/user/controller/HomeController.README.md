### HomeController

- Location: `bd.edu.seu.library_management_system.user.controller.HomeController`
- Purpose: Renders user home page with available books.
- Dependencies: `BookService`

Endpoints

- GET `/home` → view `user/html/homePage`
  - Model: `books` list from `BookService.getAllBooks()`.

- GET `/user/home` → same as `/home`.

