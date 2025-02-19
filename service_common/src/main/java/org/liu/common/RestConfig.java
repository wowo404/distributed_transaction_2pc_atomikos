package org.liu.common;

import com.atomikos.remoting.spring.rest.TransactionAwareRestClientInterceptor;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestConfig {

    @Bean
    public TransactionAwareRestClientInterceptor transactionAwareRestClientInterceptor() {
        return new TransactionAwareRestClientInterceptor();
    }

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder restTemplateBuilder,
                                     TransactionAwareRestClientInterceptor transactionAwareRestClientInterceptor) {
        return restTemplateBuilder.additionalInterceptors(transactionAwareRestClientInterceptor).build();
    }

}
