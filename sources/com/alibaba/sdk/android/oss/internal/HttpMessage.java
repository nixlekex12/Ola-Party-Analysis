package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.common.utils.CaseInsensitiveHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class HttpMessage {
    private InputStream content;
    private long contentLength;
    private Map<String, String> headers;
    private String stringBody;

    HttpMessage() {
        this.headers = new CaseInsensitiveHashMap();
    }

    public void addHeader(String r2, String r3) {
        this.headers.put(r2, r3);
    }

    public void close() throws IOException {
        InputStream r0 = this.content;
        if (r0 == null) goto L6;
        r0.close();
        this.content = null;
        return;
    }

    public InputStream getContent() {
        return this.content;
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public String getStringBody() {
        return this.stringBody;
    }

    public void setContent(InputStream r1) {
        this.content = r1;
    }

    public void setContentLength(long r1) {
        this.contentLength = r1;
    }

    public void setHeaders(Map<String, String> r2) {
        if (this.headers != null) goto L5;
        this.headers = new CaseInsensitiveHashMap();
    L5:
        Map<String, String> r0 = this.headers;
        if (r0 != null) goto L8;
    L10:
        this.headers.putAll(r2);
        return;
    L8:
        if (r0.size() <= 0) goto L10;
        this.headers.clear();
        goto L10
    }

    public void setStringBody(String r1) {
        this.stringBody = r1;
    }
}
