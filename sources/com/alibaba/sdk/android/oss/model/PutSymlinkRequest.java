package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class PutSymlinkRequest extends OSSRequest {
    private String bucketName;
    private ObjectMetadata metadata;
    private String objectKey;
    private String targetObjectName;

    public PutSymlinkRequest() {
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

    public String getTargetObjectName() {
        return this.targetObjectName;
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

    public void setTargetObjectName(String r1) {
        this.targetObjectName = r1;
    }
}
