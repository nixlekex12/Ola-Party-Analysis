package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class ListPartsRequest extends OSSRequest {
    private String bucketName;
    private Integer maxParts;
    private String objectKey;
    private Integer partNumberMarker;
    private String uploadId;

    public ListPartsRequest(String r1, String r2, String r3) {
        setBucketName(r1);
        setObjectKey(r2);
        setUploadId(r3);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public Integer getMaxParts() {
        return this.maxParts;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public Integer getPartNumberMarker() {
        return this.partNumberMarker;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setMaxParts(int r1) {
        this.maxParts = Integer.valueOf(r1);
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }

    public void setPartNumberMarker(Integer r1) {
        this.partNumberMarker = r1;
    }

    public void setUploadId(String r1) {
        this.uploadId = r1;
    }
}
