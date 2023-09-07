package org.liu.common;

/**
 * @Author lzs
 * @Date 2023/9/2 10:46
 **/
public interface Constants {
    String SERVICE_ORDER = "http://localhost:8012";
    String SERVICE_STORAGE = "http://localhost:8013";

    String HEADER_EXECUTION_ID = "execution-id";

    String URI_ORDER_RECEIVE_GET = SERVICE_ORDER + "/receive/{}/{}";
    String URI_STORAGE_RECEIVE_GET = SERVICE_STORAGE + "/receive/{}/{}";

    String URI_ORDER_POST = SERVICE_ORDER + "/order";
    String URI_ORDER_PUT = SERVICE_ORDER + "/order";
    String URI_STORAGE_POST = SERVICE_STORAGE + "/storage";
    String URI_STORAGE_PUT = SERVICE_STORAGE + "/storage";
}