package org.liu.order;

import lombok.RequiredArgsConstructor;
import org.liu.common.Order;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Author lzs
 * @Date 2023/9/2 9:29
 **/
@Transactional
@RequiredArgsConstructor
@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public void save(Order order) {
        orderRepository.save(order);
    }

    public void edit(Order order) {
        orderRepository.save(order);
        if (order.getAmount() == 5.0) {
            throw new RuntimeException("编辑订单失败，orderId=" + order.getId());
        }
    }
}
