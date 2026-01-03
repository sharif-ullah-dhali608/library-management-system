### MemberController

- Location: `bd.edu.seu.library_management_system.admin.controller.MemberController`
- Base path: `/members`
- Purpose: Manage library members (add/edit/list/delete).
- Dependencies: `MemberService`

Endpoints

- GET `/members/add` → view `admin/addMember`
  - Model: empty `Member`, `title` = "Add New Member".

- GET `/members/edit/{id}` → view `admin/addMember` or redirect
  - Loads member by `id`. If absent, redirects to `/members/add` with error.

- POST `/members/add` → redirect `/members/list`
  - Creates a member. Adds flash `successMessage`.

- POST `/members/edit/{id}` → redirect `/members/list` or `/members/add`
  - Updates an existing member. Sets flash success or error accordingly.

- GET `/members/list` → view `admin/memberList`
  - Model: `members` list and `title`.

- GET `/members/delete/{id}` → redirect `/members/list`
  - Deletes a member if exists, flashes success or error.

