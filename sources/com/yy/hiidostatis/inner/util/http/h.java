package com.yy.hiidostatis.inner.util.http;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public class h {
    public static SSLSocketFactory a() {
        SSLContext r0 = SSLContext.getInstance("SSL");     // Catch: Exception -> L4
        r0.init(null, null, null);     // Catch: Exception -> L4
        return r0.getSocketFactory();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
