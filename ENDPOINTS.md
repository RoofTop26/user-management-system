## Tổng cộng: 56 endpoint (33 admin + 23 portal)

## Admin (33 endpoint)

| Method | Path | Quyền | Mô tả |
|---|---|---|---|
| POST | /admin/login | PUBLIC | Admin đăng nhập, trả về token role ADMIN |
| POST | /admin/admins | PUBLIC | Tạo tài khoản Admin mới |
| GET | /admin/admins | ADMIN | Lấy danh sách tất cả admin |
| GET | /admin/admins/{id} | ADMIN | Lấy chi tiết 1 admin |
| PUT | /admin/admins/{id} | ADMIN | Sửa toàn bộ thông tin 1 admin |
| PATCH | /admin/admins/{id} | ADMIN | Sửa 1 phần thông tin 1 admin |
| DELETE | /admin/admins/{id} | ADMIN | Admin xóa 1 admin (chặn tự xóa chính mình) |
| GET | /admin/users | ADMIN | Lấy danh sách toàn bộ User |
| GET | /admin/users/{id} | ADMIN | Lấy chi tiết 1 User theo id |
| POST | /admin/users | ADMIN | Admin tạo 1 User mới |
| PUT | /admin/users/{id} | ADMIN | Admin sửa toàn bộ thông tin 1 User |
| PATCH | /admin/users/{id} | ADMIN | Admin sửa 1 phần thông tin User |
| DELETE | /admin/users/{id} | ADMIN | Admin xoá 1 User (không chặn chính mình) |
| GET | /admin/categories | ADMIN | Lấy danh sách tất cả danh mục |
| GET | /admin/categories/{id} | ADMIN | Lấy chi tiết 1 danh mục theo id |
| POST | /admin/categories | ADMIN | Admin tạo 1 danh mục mới (trùng name trả 409) |
| PUT | /admin/categories/{id} | ADMIN | Admin sửa toàn bộ thông tin 1 danh mục |
| PATCH | /admin/categories/{id} | ADMIN | Admin sửa 1 phần thông tin danh mục |
| DELETE | /admin/categories/{id} | ADMIN | Admin xoá 1 danh mục |
| GET | /admin/products | ADMIN | Lấy danh sách tất cả sản phẩm |
| GET | /admin/products/search | ADMIN | Tìm kiếm sản phẩm theo keyword, minPrice, maxPrice, categoryId (cả ACTIVE lẫn INACTIVE) |
| GET | /admin/products/{id} | ADMIN | Lấy chi tiết 1 sản phẩm theo id |
| GET | /admin/products/category/{categoryId} | ADMIN | Lấy danh sách sản phẩm theo danh mục |
| POST | /admin/products/upload-image | ADMIN | Upload ảnh sản phẩm (jpg/png/webp, tối đa 5MB), trả về URL ảnh |
| POST | /admin/products | ADMIN | Admin tạo 1 sản phẩm mới |
| PUT | /admin/products/{id} | ADMIN | Admin sửa toàn bộ thông tin 1 sản phẩm |
| PATCH | /admin/products/{id} | ADMIN | Admin sửa 1 phần thông tin sản phẩm |
| DELETE | /admin/products/{id} | ADMIN | Admin xoá 1 sản phẩm |
| GET | /admin/orders | ADMIN | Lấy danh sách tất cả đơn hàng |
| GET | /admin/orders/{id} | ADMIN | Lấy chi tiết 1 đơn hàng (kèm userId, userName) |
| PATCH | /admin/orders/{id}/confirm | ADMIN | Xác nhận đơn hàng PENDING thành CONFIRMED |
| PATCH | /admin/orders/{id}/cancel | ADMIN | Hủy đơn hàng PENDING hoặc CONFIRMED, hoàn stock |
| GET | /admin/statistics | ADMIN | Thống kê doanh thu, đơn hàng theo trạng thái, tổng user/sản phẩm/danh mục, top 5 bán chạy |

## Portal (23 endpoint)

| Method | Path | Quyền | Mô tả |
|---|---|---|---|
| POST | /portal/register | PUBLIC | User tự đăng ký tài khoản |
| POST | /portal/verify-email | PUBLIC | Xác thực email bằng token từ email để kích hoạt tài khoản |
| POST | /portal/login | PUBLIC | User đăng nhập, trả về token role USER |
| POST | /portal/forgot-password | PUBLIC | Gửi email đặt lại mật khẩu nếu email tồn tại |
| POST | /portal/reset-password | PUBLIC | Đặt lại mật khẩu bằng token từ email |
| GET | /portal/me | USER | User xem hồ sơ của chính mình |
| PATCH | /portal/me | USER | User sửa hồ sơ (chỉ name, dob) |
| PATCH | /portal/me/password | USER | User tự đổi password |
| GET | /portal/categories | PUBLIC | Lấy danh sách danh mục ACTIVE |
| GET | /portal/categories/{id} | PUBLIC | Lấy chi tiết 1 danh mục ACTIVE theo id |
| GET | /portal/products | PUBLIC | Lấy danh sách sản phẩm ACTIVE |
| GET | /portal/products/search | PUBLIC | Tìm kiếm sản phẩm ACTIVE theo keyword, minPrice, maxPrice, categoryId |
| GET | /portal/products/{id} | PUBLIC | Lấy chi tiết 1 sản phẩm ACTIVE theo id |
| GET | /portal/products/category/{categoryId} | PUBLIC | Lấy danh sách sản phẩm ACTIVE theo danh mục |
| GET | /portal/cart | USER | Xem giỏ hàng |
| POST | /portal/cart | USER | Thêm sản phẩm vào giỏ hàng |
| PUT | /portal/cart/{itemId} | USER | Sửa số lượng 1 item trong giỏ hàng |
| DELETE | /portal/cart/{itemId} | USER | Xóa 1 item khỏi giỏ hàng |
| DELETE | /portal/cart | USER | Xóa toàn bộ giỏ hàng |
| POST | /portal/checkout | USER | Đặt hàng từ giỏ hàng, trừ tồn kho, tạo đơn PENDING |
| GET | /portal/orders | USER | Xem danh sách đơn hàng của mình, mới nhất trước |
| GET | /portal/orders/{id} | USER | Xem chi tiết 1 đơn hàng của mình |
| POST | /portal/orders/{id}/cancel | USER | Hủy đơn hàng PENDING, hoàn stock |