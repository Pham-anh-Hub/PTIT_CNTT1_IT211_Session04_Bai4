package session04_bai4.ptit_cntt1_it211_session04_bai4;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
        private final ProductRepository productRepository;

        // PUT: Cập nhật sản phẩm ngắn gọn
        public ResponseEntity<?> updateProduct(String productId, Product productDetails) {
            return productRepository.findById(productId)
                    .map(existingProduct -> {
                        existingProduct.setName(productDetails.getName());
                        existingProduct.setPrice(productDetails.getPrice());
                        existingProduct.setQuantity(productDetails.getQuantity());
                        existingProduct.setStatus(productDetails.getStatus());
                        return ResponseEntity.ok(productRepository.save(existingProduct));
                    })
                    .orElseGet(() -> ResponseEntity.notFound().build());
        }

        // DELETE: Xóa sản phẩm ngắn gọn
        public ResponseEntity<?> deleteProduct(String productId) {
            return productRepository.findById(productId)
                    .map(product -> {
                        productRepository.delete(product);
                        return ResponseEntity.noContent().build();
                    })
                    .orElseGet(() -> ResponseEntity.notFound().build());
        }

        public ResponseEntity<?> getAllProducts(){
            return ResponseEntity.ok(productRepository.findAll());
        }
}
