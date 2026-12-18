# Day 27: School Library REST API Design Review & Spring Boot Implementation

This archive contains:
1. **Paper Design**: Complete REST API design for a **School Library** (resources, URLs, HTTP methods, and status codes).
2. **Endpoint Critique & Fixes**: Review of 10 badly designed endpoints and their RESTful replacements.
3. **Spring Boot Implementation** (`school-library-api/`): A working Spring Boot REST API using in-memory storage (**no database connection**).

---

## Part 1: School Library REST API Design (On Paper)

### Core Resources
- **Books** (`/api/v1/books`) — Catalog of books in the library.
- **Members** (`/api/v1/members`) — Students and teachers registered with the library.
- **Loans / Borrow Records** (`/api/v1/loans`) — Records of books borrowed and returned by members.

### Endpoints, Methods & Status Codes

#### 1. Books (`/api/v1/books`)
| Action | Method | URL | Request Body | Success Status | Error Statuses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| List all books (with optional `?author=`, `?available=true`) | `GET` | `/api/v1/books` | — | `200 OK` | `400 Bad Request` |
| Get a specific book | `GET` | `/api/v1/books/{bookId}` | — | `200 OK` | `404 Not Found` |
| Add a new book | `POST` | `/api/v1/books` | `{ title, author, isbn, totalCopies }` | `201 Created` | `400 Bad Request`, `409 Conflict` (duplicate ISBN) |
| Update a book (full) | `PUT` | `/api/v1/books/{bookId}` | `{ title, author, isbn, totalCopies }` | `200 OK` | `400 Bad Request`, `404 Not Found` |
| Delete a book | `DELETE` | `/api/v1/books/{bookId}` | — | `204 No Content` | `404 Not Found`, `409 Conflict` (currently borrowed) |

#### 2. Members (`/api/v1/members`)
| Action | Method | URL | Request Body | Success Status | Error Statuses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| List all members | `GET` | `/api/v1/members` | — | `200 OK` | — |
| Get a specific member | `GET` | `/api/v1/members/{memberId}` | — | `200 OK` | `404 Not Found` |
| Register a new member | `POST` | `/api/v1/members` | `{ name, email, role }` | `201 Created` | `400 Bad Request`, `409 Conflict` (duplicate email) |
| Delete a member | `DELETE` | `/api/v1/members/{memberId}` | — | `204 No Content` | `404 Not Found` |

#### 3. Loans / Borrowing (`/api/v1/loans`)
| Action | Method | URL | Request Body | Success Status | Error Statuses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| List all loans (optional `?memberId=`, `?status=BORROWED`) | `GET` | `/api/v1/loans` | — | `200 OK` | — |
| Get a specific loan | `GET` | `/api/v1/loans/{loanId}` | — | `200 OK` | `404 Not Found` |
| Borrow a book | `POST` | `/api/v1/loans` | `{ bookId, memberId }` | `201 Created` | `400 Bad Request`, `404 Not Found`, `409 Conflict` (no copies left) |
| Return a borrowed book | `PATCH` | `/api/v1/loans/{loanId}/return` | — | `200 OK` | `404 Not Found`, `409 Conflict` (already returned) |

---

## Part 2: Critique of 10 Badly Designed Endpoints & Fixes

| # | Bad Endpoint | What's Wrong | Fixed RESTful Endpoint |
| :--- | :--- | :--- | :--- |
| 1 | `GET /deleteBook?id=5` | Uses `GET` (a safe, idempotent read method) for a destructive action; uses verb `deleteBook` in URL; uses query param instead of path param for resource ID. | `DELETE /api/v1/books/5` (`204 No Content`) |
| 2 | `POST /getAllBooks` | Uses `POST` for a read-only operation; includes verb `getAll` in URL; not cacheable. | `GET /api/v1/books` (`200 OK`) |
| 3 | `GET /book/create?title=Java&author=James` | Uses `GET` to create a resource; exposes data in query string; uses singular `book` and verb `create`. | `POST /api/v1/books` with JSON body (`201 Created`) |
| 4 | `POST /books/5/update` | Uses `POST` with an action verb `/update` instead of standard `PUT` or `PATCH`. | `PUT /api/v1/books/5` or `PATCH /api/v1/books/5` (`200 OK`) |
| 5 | `GET /api/book_list` | Uses singular + underscore (`book_list`) instead of plural noun (`books`). | `GET /api/v1/books` (`200 OK`) |
| 6 | `DELETE /books` (with `{ "id": 5 }` in body) | `DELETE` requests should target a specific resource URI, not rely on a request body (many proxies/servers ignore `DELETE` bodies). | `DELETE /api/v1/books/5` (`204 No Content`) |
| 7 | `POST /borrowBook?bookId=5&memberId=2` | Uses verb `borrowBook` and passes payload in query params instead of modeling a loan resource with a JSON body. | `POST /api/v1/loans` with `{ "bookId": 5, "memberId": 2 }` (`201 Created`) |
| 8 | `GET /member/2/books/return/5` | Uses `GET` for a state-changing return operation; overly nested and mixes actions into the path. | `PATCH /api/v1/loans/5/return` (`200 OK`) |
| 9 | `POST /api/v1/books/999` returning `200 OK` with `{ "error": "Book not found" }` | Returns `200 OK` on an error, breaking HTTP semantics and client error handling. | `GET /api/v1/books/999` returning `404 Not Found` with error details |
| 10 | `GET /searchBooksByAuthorName?name=Martin` | Uses RPC-style verb `searchBooksByAuthorName` instead of filtering the collection resource with query parameters. | `GET /api/v1/books?author=Martin` (`200 OK`) |

---

## Part 3: Running the Spring Boot App (No DB)

```bash
cd school-library-api
mvn spring-boot:run
```

The server starts on `http://localhost:8080` with pre-seeded in-memory books and members.
