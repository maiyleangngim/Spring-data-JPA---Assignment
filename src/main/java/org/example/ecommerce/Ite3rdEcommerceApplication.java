package org.example.ecommerce;

import lombok.RequiredArgsConstructor;
import org.example.ecommerce.auditing.Book;
import org.example.ecommerce.auditing.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import static org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO;


@SpringBootApplication
@EnableJpaAuditing
@RequiredArgsConstructor
@EnableConfigurationProperties
@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)
public class Ite3rdEcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(Ite3rdEcommerceApplication.class, args);
    }


}


//public class Ite3rdEcommerceApplication implements CommandLineRunner {
//
//    private final BookRepository bookRepository;
//
//    public static void main(String[] args) {
//        SpringApplication.run(Ite3rdEcommerceApplication.class, args);
//    }
//
//    @Override
//    public void run(String... args) {
//        Book book = new Book();
//        book.setName("Mindset");
//        book.setDescription("Build strong mindset");
//
//        bookRepository.save(book);
//    }
//}
