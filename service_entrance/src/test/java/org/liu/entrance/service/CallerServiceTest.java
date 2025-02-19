package org.liu.entrance.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CallerServiceTest {

    @Autowired
    private CallerService callerService;

    @Test
    void call() {
        callerService.call(18, 4.4, 5);
    }
}