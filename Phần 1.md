Junior dev viết:

@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }

Có các lỗi chính:

Lỗi 1: Dùng sai HTTP method

Cập nhật toàn bộ sản phẩm phải dùng:

@PutMapping("/products/{productId}")

Không nên dùng POST, vì POST thường dùng để tạo mới tài nguyên.

Lỗi 2: Sai ý nghĩa RESTful

Endpoint có {productId} nghĩa là đang thao tác với sản phẩm đã tồn tại.

Vì vậy:

PUT /api/v1/products/{productId}

mới đúng để cập nhật sản phẩm theo ID.

Còn:

POST /api/v1/products

thường dùng để tạo sản phẩm mới.

Lỗi 3: Chưa xử lý trường hợp ID không tồn tại

Nếu productId không tồn tại mà vẫn trả Product, client sẽ không biết cập nhật thất bại hay thành công.

Nên trả về lỗi phù hợp, ví dụ:

404 Not Found