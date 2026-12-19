package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class RestoreObjectRequest extends OSSRequest {
    private String bucketName;
    private String objectKey;

    public RestoreObjectRequest() {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }
}
