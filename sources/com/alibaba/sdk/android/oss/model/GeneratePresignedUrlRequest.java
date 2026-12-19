package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.common.HttpMethod;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class GeneratePresignedUrlRequest {
    private String bucketName;
    private String contentMD5;
    private String contentType;
    private long expiration;
    private String key;
    private HttpMethod method;
    private String process;
    private Map<String, String> queryParam;

    public GeneratePresignedUrlRequest(String r3, String r4) {
        this(r3, r4, 3600);
    }

    public GeneratePresignedUrlRequest(String r7, String r8, long r9) {
        this(r7, r8, 3600, HttpMethod.GET);
    }

    public GeneratePresignedUrlRequest(String r2, String r3, long r4, HttpMethod r6) {
        this.queryParam = new HashMap();
        this.bucketName = r2;
        this.key = r3;
        this.expiration = r4;
        this.method = r6;
    }

    public void addQueryParameter(String r2, String r3) {
        this.queryParam.put(r2, r3);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getContentMD5() {
        return this.contentMD5;
    }

    public String getContentType() {
        return this.contentType;
    }

    public long getExpiration() {
        return this.expiration;
    }

    public String getKey() {
        return this.key;
    }

    public HttpMethod getMethod() {
        return this.method;
    }

    public String getProcess() {
        return this.process;
    }

    public Map<String, String> getQueryParameter() {
        return this.queryParam;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setContentMD5(String r1) {
        this.contentMD5 = r1;
    }

    public void setContentType(String r1) {
        this.contentType = r1;
    }

    public void setExpiration(long r1) {
        this.expiration = r1;
    }

    public void setKey(String r1) {
        this.key = r1;
    }

    public void setMethod(HttpMethod r2) {
        if (r2 != HttpMethod.GET) goto L5;
    L9:
        this.method = r2;
        return;
    L5:
        if (r2 == HttpMethod.PUT) goto L9;
        throw new IllegalArgumentException("Only GET or PUT is supported!");
    }

    public void setProcess(String r1) {
        this.process = r1;
    }

    public void setQueryParameter(Map<String, String> r2) {
        if (r2 == null) goto L11;
        Map<String, String> r0 = this.queryParam;
        if (r0 != null) goto L6;
    L8:
        this.queryParam.putAll(r2);
        return;
    L6:
        if (r0.size() <= 0) goto L8;
        this.queryParam.clear();
        goto L8
    L11:
        throw new NullPointerException("The argument 'queryParameter' is null.");
    }
}
