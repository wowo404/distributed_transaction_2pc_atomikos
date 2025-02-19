package org.liu.entrance.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.liu.common.Constants;
import org.liu.common.Customer;
import org.liu.common.Order;
import org.liu.common.Storage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

/**
 * @Author lzs
 * @Date 2023/9/2 9:27
 **/
@RequiredArgsConstructor
@Transactional
@Slf4j
@Service
public class CallerService {

    private final CustomerService customerService;
    private final RestTemplate restTemplate;

    public void call(Integer age, Double amount, Integer quantity) {
        //第一个本地事务
        Customer customer = new Customer();
        customer.setId(1L);
        customer.setName("lzs");
        customer.setAge(age);
        customerService.edit(customer);
        System.out.println("编辑用户成功，customerId=1");
        //第一个远程调用
        Order order = new Order();
        order.setId(1L);
        order.setAmount(amount);
        restTemplate.put(Constants.URI_ORDER_PUT, order);
        System.out.println("编辑订单成功，orderId=1");
        //第二个远程调用
        Storage storage = new Storage();
        storage.setId(1L);
        storage.setQuantity(quantity);
        restTemplate.put(Constants.URI_STORAGE_PUT, storage);
        System.out.println("编辑库存成功，storageId=1");
    }

}
