### AddBooksController

- Location: `bd.edu.seu.library_management_system.admin.controller.AddBooksController`
- Purpose: Admin flow to add new books with optional cover image upload.
- Dependencies: `BookService`

Endpoints

- Method: GET
  - Path: `/books/add`
  - View: `admin/addBooks`
  - Description: Show the add book form; model contains a fresh `Book`.

- Method: POST
  - Path: `/add-book`
  - Form fields: standard `Book` properties, file field `imageFile`
  - Behavior: Validates binding errors; if an image is provided it stores the filename in the entity, saves using `BookService.saveBook(book, imageFile)` and writes the file to `book-photos/{bookId}/{fileName}`. Adds flash message `Customer saved successfully`.
  - Redirect: `redirect:/`

Notes

- Uploaded image path root: `book-photos/` per saved book id.
- Uses `StringUtils.cleanPath` to sanitize filename.

