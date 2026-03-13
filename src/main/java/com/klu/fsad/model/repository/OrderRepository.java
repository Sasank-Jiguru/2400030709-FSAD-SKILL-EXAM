
package com.klu.fsad.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.model.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
