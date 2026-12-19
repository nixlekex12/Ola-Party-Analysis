package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public class ProgressTouchableRequestBody<T extends OSSRequest> extends RequestBody {
    private OSSProgressCallback callback;
    private long contentLength;
    private String contentType;
    private InputStream inputStream;
    private T request;

    public ProgressTouchableRequestBody(InputStream r1, long r2, String r4, ExecutionContext r5) {
        this.inputStream = r1;
        this.contentType = r4;
        this.contentLength = r2;
        this.callback = r5.getProgressCallback();
        this.request = (T) r5.getRequest();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.contentLength;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return MediaType.parse(this.contentType);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink r18) throws IOException {
        Source r1 = Okio.source(this.inputStream);
        long r4 = 0;
    L3:
        long r6 = this.contentLength;
        if (r4 >= r6) goto L13;
        long r7 = r1.read(r18.buffer(), Math.min(r6 - r4, 2048));
        if (r7 == (-1)) goto L13;
        r4 = r4 + r7;
        r18.flush();
        OSSProgressCallback r11 = this.callback;
        if (r11 == null) goto L3;
        if (r4 == 0) goto L3;
        r11.onProgress(this.request, r4, this.contentLength);
    L13:
        if (r1 == null) goto L24;
        r1.close();
        return;
    }
}
