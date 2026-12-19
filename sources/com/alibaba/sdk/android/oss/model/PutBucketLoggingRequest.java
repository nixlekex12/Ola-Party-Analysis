package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class PutBucketLoggingRequest extends OSSRequest {
    private String mBucketName;
    private String mTargetBucketName;
    private String mTargetPrefix;

    public PutBucketLoggingRequest() {
    }

    public String getBucketName() {
        return this.mBucketName;
    }

    public String getTargetBucketName() {
        return this.mTargetBucketName;
    }

    public String getTargetPrefix() {
        return this.mTargetPrefix;
    }

    public void setBucketName(String r1) {
        this.mBucketName = r1;
    }

    public void setTargetBucketName(String r1) {
        this.mTargetBucketName = r1;
    }

    public void setTargetPrefix(String r1) {
        this.mTargetPrefix = r1;
    }
}
