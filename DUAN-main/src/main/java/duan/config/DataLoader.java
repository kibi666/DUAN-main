package duan.config;

import duan.repository.ArticleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import duan.model.Article;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(ArticleRepository repository) {
        return args -> {
            repository.save(new Article(
                "Khám phá công nghệ Java Spring Boot",
                "Spring Boot giúp phát triển ứng dụng Web nhanh chóng và mạnh mẽ.",
                "Nội dung chi tiết về Spring Boot: Đây là một framework hàng đầu trong hệ sinh thái Java, cho phép lập trình viên tối giản hóa cấu hình và tập trung vào nghiệp vụ logic...",
                "Nguyễn Văn A",
                "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=600&auto=format&fit=crop"
            ));
            repository.save(new Article(
                "Xu hướng lập trình Web",
                "Các công nghệ mới đang thay đổi cách chúng ta xây dựng giao diện người dùng.",
                "Sự kết hợp giữa backend mạnh mẽ như Java và các thư viện giao diện hiện đại đang tạo ra những trải nghiệm người dùng tuyệt vời hơn bao giờ hết...",
                "Trần Thị B",
                "https://images.unsplash.com/photo-1498050108023-c5249f4df085?w=600&auto=format&fit=crop"
            ));
        };
    }
}