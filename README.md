# 📰 Eevgen News

Eevgen News is a **Spring Boot + Thymeleaf web application** that allows users to create, read, and interact with blog posts.  
It features user authentication, profile management, blog post CRUD, a contact form, and a clean Bootstrap-based UI.

---

## ✨ Features
- 🔐 **User Authentication** (login, registration, email verification, logout)
- 👤 **Profile Management** (edit profile, avatar upload via AWS S3, bio, nickname)
- 📝 **Blog Posts**
    - Add, edit, and view posts
    - Upload post images
    - Track views and followers
- 📬 **Contact Form**
- 📱 Responsive design (Bootstrap 5 + Thymeleaf)
- ⚡ Built with **Spring Boot, Hibernate, PostgreSQL**
- 🐳 **Dockerized** — run with Docker or Docker Compose

---

### Key HTML Templates
- `home.html` → Landing page
- `blog.html` → Blog feed
- `post_details.html` → Single article
- `add_post.html` → Create new post
- `redact_post.html` → Edit post
- `profile.html` → User profile
- `edit_profile.html` → Edit profile
- `register.html` → User registration
- `login.html` → Authentication
- `verify.html` → Email verification
- `contact.html` → Contact form
- `about.html` → About page
- `error.html` → Custom error page
- `header.html` + `footer.html` → Shared layout blocks


---

## 🚀 Getting Started

### ✅ Prerequisites
- Java 17+
- Maven
- Docker & Docker Compose (recommended)

### ▶️ Run Locally
1. Clone the repository:
   ```bash
    git clone https://github.com/your-username/eevgen-news.git
   cd eevgen-news
2. Environment variables
- The project uses a .env file to store sensitive configs like Postgres, AWS S3, Gmail, etc.
- Your .gitignore already ignores .env so it won’t be uploaded to GitHub ✅
- Example .env (already in your project):
    ```
    POSTGRES_USER=postgres
    POSTGRES_PASSWORD=your_password
    POSTGRES_DB=postgres

    SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/postgres
    SPRING_DATASOURCE_USERNAME=postgres
    SPRING_DATASOURCE_PASSWORD=your_password
    
    MAIL_USERNAME=your-email@gmail.com
    MAIL_PASSWORD=your-app-password
    
    HUNTER_API_KEY=your-hunter-key
    
    AWS_BUCKET=your-bucket
    AWS_REGION=your-region
    AWS_ACCESS_KEY=your-access-key
    AWS_SECRET_KEY=your-secret-key
👉 Before running, replace values (especially MAIL_*, AWS_*, HUNTER_API_KEY)with your own.
3. Run with Docker Compose

    Your repo already has a Dockerfile and docker-compose.yml.
-    Build & start containers:
    ```bash
    docker-compose up --build -d
This will:
Start a Postgres container (with DB/user/password from .env)
Build and run your Spring Boot app (using the Dockerfile)

- Check logs:
    ```bash
    docker-compose logs -f

- Stop containers:
    ```bash
    docker-compose down

### Project structure
Your project is designed like this:

    eevgen-news/
     ├── src/...
     ├── Dockerfile
     ├── docker-compose.yml
     ├── .env
     ├── .gitignore
     ├── pom.xml
     └── README.md

### Deployment Notes
- The app loads config from environment variables → application.properties maps values like ${SPRING_DATASOURCE_URL}.
- Sensitive keys (.env) should never be committed. Use .gitignore (already set).
- AWS S3 is used for profile pictures / post images.
- Gmail SMTP is used for email verification & notifications.

## 🛠 Tech Stack

| Layer        | Technologies |
|--------------|--------------|
| **Backend**  | Spring Boot 3 · Spring Security · Spring Data JPA · Hibernate |
| **Frontend** | Thymeleaf · Bootstrap 5 |
| **Database** | PostgreSQL |
| **Build**    | Maven |
| **Deployment** | Docker · Docker Compose |
| **Storage**  | AWS S3 (user avatars & post images) |

## 📜 License
This project is licensed under the [MIT License](LICENSE).

---

## 🤝 Contributing
Pull requests are welcome!  
For major changes, please open an issue first to discuss what you would like to change.

---

## 👨‍💻 Author
Developed by **[eevgen](https://github.com/eevgen)** 🚀
