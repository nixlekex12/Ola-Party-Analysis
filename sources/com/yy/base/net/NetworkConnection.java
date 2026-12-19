package com.yy.base.net;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface NetworkConnection {

    public @interface NetworkConnectionType {
    }

    public interface a {
        void cancel();

        long getContentLength() throws IOException;

        InputStream getInputStream() throws IOException;

        int getResponseCode() throws IOException;

        String getResponseHeaderField(String r1);

        Map<String, List<String>> getResponseHeaderFields();
    }

    public interface b {
        NetworkConnection create(String r1) throws IOException;
    }

    void addHeader(String r1, String r2);

    void cancel();

    a execute() throws IOException;

    String host();

    String networkLibType();

    void release();

    boolean setRequestMethod(String r1) throws ProtocolException;

    void tag(Object r1);
}
