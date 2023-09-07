package org.liu.entrance.service;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.liu.common.Constants;
import org.liu.common.Order;
import org.liu.common.Storage;
import org.springframework.stereotype.Service;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @Author lzs
 * @Date 2023/9/2 9:27
 **/
@Slf4j
@Service
public class CallerService {

    public void call(Integer quantity) {
        CountDownLatch countDownLatch = new CountDownLatch(2);
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        AtomicBoolean status = new AtomicBoolean(false);
        String uuid = IdUtil.simpleUUID();
        try {
            executorService.execute(() -> {
                try {
                    Order order = new Order();
                    order.setId(1L);
                    order.setAmount(100.0);
                    HttpResponse response = HttpRequest.put(Constants.URI_ORDER_PUT).header(Constants.HEADER_EXECUTION_ID, uuid).body(JSONUtil.toJsonStr(order)).execute();
                    if (response.isOk()) {
                        System.out.println(response.body());
                        status.set(true);
                    }
                } catch (Exception e) {
                    log.error("请求错误", e);
                } finally {
                    countDownLatch.countDown();
                }
            });
            executorService.execute(() -> {
                try {
                    Storage storage = new Storage();
                    storage.setId(1L);
                    storage.setQuantity(quantity);
                    HttpResponse response = HttpRequest.put(Constants.URI_STORAGE_PUT).header(Constants.HEADER_EXECUTION_ID, uuid).body(JSONUtil.toJsonStr(storage)).execute();
                    if (response.isOk()) {
                        System.out.println(response.body());
                        status.set(true);
                    }
                } catch (Exception e) {
                    log.error("请求错误", e);
                } finally {
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
        } catch (InterruptedException e) {
            log.error("分布式事务计数器异常", e);
        } finally {
            HttpRequest.get(StrUtil.format(Constants.URI_ORDER_RECEIVE_GET, uuid, status.get())).executeAsync();
            HttpRequest.get(StrUtil.format(Constants.URI_STORAGE_RECEIVE_GET, uuid, status.get())).executeAsync();
        }
    }

}
