package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;

/* JADX INFO: loaded from: classes.dex */
public class UploadPartRequest extends OSSRequest {
    private String bucketName;
    private String md5Digest;
    private String objectKey;
    private byte[] partContent;
    private int partNumber;
    private OSSProgressCallback<UploadPartRequest> progressCallback;
    private String uploadId;

    public UploadPartRequest() {
    }

    public UploadPartRequest(String r1, String r2, String r3, int r4) {
        this.bucketName = r1;
        this.objectKey = r2;
        this.uploadId = r3;
        this.partNumber = r4;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getMd5Digest() {
        return this.md5Digest;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public byte[] getPartContent() {
        return this.partContent;
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public OSSProgressCallback<UploadPartRequest> getProgressCallback() {
        return this.progressCallback;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setMd5Digest(String r1) {
        this.md5Digest = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }

    public void setPartContent(byte[] r1) {
        this.partContent = r1;
    }

    public void setPartNumber(int r1) {
        this.partNumber = r1;
    }

    public void setProgressCallback(OSSProgressCallback<UploadPartRequest> r1) {
        this.progressCallback = r1;
    }

    public void setUploadId(String r1) {
        this.uploadId = r1;
    }
}
