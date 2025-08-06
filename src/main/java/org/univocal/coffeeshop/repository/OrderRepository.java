package org.univocal.coffeeshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.univocal.coffeeshop.entity.Customer;
import org.univocal.coffeeshop.entity.Order;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer(Customer customer);

    List<Order> findByStatus(Order.OrderStatus status);

    List<Order> findByCustomerOrderByOrderTimeDesc(Customer customer);
}