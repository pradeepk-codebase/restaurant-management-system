package com.restaurant.management.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

import com.restaurant.management.entity.*;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {

	List<OrderItem> findByOrder_Id (long orderId);

}
