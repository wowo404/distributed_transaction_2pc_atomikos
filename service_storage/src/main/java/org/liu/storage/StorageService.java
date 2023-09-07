package org.liu.storage;

import lombok.RequiredArgsConstructor;
import org.liu.common.ReceiveService;
import org.liu.common.Storage;
import org.liu.common.TransactionComponent;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @Author lzs
 * @Date 2023/9/2 9:30
 **/
@RequiredArgsConstructor
@Service
public class StorageService {

    private final StorageRepository storageRepository;
    private final ReceiveService receiveService;
    private final TransactionComponent transactionComponent;
    private static final ExecutorService executorService = Executors.newFixedThreadPool(10);

    public void save(Storage storage, String executionId) {
        TransactionStatus transactionStatus = transactionComponent.begin();
        storageRepository.save(storage);
        executorService.execute(() -> {
            if (receiveService.getByExecutionId(executionId)) {
                transactionComponent.commit(transactionStatus);
            } else {
                transactionComponent.rollback(transactionStatus);
            }
        });
    }

    public void edit(Storage storage, String executionId) {
        TransactionStatus transactionStatus = transactionComponent.begin();
        storageRepository.save(storage);
        if (storage.getQuantity() == 8) {
            throw new RuntimeException("存储服务编辑失败");
        }
        executorService.execute(() -> {
            if (receiveService.getByExecutionId(executionId)) {
                transactionComponent.commit(transactionStatus);
            } else {
                transactionComponent.rollback(transactionStatus);
            }
        });
    }
}
