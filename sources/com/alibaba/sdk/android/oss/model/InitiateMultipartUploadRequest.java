package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class InitiateMultipartUploadRequest extends OSSRequest {
    private String bucketName;
    public boolean isSequential;
    private ObjectMetadata metadata;
    private String objectKey;

    public InitiateMultipartUploadRequest(String r2, String r3) {
        this(r2, r3, null);
    }

    public InitiateMultipartUploadRequest(String r1, String r2, ObjectMetadata r3) {
        setBucketName(r1);
        setObjectKey(r2);
        setMetadata(r3);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public ObjectMetadata getMetadata() {
        return this.metadata;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setMetadata(ObjectMetadata r1) {
        this.metadata = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }
}
