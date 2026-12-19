package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.CaseInsensitiveHashMap;
import com.alibaba.sdk.android.oss.model.OSSResult;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.ParameterizedType;
import java.math.BigInteger;
import java.util.zip.CheckedInputStream;
import okhttp3.Headers;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractResponseParser<T extends OSSResult> implements ResponseParser {
    public AbstractResponseParser() {
    }

    private CaseInsensitiveHashMap<String, String> parseResponseHeader(Response r5) {
        CaseInsensitiveHashMap<String, String> r0 = new CaseInsensitiveHashMap();
        Headers r6 = r5.headers();
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L6;
        r0.put(r6.name(r1), r6.value(r1));
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    public static void safeCloseResponse(ResponseMessage r0) {
        r0.close();     // Catch: Exception -> L4
        return;
    }

    public boolean needCloseResponse() {
        return true;
    }

    @Override // com.alibaba.sdk.android.oss.internal.ResponseParser
    public T parse(ResponseMessage r4) throws IOException {
        T r0 = (T) ((Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0]).newInstance();     // Catch: Throwable -> L9 Exception -> L11
        if (r0 == null) goto L6;
        r0.setRequestId((String) r4.getHeaders().get("x-oss-request-id"));     // Catch: Throwable -> L9 Exception -> L11
        r0.setStatusCode(r4.getStatusCode());     // Catch: Throwable -> L9 Exception -> L11
        r0.setResponseHeader(parseResponseHeader(r4.getResponse()));     // Catch: Throwable -> L9 Exception -> L11
        setCRC(r0, r4);     // Catch: Throwable -> L9 Exception -> L11
        r0 = (T) parseData(r4, r0);
    L6:
        if (needCloseResponse() == false) goto L8;
        safeCloseResponse(r4);
    L8:
        return r0;
    L11:
        e = move-exception;
        IOException r1 = new IOException(e.getMessage(), e);     // Catch: Throwable -> L9
        e.printStackTrace();     // Catch: Throwable -> L9
        OSSLog.logThrowable2Local(e);     // Catch: Throwable -> L9
        throw r1;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        if (needCloseResponse() == false) goto L17;
        safeCloseResponse(r4);
    L17:
        throw th;
    }

    abstract T parseData(ResponseMessage r1, T r2) throws Exception;

    public <Result extends OSSResult> void setCRC(Result r3, ResponseMessage r4) {
        InputStream r0 = r4.getRequest().getContent();
        if (r0 != null) goto L5;
    L7:
        String r5 = (String) r4.getHeaders().get("x-oss-hash-crc64ecma");
        if (r5 == null) goto L11;
        r3.setServerCRC(Long.valueOf(new BigInteger(r5).longValue()));
        return;
    L11:
        return;
    L5:
        if ((r0 instanceof CheckedInputStream) == false) goto L7;
        r3.setClientCRC(Long.valueOf(((CheckedInputStream) r0).getChecksum().getValue()));
        goto L7
    }
}
