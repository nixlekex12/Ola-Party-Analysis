package com.tradplus.ads.common;

import com.tradplus.ads.common.util.ResponseHeader;
import com.tradplus.ads.common.util.Streams;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadResponse {
    private byte[] mBytes;
    private final long mContentLength;
    private final Header[] mHeaders;
    private final int mStatusCode;

    public DownloadResponse(HttpResponse r5) {
        this.mBytes = new byte[0];
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        BufferedInputStream r1 = null;
        HttpEntity r2 = r5.getEntity();     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        BufferedInputStream r3 = new BufferedInputStream(r2.getContent());     // Catch: Throwable -> L12
        Streams.copyContent(r3, r0);     // Catch: Throwable -> L8
        this.mBytes = r0.toByteArray();     // Catch: Throwable -> L8
        r1 = r3;
    L8:
        th = th;
        r1 = r3;
    L13:
        Streams.closeStream(r1);
        Streams.closeStream(r0);
        throw th;
    L10:
        Streams.closeStream(r1);
        Streams.closeStream(r0);
        this.mStatusCode = r5.getStatusLine().getStatusCode();
        this.mContentLength = this.mBytes.length;
        this.mHeaders = r5.getAllHeaders();
        return;
    L12:
        th = th;
        goto L13
    }

    public byte[] getByteArray() {
        return this.mBytes;
    }

    public long getContentLength() {
        return this.mContentLength;
    }

    public String getFirstHeader(ResponseHeader r7) {
        Header[] r0 = this.mHeaders;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        Header r3 = r0[r2];
        if (r3.getName().equalsIgnoreCase(r7.getKey()) == true) goto L7;
        r2 = r2 + 1;
        goto L3
    L7:
        return r3.getValue();
    L9:
        return null;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }
}
