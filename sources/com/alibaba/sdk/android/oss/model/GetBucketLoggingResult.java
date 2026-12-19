package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class GetBucketLoggingResult extends OSSResult {
    private boolean mLoggingEnabled;
    private String mTargetBucketName;
    private String mTargetPrefix;

    public GetBucketLoggingResult() {
    }

    public String getTargetBucketName() {
        return this.mTargetBucketName;
    }

    public String getTargetPrefix() {
        return this.mTargetPrefix;
    }

    public boolean loggingEnabled() {
        return this.mLoggingEnabled;
    }

    public void setLoggingEnabled(boolean r1) {
        this.mLoggingEnabled = r1;
    }

    public void setTargetBucketName(String r1) {
        this.mTargetBucketName = r1;
    }

    public void setTargetPrefix(String r1) {
        this.mTargetPrefix = r1;
    }
}
