## Phần 1 – Phân tích lỗi:
### Chỉ ra và giải thích các lỗi trong khai báo của Junior dev:
`@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }`

1. Lỗi với phương thức HTTP dev sử dụng: 
   * Với nghiệp vụ Cập nhật toàn bộ thông tin sản phẩm - nhưng Dev lại sử dụng với phương thức với endpoint POST thay vì PUT
   * Nội dung chi tiết sản phẩm vẫn sẽ được cập nhật nếu id đã tồn tại, nhưng nếu client gửi lên với nội dung RequestBody(id=null/chưa tồn tại) servẻ sẽ coi như đó là 1 sản phẩm mới và tiến hành tạo mới
2. Lạm dụng trực tiếp Entity/Model ở @RequestBody và kiểu trả về
   * Hàm đang hứng trực tiếp @RequestBody Product p và trả về kiểu dữ liệu Product (là lớp Entity ánh xạ trực tiếp xuống Database)
   * Nên dùng một lớp DTO (Data Transfer Object) riêng cho Request và Response (ví dụ: ProductUpdateRequest và ProductResponse)