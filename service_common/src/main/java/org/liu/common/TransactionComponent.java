package org.liu.common;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * @Author lzs
 * @Date 2023/9/2 15:02
 **/
@RequiredArgsConstructor
@Component
public class TransactionComponent {

    private final TransactionTemplate transactionTemplate;

    public TransactionStatus begin() {
        DefaultTransactionDefinition definition = new DefaultTransactionDefinition();

        PlatformTransactionManager transactionManager = transactionTemplate.getTransactionManager();
        if (null == transactionManager) {
            throw new RuntimeException("获取事务管理器失败");
        }
        return transactionManager.getTransaction(definition);
    }

    public void commit(TransactionStatus transactionStatus) {
        PlatformTransactionManager transactionManager = transactionTemplate.getTransactionManager();
        if (null == transactionManager) {
            throw new RuntimeException("获取事务管理器失败");
        }
        transactionManager.commit(transactionStatus);
    }

    public void rollback(TransactionStatus transactionStatus) {
        PlatformTransactionManager transactionManager = transactionTemplate.getTransactionManager();
        if (null == transactionManager) {
            throw new RuntimeException("获取事务管理器失败");
        }
        transactionManager.rollback(transactionStatus);
    }

}
