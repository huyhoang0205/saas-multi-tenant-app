# 🏢 SaaS Multi-Tenant App

<div align="center">

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-RSA-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)

**Backend SaaS đa tenant · Schema-per-tenant · Spring Security + JWT**


</div>

Ứng dụng backend SaaS mẫu xây dựng trên **Spring Boot**, hỗ trợ nhiều khách hàng (tenant) trên cùng một cơ sở dữ liệu PostgreSQL. Mỗi tenant được cách ly bằng **schema riêng**, kèm luồng đăng ký — duyệt — cấp phát tài nguyên tự động và các API quản lý người dùng, sản phẩm, danh mục cùng biến động tồn kho.

---

## ✨ Tính năng chính

| | Tính năng |
|---|-----------|
| 🏗️ | **Multi-tenant theo schema** — Mỗi công ty có schema PostgreSQL riêng (`tenant_<company_code>`), Hibernate dùng chế độ `SCHEMA` và `TenantContext` để chuyển schema theo tenant. |
| 📋 | **Đăng ký & vòng đời tenant** — API đăng ký tenant mới, duyệt (`approve`), kích hoạt, tạm ngưng và vô hiệu hóa; trạng thái: `PENDING`, `ACTIVE`, `SUSPENDED`, `INACTIVE`. |
| ⚙️ | **Cấp phát tenant tự động** — Khi duyệt tenant, hệ thống tạo schema, chạy Flyway migration riêng và khởi tạo tài khoản admin ban đầu. |
| 🔐 | **Xác thực JWT (RSA)** — Đăng nhập trả access token ký bằng cặp khóa RSA; API được bảo vệ stateless qua Spring Security. |
| 👥 | **Phân quyền người dùng (RBAC)** — Vai trò `PLATFORM_ADMIN`, `COMPANY_ADMIN`, `ADMINISTRATOR`, `USER`, `SALES_OPERATOR` gắn với tenant hoặc cấp nền tảng. |
| 📦 | **Quản lý kho hàng** — CRUD danh mục (`categories`), sản phẩm (`products`) và biến động tồn kho nhập/xuất (`stock_mvts`) trong phạm vi schema của từng tenant. |
| 🗄️ | **Migration & dữ liệu dùng chung** — Flyway quản lý schema `public` (bảng `tenants`, `users`) và migration độc lập cho từng schema tenant. |

---

## 🛠️ Tech Stack

