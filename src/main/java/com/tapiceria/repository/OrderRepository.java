package com.tapiceria.repository;

import com.tapiceria.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByMpPreferenceId(String preferenceId);
    Optional<Order> findByMpPaymentId(String paymentId);
    List<Order> findAllByOrderByCreatedAtDesc();
}