package com.tushar.prmclient.api;

public interface ApiClient {

    <T> T get(String path, Class<T> responseType);

    <T> T post(String path, Object body, Class<T> responseType);

    <T> T put(String path, Object body, Class<T> responseType);

    void delete(String path);
}
