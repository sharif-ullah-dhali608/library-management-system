### RegistrationController

- Location: `bd.edu.seu.library_management_system.authentication.controller.RegistrationController`
- Purpose: Handles user/admin registration form and submission.
- Dependencies: `UserService`

Endpoints

- GET `/registration` → view `authentication/registration`
  - Model attribute: `user` of type `RegistrationForm`.

- POST `/register` → redirect `/login?register`
  - Validates password confirmation.
  - Determines role from `userType` ("admin" → ADMIN, else USER).
  - Calls `userService.registerUser(username, email, password, role)`.
  - On validation errors, re-renders `authentication/registration`.

