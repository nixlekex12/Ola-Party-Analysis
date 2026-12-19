package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class CreateBucketRequest extends OSSRequest {
    private CannedAccessControlList bucketACL;
    private String bucketName;
    private StorageClass bucketStorageClass;
    private String locationConstraint;

    public CreateBucketRequest(String r2) {
        this.bucketStorageClass = StorageClass.Standard;
        setBucketName(r2);
    }

    public CannedAccessControlList getBucketACL() {
        return this.bucketACL;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public StorageClass getBucketStorageClass() {
        return this.bucketStorageClass;
    }

    @Deprecated
    public String getLocationConstraint() {
        return this.locationConstraint;
    }

    public void setBucketACL(CannedAccessControlList r1) {
        this.bucketACL = r1;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setBucketStorageClass(StorageClass r1) {
        this.bucketStorageClass = r1;
    }

    @Deprecated
    public void setLocationConstraint(String r1) {
        this.locationConstraint = r1;
    }
}
