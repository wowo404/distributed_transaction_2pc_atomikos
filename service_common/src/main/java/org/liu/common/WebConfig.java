package org.liu.common;

import com.atomikos.remoting.spring.rest.TransactionAwareRestContainerFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;

//@Configuration
public class WebConfig {

    /**
     * 此filter无效，无法往响应头中加入Atomikos-Extent，断点也无法进入terminateImportedTransaction方法
     */
//    @Bean
    public TransactionAwareRestContainerFilter transactionAwareRestContainerFilter() {
        return new TransactionAwareRestContainerFilter();
    }

    /**
     * 这种方式也无效，结论：atomikos提供的TransactionAwareRestContainerFilter就是无效的
     */
//    @Bean
    public FilterRegistrationBean<TransactionAwareRestContainerFilter> filterFilterRegistrationBean() {
        FilterRegistrationBean<TransactionAwareRestContainerFilter> filter = new FilterRegistrationBean<>(new TransactionAwareRestContainerFilter());
        filter.addUrlPatterns("/*");
        return filter;
    }

}
