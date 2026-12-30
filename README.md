# BIT235 Assessment 2, Part B — Wiki Application

**Huang Chenhang (s1580550)** · BIT235 Object Oriented Programming · 2026 Semester 1

A Spring Boot MVC wiki built on the Part A login. Guests can read articles and categories;
a signed-in administrator can create, edit and delete articles and create categories.

---

## How to run

The application listens on port **8081** (set in `application.properties`), because Steam
keeps port 8080 busy on this computer.

**From VS Code:** open `src/main/java/com/mpoly/wiki/WikiApplication.java` and press the
**Run** link above `main`, or open the terminal and type:

```bash
java -jar target/bit235-wiki-2.0.0.jar
```

**With Maven:**

```bash
mvn spring-boot:run
```

Then open <http://localhost:8081>.

## Accounts

| Username | Password | Notes |
|---|---|---|
| `huangchenhang` | `123` | the administrator from Part A |
| `1` | `1` | the test account the Part B brief asks for |

Passwords are never stored as plain text. Each account keeps a salted **PBKDF2** hash
(`PasswordHasher`), and the login check hashes the typed password again with the same salt
and compares the two hashes.

You can also create a new administrator on the Register page.

---

## Pages

| Page | URL | Who can open it |
|---|---|---|
| Home — recent articles with preview and Read more | `/` | everyone |
| All articles | `/articles` | everyone |
| One article (title, created date, category link, text) | `/articles/{id}` | everyone |
| Categories | `/categories` | everyone |
| One category — its articles | `/categories/{id}` | everyone |
| Login / Register | `/login`, `/register` | everyone |
| Admin console — all articles, Edit / Delete links | `/admin` | admin only |
| Create article | `/admin/articles/new` | admin only |
| Edit article | `/admin/articles/{id}/edit` | admin only |
| Delete list / Delete confirmation | `/admin/articles/delete`, `/admin/articles/{id}/delete` | admin only |
| Create category | `/admin/categories/new` | admin only |
| Manage categories | `/admin/categories` | admin only |

Every page carries the same navigation pane (Home, Articles, Categories, Admin) and a
Logout button when an administrator is signed in. Guests who open an `/admin` address are
redirected to `/login?required` by `LoginInterceptor`.

---

## Project structure

```
src/main/java/com/mpoly/wiki
├─ WikiApplication.java            @SpringBootApplication
├─ controller
│   ├─ HomeController.java         GET /
│   ├─ ArticleController.java      GET /articles, GET /articles/{id}
│   ├─ CategoryController.java     GET /categories, GET /categories/{id}
│   ├─ LoginController.java        GET/POST /login, POST /logout, GET/POST /register
│   └─ AdminController.java        /admin console and article CRUD
├─ service / service.impl          AdminService, ArticleService, CategoryService
├─ repository                      AdminRepository, ArticleRepository, CategoryRepository
│                                  (in-memory implementations)
├─ model                           Admin, Article, Category
├─ form                            LoginForm, RegisterForm, ArticleForm, CategoryForm
├─ exception                       InvalidCredentialsException, InvalidInputException,
│                                  ResourceNotFoundException
├─ config                          LoginInterceptor, WebConfig, GlobalModelAttributes
└─ util                            PasswordHasher, SessionKeys

src/main/resources
├─ templates                       fragments.html + pages (home, articles, article,
│                                  categories, category, login, register, error)
│   └─ admin                       articles, article-form, article-delete-list,
│                                  article-delete-confirm, category-form, categories
└─ static
    ├─ css/wiki.css                one external stylesheet for every page
    ├─ js/validation.js            JavaScript validation + confirm questions
    └─ images/wiki-logo.svg        the logo in the header
```

---

## How the requirements are met

* **Navigation pane on every page** — the shared Thymeleaf fragment `fragments :: header` has
  links to Home, Articles, Categories and Admin, and a Logout button for a signed-in admin.
* **Home page** — the five newest articles, each with a 140-character preview and a Read more link.
* **Single article** — title, created date, a Category link (`/categories/{id}`) and the text.
* **Categories / a single category** — the category list, and each category lists its articles.
* **Admin area only after login** — `LoginInterceptor` checks the session attribute
  `loggedInAdmin` for `/admin` and `/admin/**` and redirects a guest to `/login?required`.
* **Complete CRUD for articles** — create (`/admin/articles/new`), read (all pages), update
  (`/admin/articles/{id}/edit`), delete (list, confirmation page and POST delete).
  Categories can be listed and created.
* **Confirmation** — the delete confirmation page asks "Are you sure you want to delete...?" and
  a JavaScript `confirm()` box appears before an article or category is saved.
* **Password hashing** — `PasswordHasher` (PBKDF2WithHmacSHA256, random salt per password).
* **Test record** — admin username `1`, password `1`, stored hashed like every other account.
* **Thymeleaf fragments** — header/navigation and footer are fragments in `fragments.html`.
* **Web master in the footer of all pages** — `Web master: Huang Chenhang (s1580550)`.
* **HTML and JavaScript validation** — HTML attributes (`required`, `minlength`, `maxlength`,
  `pattern`) plus `validation.js`; the service layer validates again on the server.
* **JUnit tests** — 23 tests: `AdminServiceImplTest`, `ArticleServiceImplTest`,
  `CategoryServiceImplTest`, `PasswordHasherTest`.
* **Static resources** — external CSS, a logo image, a JavaScript file.
* **XSS safety** — every user-written value is printed with `th:text`, which HTML-escapes it.

---

## Tests

```bash
mvn test
```
