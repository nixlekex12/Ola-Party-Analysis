package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class AbortMultipartUploadRequest extends OSSRequest {
    private String bucketName;
    private String objectKey;
    private String uploadId;

    public AbortMultipartUploadRequest(String r1, String r2, String r3) {
        setBucketName(r1);
        setObjectKey(r2);
        setUploadId(r3);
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
