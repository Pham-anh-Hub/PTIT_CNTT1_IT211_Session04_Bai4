package session04_bai4.ptit_cntt1_it211_session04_bai4;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        // Gọi xuống repo lấy toàn bộ sản phẩm lên để hiển thị
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // 1. API cập nhật toàn bộ thông tin sản phẩm (PUT)
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable("productId") String productId,
            @RequestBody Product productDetails) {
        return productService.updateProduct(productId, productDetails);
    }

    // 2. API xóa sản phẩm theo ID (DELETE)
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable("productId") String productId) {
        return productService.deleteProduct(productId);
    }

}
