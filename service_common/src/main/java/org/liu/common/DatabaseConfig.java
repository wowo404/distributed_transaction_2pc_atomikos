package org.liu.common;

import com.mysql.cj.jdbc.MysqlXADataSource;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author lzs
 * @Date 2023/9/6 8:54
 **/
@Configuration
public class DatabaseConfig {

    @ConfigurationProperties(prefix = "spring.datasource")
    @Bean
    public HikariDataSource hikariDataSource(DataSourceProperties properties) {
        MysqlXADataSource xaDataSource = new MysqlXADataSource();
        HikariDataSource hikariDataSource = properties.initializeDataSourceBuilder().type(HikariDataSource.class).build();
        hikariDataSource.setDataSource(xaDataSource);
        return hikariDataSource;
    }

}
