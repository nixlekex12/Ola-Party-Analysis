package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class DeleteBucketRequest extends OSSRequest {
    private String bucketName;

    public DeleteBucketRequest(String r1) {
        setBucketName(r1);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }
}
