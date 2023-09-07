package org.liu.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.thavam.util.concurrent.blockingMap.BlockingHashMap;
import org.thavam.util.concurrent.blockingMap.BlockingMap;

import java.util.concurrent.TimeUnit;

/**
 * @Author lzs
 * @Date 2023/9/2 14:42
 **/
@Slf4j
@Service
public class ReceiveService {

    private final BlockingMap<String, Boolean> executionStatus = new BlockingHashMap<>();

    public Boolean getByExecutionId(String executionId) {
        try {
            return executionStatus.take(executionId, 10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            log.error("等待获取事务反馈超时", e);
            throw new RuntimeException("等待获取事务反馈超时");
        }
    }

    public void receive(String executionId, Boolean status) {
        executionStatus.put(executionId, status);
    }
}
