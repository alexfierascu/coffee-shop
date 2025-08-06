package org.univocal.coffeeshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.univocal.coffeeshop.entity.Customer;
import org.univocal.coffeeshop.entity.Order;
import org.univocal.coffeeshop.entity.OrderItem;
import org.univocal.coffeeshop.entity.Product;
import org.univocal.coffeeshop.repository.CustomerRepository;
import org.univocal.coffeeshop.repository.OrderRepository;
import org.univocal.coffeeshop.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Optional<Order> order = orderRepository.findById(id);
        return order.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Order>> getOrdersByCustomer(@PathVariable Long customerId) {
        Optional<Customer> customer = customerRepository.findById(customerId);
        if (customer.isPresent()) {
            List<Order> orders = orderRepository.findByCustomerOrderByOrderTimeDesc(customer.get());
            return ResponseEntity.ok(orders);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(@PathVariable Order.OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody CreateOrderRequest request) {
        Optional<Customer> customer = customerRepository.findById(request.getCustomerId());
        if (!customer.isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        Order order = new Order(customer.get());

        for (CreateOrderRequest.OrderItemRequest itemRequest : request.getItems()) {
            Optional<Product> product = productRepository.findById(itemRequest.getProductId());
            if (!product.isPresent() || product.get().getStock() < itemRequest.getQuantity()) {
                return ResponseEntity.badRequest().build();
            }

            OrderItem orderItem = new OrderItem(order, product.get(), itemRequest.getQuantity());
            order.getItems().add(orderItem);

            // Update stock
            Product p = product.get();
            p.setStock(p.getStock() - itemRequest.getQuantity());
            productRepository.save(p);
        }

        order.calculateTotal();
        Order savedOrder = orderRepository.save(order);
        return ResponseEntity.ok(savedOrder);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, @RequestBody UpdateStatusRequest request) {
        Optional<Order> optionalOrder = orderRepository.findById(id);

        if (optionalOrder.isPresent()) {
            Order order = optionalOrder.get();
            order.setStatus(request.getStatus());
            return ResponseEntity.ok(orderRepository.save(order));
        }

        return ResponseEntity.notFound().build();
    }

    // Helper classes for request bodies
    public static class CreateOrderRequest {
        private Long customerId;
        private List<OrderItemRequest> items;

        public Long getCustomerId() { return customerId; }
        public void setCustomerId(Long customerId) { this.customerId = customerId; }

        public List<OrderItemRequest> getItems() { return items; }
        public void setItems(List<OrderItemRequest> items) { this.items = items; }

        public static class OrderItemRequest {
            private Long productId;
            private Integer quantity;

            public Long getProductId() { return productId; }
            public void setProductId(Long productId) { this.productId = productId; }

            public Integer getQuantity() { return quantity; }
            public void setQuantity(Integer quantity) { this.quantity = quantity; }
        }
    }

    public static class UpdateStatusRequest {
        private Order.OrderStatus status;

        public Order.OrderStatus getStatus() { return status; }
        public void setStatus(Order.OrderStatus status) { this.status = status; }
    }
}