![Spring](https://img.shields.io/badge/Spring-Web%20MVC-6DB33F?logo=spring&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring-Security-6DB33F?logo=springsecurity&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-JPA-59666C?logo=hibernate&logoColor=white)
![Flyway](https://img.shields.io/badge/Flyway-Migration-CC0200?logo=flyway&logoColor=white)
![Lombok](https://img.shields.io/badge/Lombok-Enabled-FE1717)

| Thành phần | Công nghệ |
|------------|-----------|
| ☕ Ngôn ngữ | Java 21 |
| 🍃 Framework | Spring Boot 4.0.6 |
| 🌐 API | Spring Web MVC, Bean Validation |
| 🔒 Bảo mật | Spring Security, JWT (jjwt 0.12) |
| 💾 Persistence | Spring Data JPA, Hibernate |
| 🐘 Cơ sở dữ liệu | PostgreSQL 17 |
| 📜 Migration | Flyway |
| 🔧 Tiện ích | Lombok, SpringDoc OpenAPI |
| 📦 Build | Maven (Maven Wrapper) |
| 🐳 DevOps | Docker Compose (PostgreSQL) |

---

## 🚀 Hướng dẫn cài đặt

### 📌 Yêu cầu

- ☕ **JDK 21**
- 📦 **Maven 3.9+** (hoặc dùng `./mvnw` có sẵn trong repo)
- 🐳 **Docker** & **Docker Compose** (khuyến nghị, để chạy PostgreSQL)
- 🔑 **OpenSSL** (nếu cần tạo lại cặp khóa JWT)

### 1️⃣ Clone repository

```bash
git clone <url-repository>
cd saas-multi-tenant-app
```

### 2️⃣ Cấu hình biến môi trường

Sao chép file mẫu và chỉnh các giá trị phù hợp:

```bash
cp .env.example .env
```

Ví dụ nội dung `.env`:

```env
SPRING_PROFILES_ACTIVE=dev
DB_HOST=localhost
DB_PORT=5432
DB_NAME=saas-app-db
DB_USERNAME=postgres
DB_PASSWORD=postgres
SERVER_PORT=8080
```

> ⚠️ **Lưu ý:** `application.yaml` đọc biến `DB_USERNAME`. File `docker-compose.yaml` dùng `DB_USER` cho container Postgres — hãy đặt cùng giá trị trong `.env` nếu dùng Docker.

### 3️⃣ Khóa JWT (RSA)

Ứng dụng cần cặp khóa tại `src/main/resources/certs/` (mặc định: `private_key.pem`, `public_key.pem`). Repo có thể đã chứa sẵn key mẫu; với môi trường thật, hãy tạo key mới theo hướng dẫn trong [docs/gen_public_private_key.md](docs/gen_public_private_key.md).

Tùy chọn cấu hình qua biến môi trường:

```env
JWT_PRIVATE_KEY_PATH=certs/private_key.pem
JWT_PUBLIC_KEY_PATH=certs/public_key.pem
JWT_ACCESS_TOKEN_EXPIRATION=86400000
```

### 4️⃣ Chạy PostgreSQL

```bash
docker compose up -d
```

Kiểm tra container:

```bash
docker compose ps
```

### 5️⃣ Chạy ứng dụng

```bash
./mvnw spring-boot:run
```

Hoặc build JAR rồi chạy:

```bash
./mvnw clean package -DskipTests
java -jar target/saas-multi-tenant-app-0.0.1-SNAPSHOT.jar
```

Ứng dụng lắng nghe tại 🌐 `http://localhost:8080` (hoặc cổng trong `SERVER_PORT`).

Flyway sẽ tự chạy migration cho schema `public` khi khởi động. Migration cho từng tenant được thực hiện khi tenant được **duyệt** (`POST /api/v1/tenants/approve/{tenant-id}`).

### 6️⃣ Kiểm tra nhanh

| Method | Endpoint | Mô tả |
|--------|----------|--------|
| `POST` | `/api/v1/auth/register` | 📝 Đăng ký tenant mới |
| `POST` | `/api/v1/auth/login` | 🔑 Đăng nhập, nhận JWT |
| `GET` | `/api/v1/tenants` | 🏢 Danh sách tenant (cần xác thực) |
| `GET` | `/api/v1/products` | 📦 Sản phẩm trong tenant (cần xác thực + ngữ cảnh tenant) |

Các route khác: `/api/v1/users` · `/api/v1/categories` · `/api/v1/stocks`

---

## 📁 Cấu trúc thư mục

```
saas-multi-tenant-app/
├── 📂 src/main/java/com/huyhoang25/saas/
│   ├── Application.java              # 🚀 Điểm khởi chạy Spring Boot
│   ├── auth/                         # 🔐 Login, đăng ký tenant
│   ├── config/                       # ⚙️ Multi-tenant, JPA, cache, filter
│   ├── controllers/                  # 🌐 REST controllers
│   ├── entity/                       # 📋 JPA entities & enums
│   ├── exception/                    # ⚠️ Exception & GlobalExceptionHandler
│   ├── mapper/                       # 🔄 Chuyển đổi entity ↔ DTO
│   ├── repository/                   # 💾 Spring Data repositories
│   ├── request/ & response/          # 📨 DTO request/response
│   ├── security/                     # 🛡️ JWT, SecurityConfig, filter
│   └── service/                      # 💼 Business logic & provisioning
├── 📂 src/main/resources/
│   ├── application.yaml              # ⚙️ Cấu hình ứng dụng
│   ├── certs/                        # 🔑 Khóa RSA cho JWT
│   └── db/migration/
│       ├── common/                   # 🗄️ Migration schema public
│       └── tenant/                   # 🏢 Migration schema từng tenant
├── 📂 docs/                          # 📖 Tài liệu bổ sung (tạo khóa JWT, ...)
├── docker-compose.yaml               # 🐳 PostgreSQL local
├── pom.xml                           # 📦 Dependencies Maven
├── .env.example                      # 📝 Mẫu biến môi trường
└── mvnw, mvnw.cmd                    # 🔧 Maven Wrapper
```

---

## 📄 License

![License](https://img.shields.io/badge/License-lightgrey?style=flat-square)

Contact: Nguyễn Đình Huy Hoàng - [ndhhoang.02052002@gmail.com]

---

<div align="center">

Made with ☕ Java & 🍃 Spring Boot


</div>
