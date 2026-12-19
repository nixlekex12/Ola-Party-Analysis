package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class GetBucketACLRequest extends OSSRequest {
    private String bucketName;

    public GetBucketACLRequest(String r1) {
        setBucketName(r1);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }
}
