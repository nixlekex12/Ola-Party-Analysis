package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class InitiateMultipartUploadResult extends OSSResult {
    private String bucketName;
    private String objectKey;
    private String uploadId;

    public InitiateMultipartUploadResult() {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }

    public void setUploadId(String r1) {
        this.uploadId = r1;
    }
}
