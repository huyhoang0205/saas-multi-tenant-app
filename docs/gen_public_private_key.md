## 📌 Tạo cặp khóa RSA 

Thuật toán RSA được sử dụng rộng rãi cho các chứng chỉ SSL/TLS, SSH, và mã hóa dữ liệu nói chung. Kích thước khóa khuyến nghị hiện tại là ít nhất **2048-bit** hoặc **4096-bit** để đảm bảo an toàn.

### Bước 1: Tạo Private Key (Khóa bí mật)
Chạy lệnh sau để tạo một Private Key RSA mã hóa bằng thuật toán AES-256 (yêu cầu nhập mật khẩu để bảo vệ khóa):


```bash
openssl genrsa -aes256 -out src/main/resources/certs/private_key.pem 4096

```

*Nếu bạn muốn tạo Private Key **không có mật khẩu** (không khuyến nghị cho môi trường sản xuất), hãy bỏ tham số `-aes256`:*

```bash
openssl genrsa -out src/main/resources/certs/private_key.pem 4096

```

### Bước 2: Trích xuất Public Key (Khóa công khai)

Từ Private Key đã tạo ở Bước 1, sử dụng lệnh sau để trích xuất Public Key tương ứng:

```bash
openssl rsa -in src/main/resources/certs/private_key.pem -pubout -out src/main/resources/certs/public_key.pem

```

---