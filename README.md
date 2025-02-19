# 分布式事务atomikos

```text
这文档写的跟陀屎一样，毫无组织性，无处不在的提醒开发者要使用收费版，关于微服务下的分布式事务，文档约等于没有
https://www.atomikos.com/Documentation/WebHome
https://github.com/atomikos/transactions-essentials
此文档写的稍微好些，涉及到了微服务：https://mazhen.tech/p/atomikos%E5%9C%A8%E5%BE%AE%E6%9C%8D%E5%8A%A1%E5%9C%BA%E6%99%AF%E4%B8%8B%E7%9A%84%E4%BD%BF%E7%94%A8/
```

# 概念

1. 极限事务处理（extreme transaction processing，XTP）
2. 面向服务架构（SOA）
3. 复杂事件处理（complex event processing，CEP）

# 要点

1. 版本5.x和版本4.x的引入包不同：https://www.atomikos.com/Documentation/SpringBootIntegration

# 踩坑记录

1. 调用接口后，entrance服务不报错，order和storage服务报错

   ```text
   MysqlXAException: XAER_INVAL: Invalid arguments (or unsupported command)
   ResourceException: resume for XID 192.168.162.50.tm0000100012192.168.162.50.tm1 raised -5: invalid arguments were given for the XA operation
   ```
   ```text
   解决方案为：https://www.atomikos.com/Documentation/KnownProblems#ActiveMQ_error:_34Transaction_39XID:..._39_has_not_been_started_34
   此链接中的‘MySQL does not support TMJOIN’描述了此问题，两个配置均在配置文件中配置
   ```
2. 问题1解决后再次调用接口，storage服务触发异常代码，order服务不回滚

   ```text
   此处暂停思考下，截止目前为止，无论entrance服务，还是order服务和storage服务，没有做任何的自定义的关于事务的配置，
   各自的service方法中也只使用了@Transactional注解，那么问题来了，atomikos如何知道order服务和storage服务与entrance服务是在同一个事务下呢？
   所以，还是缺少了什么配置
   此文档提供了答案：https://www.atomikos.com/Blog/TransactionalRESTMicroservicesWithAtomikos
   ```
   ```text
   fuck，只有商业版本才支持微服务的分布式事务，而且atomikos提供的文档中没有介绍如何集成springboot
   再次测试及搜索了更多的资料，最终找到了答案，免费版也支持微服务的分布式事务，需要单独引入transactions-remoting和jersey
   ```
3. 关于springboot集成atomikos5.x以上版本的坑

   | atomikos版本 | springboot版本  |                启动器                |                                           说明                                           |
               |:----------:|:-------------:|:---------------------------------:|:--------------------------------------------------------------------------------------:|
   |   4.0.6    |    2.7.18     | spring-boot-starter-jta-atomikos  |                                    springboot提供的启动器                                    |
   |     -      |       -       |                 -                 |                *springboot和atomikos都没有提供4.0.6到5.0.9之间的版本的启动器，需要自己手动引入*                 |
   |   5.0.9    | 2.3.4.RELEASE | transactions-spring-boot-starter  | <ul><li>atomikos提供的启动器，此jar包在google中可以搜索到，在mvnrepository中无法搜索到</li><li>下方第4点</li></ul> |
   |   6.0.0    |     3.0.1     | transactions-spring-boot3-starter |                                     atomikos提供的启动器                                     |
4. 5.0.9版本的启动器有个巨大的坑：此启动器匹配的springboot版本为2.3.4.RELEASE，2.3.4.RELEASE版本的spring-boot-starter-parent对atomikos进行了依赖管理，
   在spring-boot-dependencies中配置的atomikos.version为4.0.6，所以会出现项目中依赖版本为5.0.9，但有几个atomikos的包的版本却是4.0.6
5. 上述巨坑的解决方案：配置properties覆盖atomikos.version为5.0.9
6. 更换为atomikos为5.x版本后，因为starter是atomikos提供的，关于atomikos的properties配置没有spring.jta前缀
7. 巨坑1：无论是springboot还是atomikos提供的启动器，都没有包含transactions-remoting，只有transactions-remoting这个包才能跨微服务使用分布式事务，
   还必须引入jersey，各微服务执行完事务后，atomikos调用AtomikosRestPort中定义的rest接口告诉各微服务分布式事务的结果
8. 巨坑2：transactions-remoting依赖javax.ws.rs-api，AtomikosRestPort使用到了此包，但依赖没有传递，因为配置的scope为provided
9. 要使用transactions-remoting，还必须配置com.atomikos.icatch.rest_port_url，容器中必须有AtomikosRestPort实例，该实例会暴露web接口，
   详见：https://www.atomikos.com/Documentation/ConfiguringRemoting
10. 巨坑3：transactions-remoting包中的TransactionAwareRestContainerFilter无效，HttpServletResponseWrapper没有生效
11. 巨坑4：上述坑都解决后，报执行事务timeout，配置atomikos.properties.default-jta-timeout=30000ms后解决
12. 注意配置spring.jersey.application-path和jta.properties中的rest_port_url的配置要一致
