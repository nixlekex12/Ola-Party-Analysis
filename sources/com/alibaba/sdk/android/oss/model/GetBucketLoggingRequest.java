package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class GetBucketLoggingRequest extends OSSRequest {
    private String mBucketName;

    public GetBucketLoggingRequest() {
    }

    public String getBucketName() {
        return this.mBucketName;
    }

    public void setBucketName(String r1) {
        this.mBucketName = r1;
    }
}
