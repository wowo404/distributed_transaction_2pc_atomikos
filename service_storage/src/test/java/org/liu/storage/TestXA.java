package org.liu.storage;

import com.mysql.cj.jdbc.MysqlXADataSource;
import com.mysql.cj.jdbc.MysqlXid;
import org.junit.jupiter.api.Test;

import javax.sql.XAConnection;
import javax.transaction.xa.XAException;
import javax.transaction.xa.XAResource;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * @Author lzs
 * @Date 2023/9/5 17:11
 **/
public class TestXA {

    public MysqlXADataSource xaDataSource(String url, String uname, String pwd) {
        MysqlXADataSource xa = new MysqlXADataSource();
        xa.setUrl(url);
        xa.setUser(uname);
        xa.setPassword(pwd);
        return xa;
    }

    @Test
    public void testXA() {
        MysqlXADataSource testXA = xaDataSource("jdbc:mysql://localhost:3306/2pc_order", "root", "123456");
        MysqlXADataSource trainingXA = xaDataSource("jdbc:mysql://localhost:3306/2pc_storage", "root", "123456");
        try {
            //获取每个分支事务的连接
            XAConnection test = testXA.getXAConnection();
            XAResource testXAResource = test.getXAResource();
            Connection testConn = test.getConnection();
            Statement testStatement = testConn.createStatement();

            XAConnection train = trainingXA.getXAConnection();
            XAResource trainXAResource = train.getXAResource();
            Connection trainConn = train.getConnection();
            Statement trainStatement = trainConn.createStatement();

            //生成每个分支事务对应的XID
            MysqlXid testXid = new MysqlXid("test".getBytes(StandardCharsets.UTF_8), "testDB".getBytes(StandardCharsets.UTF_8), 1);
            MysqlXid trainXid = new MysqlXid("test".getBytes(StandardCharsets.UTF_8), "trainDB".getBytes(StandardCharsets.UTF_8), 1);

            //事务分支1关联分支事务sql语句
            testXAResource.start(testXid, XAResource.TMNOFLAGS);
            testStatement.execute("UPDATE t_order SET amount=2 WHERE id=1");
            testXAResource.end(testXid, XAResource.TMSUCCESS);

            //事务分支2关联分支事务sql语句
            trainXAResource.start(trainXid, XAResource.TMNOFLAGS);
            trainStatement.execute("UPDATE t_storage SET quantity=2 WHERE id=1");
            trainXAResource.end(trainXid, XAResource.TMSUCCESS);

            //两阶段提交协议第一阶段
            int testRes = testXAResource.prepare(testXid);
            int trainRes = trainXAResource.prepare(trainXid);

            //两阶段提交协议第二阶段
            if (XAResource.XA_OK == testRes && XAResource.XA_OK == trainRes) {
                //存储引擎级别事务提交
                testXAResource.commit(testXid, false);
                trainXAResource.commit(trainXid, false);
            } else {
                testXAResource.rollback(testXid);
                trainXAResource.rollback(trainXid);
            }
        } catch (SQLException | XAException e) {
            e.printStackTrace();
        }
    }
}
