# Player Evaluation System - MVC 2

Hệ thống quản lý thông tin cầu thủ được phát triển theo mô hình MVC 2 (Model-View-Controller) sử dụng Servlet, JSP và JDBC.

## Kiến trúc MVC 2

- **Model**: Java Beans (Indexer, Player, PlayerIndex) và DAO classes
- **View**: JSP files (index.jsp, edit.jsp)
- **Controller**: Servlet (PlayerIndexServlet)

## Yêu cầu

- Java 11 hoặc cao hơn
- Maven 3.6+
- MySQL 8.0+
- Tomcat 9.0+ hoặc Servlet container tương đương
- Database `player_evaluation` đã được tạo sẵn (theo schema SQL có sẵn)

## Cấu hình

1. Cập nhật thông tin kết nối database trong `src/main/java/com/exam/playerevaluation/util/DBConnection.java`:
   ```java
   private static final String DB_URL = "jdbc:mysql://localhost:3306/player_evaluation?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
   private static final String DB_USER = "root";
   private static final String DB_PASSWORD = "your_password";
   ```

2. Đảm bảo database đã có dữ liệu indexer:
   ```sql
   INSERT INTO indexer (name, valueMin, valueMax) VALUES ('speed', 10, 100);
   INSERT INTO indexer (name, valueMin, valueMax) VALUES ('strength', 0, 10);
   INSERT INTO indexer (name, valueMin, valueMax) VALUES ('accurate', 0, 1);
   ```

## Chạy ứng dụng

### Cách 1: Sử dụng Tomcat Maven Plugin

```bash
mvn clean install
mvn tomcat7:run
```

### Cách 2: Deploy lên Tomcat

1. Build project:
   ```bash
   mvn clean package
   ```

2. Copy file `target/player-evaluation.war` vào thư mục `webapps` của Tomcat

3. Khởi động Tomcat

4. Truy cập: `http://localhost:8080/player-evaluation/`

## Tính năng

- ✅ Tạo UI giống hình ảnh mô tả
- ✅ Thêm mới thông tin cầu thủ
- ✅ Xem danh sách tất cả cầu thủ
- ✅ Chỉnh sửa thông tin cầu thủ
- ✅ Xóa cầu thủ
- ✅ Validation dữ liệu trước khi lưu/cập nhật
- ✅ UI/UX đẹp và responsive

## Cấu trúc dự án

```
src/
├── main/
│   ├── java/com/exam/playerevaluation/
│   │   ├── model/          # Model classes (Java Beans)
│   │   ├── dao/            # DAO classes với JDBC
│   │   ├── servlet/        # Servlet Controllers
│   │   ├── filter/         # Filter classes
│   │   └── util/           # Utility classes (DBConnection)
│   └── webapp/
│       ├── WEB-INF/
│       │   └── web.xml     # Deployment descriptor
│       ├── index.jsp       # Trang chủ
│       ├── edit.jsp        # Trang chỉnh sửa
│       ├── error.jsp       # Trang lỗi
│       └── css/
│           └── style.css   # CSS styles
└── pom.xml
```

## Luồng xử lý

1. **Request** → Servlet (Controller)
2. **Servlet** → Gọi DAO để truy vấn database
3. **DAO** → Trả về Model (Java Beans)
4. **Servlet** → Set attribute và forward đến JSP
5. **JSP** → Hiển thị dữ liệu cho người dùng

## Validation

- **Frontend**: HTML5 validation (required, maxlength)
- **Backend**: Validation trong Servlet
  - Player name: Bắt buộc, tối đa 64 ký tự
  - Player age: Bắt buộc, tối đa 10 ký tự
  - Index name: Bắt buộc
  - Value: Bắt buộc, phải nằm trong khoảng [valueMin, valueMax] của indexer tương ứng

## API Endpoints

- `GET /player-index` - Hiển thị danh sách tất cả player indices
- `GET /player-index?action=edit&id={id}` - Hiển thị form chỉnh sửa
- `GET /player-index?action=delete&id={id}` - Xóa player index
- `POST /player-index?action=add` - Tạo mới player index
- `POST /player-index?action=update` - Cập nhật player index
