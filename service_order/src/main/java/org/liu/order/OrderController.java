package org.liu.order;

import lombok.RequiredArgsConstructor;
import org.liu.common.Constants;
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
    public void save(@RequestBody Order order, @RequestHeader(Constants.HEADER_EXECUTION_ID) String executionId) {
        orderService.save(order, executionId);
    }

    @PutMapping
    public void edit(@RequestBody Order order, @RequestHeader(Constants.HEADER_EXECUTION_ID) String executionId) {
        orderService.edit(order, executionId);
    }

}
