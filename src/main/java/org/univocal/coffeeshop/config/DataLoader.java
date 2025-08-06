package org.univocal.coffeeshop.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.univocal.coffeeshop.entity.Customer;
import org.univocal.coffeeshop.entity.Product;
import org.univocal.coffeeshop.repository.CustomerRepository;
import org.univocal.coffeeshop.repository.ProductRepository;

import java.math.BigDecimal;

@Slf4j
@Component
public class DataLoader implements CommandLineRunner {


    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        loadSampleData();
    }

    private void loadSampleData() {
        // Load sample products
        if (productRepository.count() == 0) {
            log.info("Loading sample products...");

            // Coffee products
            productRepository.save(Product.builder()
                    .name("Espresso")
                    .description("Rich and bold espresso shot")
                    .price(new BigDecimal("2.50"))
                    .stock(100)
                    .category(Product.Category.COFFEE)
                    .build());

            productRepository.save(Product.builder()
                    .name("Cappuccino")
                    .description("Espresso with steamed milk and foam")
                    .price(new BigDecimal("4.00"))
                    .stock(100)
                    .category(Product.Category.COFFEE)
                    .build());

            productRepository.save(Product.builder()
                    .name("Latte")
                    .description("Espresso with steamed milk")
                    .price(new BigDecimal("4.50"))
                    .stock(100)
                    .category(Product.Category.COFFEE)
                    .build());

            productRepository.save(Product.builder()
                    .name("Americano")
                    .description("Espresso with hot water")
                    .price(new BigDecimal("3.00"))
                    .stock(100)
                    .category(Product.Category.COFFEE)
                    .build());

            productRepository.save(Product.builder()
                    .name("Mocha")
                    .description("Chocolate flavored coffee drink")
                    .price(new BigDecimal("5.00"))
                    .stock(75)
                    .category(Product.Category.COFFEE)
                    .build());

            // Tea products
            productRepository.save(Product.builder()
                    .name("Green Tea")
                    .description("Organic green tea")
                    .price(new BigDecimal("3.00"))
                    .stock(50)
                    .category(Product.Category.TEA)
                    .build());

            productRepository.save(Product.builder()
                    .name("Earl Grey")
                    .description("Classic black tea with bergamot")
                    .price(new BigDecimal("3.25"))
                    .stock(50)
                    .category(Product.Category.TEA)
                    .build());

            productRepository.save(Product.builder()
                    .name("Chamomile Tea")
                    .description("Relaxing herbal tea")
                    .price(new BigDecimal("3.50"))
                    .stock(40)
                    .category(Product.Category.TEA)
                    .build());

            // Pastry products
            productRepository.save(Product.builder()
                    .name("Croissant")
                    .description("Buttery French croissant")
                    .price(new BigDecimal("3.50"))
                    .stock(25)
                    .category(Product.Category.PASTRY)
                    .build());

            productRepository.save(Product.builder()
                    .name("Chocolate Croissant")
                    .description("Croissant filled with chocolate")
                    .price(new BigDecimal("4.00"))
                    .stock(20)
                    .category(Product.Category.PASTRY)
                    .build());

            productRepository.save(Product.builder()
                    .name("Blueberry Muffin")
                    .description("Fresh blueberry muffin")
                    .price(new BigDecimal("2.75"))
                    .stock(30)
                    .category(Product.Category.PASTRY)
                    .build());

            productRepository.save(Product.builder()
                    .name("Banana Bread")
                    .description("Homemade banana bread slice")
                    .price(new BigDecimal("3.25"))
                    .stock(20)
                    .category(Product.Category.PASTRY)
                    .build());

            productRepository.save(Product.builder()
                    .name("Scone")
                    .description("Traditional English scone")
                    .price(new BigDecimal("3.75"))
                    .stock(15)
                    .category(Product.Category.PASTRY)
                    .build());

            // Sandwich products
            productRepository.save(Product.builder()
                    .name("Club Sandwich")
                    .description("Turkey, bacon, lettuce, tomato")
                    .price(new BigDecimal("8.50"))
                    .stock(15)
                    .category(Product.Category.SANDWICH)
                    .build());

            productRepository.save(Product.builder()
                    .name("BLT Sandwich")
                    .description("Bacon, lettuce, and tomato")
                    .price(new BigDecimal("7.00"))
                    .stock(20)
                    .category(Product.Category.SANDWICH)
                    .build());

            productRepository.save(Product.builder()
                    .name("Grilled Cheese")
                    .description("Classic grilled cheese sandwich")
                    .price(new BigDecimal("6.50"))
                    .stock(25)
                    .category(Product.Category.SANDWICH)
                    .build());

            // Other products
            productRepository.save(Product.builder()
                    .name("Bagel with Cream Cheese")
                    .description("Fresh bagel with cream cheese")
                    .price(new BigDecimal("4.50"))
                    .stock(30)
                    .category(Product.Category.OTHER)
                    .build());

            productRepository.save(Product.builder()
                    .name("Fruit Salad")
                    .description("Mixed seasonal fruits")
                    .price(new BigDecimal("5.50"))
                    .stock(10)
                    .category(Product.Category.OTHER)
                    .build());

            log.info("Sample products loaded successfully!");
        }

        // Load sample customers
        if (customerRepository.count() == 0) {
            log.info("Loading sample customers...");

            customerRepository.save(Customer.builder()
                    .name("John Doe")
                    .email("john.doe@email.com")
                    .phone("555-0101")
                    .build());

            customerRepository.save(Customer.builder()
                    .name("Jane Smith")
                    .email("jane.smith@email.com")
                    .phone("555-0102")
                    .build());

            customerRepository.save(Customer.builder()
                    .name("Bob Johnson")
                    .email("bob.johnson@email.com")
                    .phone("555-0103")
                    .build());

            customerRepository.save(Customer.builder()
                    .name("Alice Cooper")
                    .email("alice.cooper@email.com")
                    .phone("555-0104")
                    .build());

            customerRepository.save(Customer.builder()
                    .name("David Wilson")
                    .email("david.wilson@email.com")
                    .phone("555-0105")
                    .build());

            customerRepository.save(Customer.builder()
                    .name("Emma Davis")
                    .email("emma.davis@email.com")
                    .phone("555-0106")
                    .build());

            log.info("Sample customers loaded successfully!");
        }

        log.info("Data loading completed!");
        log.info("Products in database: {}", productRepository.count());
        log.info("Customers in database: {}", customerRepository.count());
    }
}