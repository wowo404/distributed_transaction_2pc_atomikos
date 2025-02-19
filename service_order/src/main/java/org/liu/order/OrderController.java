package org.liu.order;

import lombok.RequiredArgsConstructor;
import org.liu.common.Order;
import org.springframework.web.bind.annotation.*;

/**
 * @Author lzs
 * @Date 2023/9/2 9:31
 **/
@RequiredArgsConstructor
@RequestMapping("order")
@RestController
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public void save(@RequestBody Order order) {
        orderService.save(order);
    }

    @PutMapping
    public void edit(@RequestBody Order order) {
        orderService.edit(order);
    }

}
