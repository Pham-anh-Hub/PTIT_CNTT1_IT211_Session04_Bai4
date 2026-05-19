package session04_bai4.ptit_cntt1_it211_session04_bai4;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class PtitCntt1It211Session04Bai4Application {

    public static void main(String[] args) {
        SpringApplication.run(PtitCntt1It211Session04Bai4Application.class, args);
    }

    @Bean
    // Chạy 1 lần duy nhất khi start ứng dụng
    public CommandLineRunner runner(ProductRepository productRepository){
        return args -> {
            List<Product> products = new ArrayList<>();
            products.add(new Product("P001", "iPhone 15 Pro Max", 29990000.0, 50, true));
            products.add(new Product("P002", "Samsung Galaxy S24 Ultra", 26490000.0, 35, true));
            products.add(new Product("P003", "MacBook Air M3", 27990000.0, 20, true));
            products.add(new Product("P004", "Sony WH-1000XM5 (Hết hàng)", 6490000.0, 0, false));
            products.add(new Product("P005", "Bàn phím cơ Keychron K2", 1850000.0, 15, true));

            productRepository.saveAll(products);

        };
    }

}
