package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class GetObjectRequest extends OSSRequest {
    private String bucketName;
    private String objectKey;
    private OSSProgressCallback progressListener;
    private Range range;
    private Map<String, String> requestHeaders;
    private String xOssProcess;

    public GetObjectRequest(String r1, String r2) {
        setBucketName(r1);
        setObjectKey(r2);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public OSSProgressCallback getProgressListener() {
        return this.progressListener;
    }

    public Range getRange() {
        return this.range;
    }

    public Map<String, String> getRequestHeaders() {
        return this.requestHeaders;
    }

    public String getxOssProcess() {
        return this.xOssProcess;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }

    public void setProgressListener(OSSProgressCallback<GetObjectRequest> r1) {
        this.progressListener = r1;
    }

    public void setRange(Range r1) {
        this.range = r1;
    }

    public void setRequestHeaders(Map<String, String> r1) {
        this.requestHeaders = r1;
    }

    public void setxOssProcess(String r1) {
        this.xOssProcess = r1;
    }
}
