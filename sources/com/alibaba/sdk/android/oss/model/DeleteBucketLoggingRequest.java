package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class DeleteBucketLoggingRequest extends OSSRequest {
    private String mBucketName;

    public DeleteBucketLoggingRequest() {
    }

    public String getBucketName() {
        return this.mBucketName;
    }

    public void setBucketName(String r1) {
        this.mBucketName = r1;
    }
}
