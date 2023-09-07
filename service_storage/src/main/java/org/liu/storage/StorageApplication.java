package org.liu.storage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;

/**
 * @Author lzs
 * @Date 2023/9/2 16:52
 **/
@ComponentScan(basePackages = {"org.liu"})
@EntityScan(basePackages = {"org.liu"})
@SpringBootApplication
public class StorageApplication {
    public static void main(String[] args) {
        SpringApplication.run(StorageApplication.class, args);
    }
}
