# Kiến trúc hệ thống

## 1. Flow đăng ký

```mermaid
flowchart LR
    A[Register] --> B[Save INACTIVE] --> C[Async email] --> D[Verify] --> E[ACTIVE] --> F[Login]
```

## 2. Flow forgot-password

```mermaid
flowchart LR
    A[Rate limit Redis] --> B[Tạo token] --> C[Async email] --> D[Reset] --> E[Login]
```

## 3. Flow login

```mermaid
flowchart LR
    A[Rate limit Redis] --> B[Tìm user] --> C[Check INACTIVE] --> D[So khớp password] --> E[JWT] --> F[Response]
```

## 4. Flow upload ảnh

```mermaid
flowchart LR
    A[Chọn file] --> B[POST upload-image FormData] --> C[Check định dạng và dung lượng] --> D[Lưu uploads/products tên UUID] --> E[Trả URL] --> F[Preview và điền imageUrl]
```

## 5. Flow tìm kiếm sản phẩm

```mermaid
flowchart LR
    A[Nhập bộ lọc] --> B[GET search] --> C[ProductSpecification ghép điều kiện] --> D[Page ProductResponse] --> E[Hiển thị và Pagination]
```
