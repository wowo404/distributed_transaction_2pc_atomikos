package org.liu.order;

import org.liu.common.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @Author lzs
 * @Date 2023/9/2 10:35
 **/
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}