package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;

/* JADX INFO: loaded from: classes.dex */
public class AppendObjectRequest extends OSSRequest {
    private String bucketName;
    private Long initCRC64;
    private ObjectMetadata metadata;
    private String objectKey;
    private long position;
    private OSSProgressCallback<AppendObjectRequest> progressCallback;
    private byte[] uploadData;
    private String uploadFilePath;

    public AppendObjectRequest(String r2, String r3, String r4) {
        this(r2, r3, r4, null);
    }

    public AppendObjectRequest(String r1, String r2, String r3, ObjectMetadata r4) {
        setBucketName(r1);
        setObjectKey(r2);
        setUploadFilePath(r3);
        setMetadata(r4);
    }

    public AppendObjectRequest(String r2, String r3, byte[] r4) {
        this(r2, r3, r4, null);
    }

    public AppendObjectRequest(String r1, String r2, byte[] r3, ObjectMetadata r4) {
        setBucketName(r1);
        setObjectKey(r2);
        setUploadData(r3);
        setMetadata(r4);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public Long getInitCRC64() {
        return this.initCRC64;
    }

    public ObjectMetadata getMetadata() {
        return this.metadata;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public long getPosition() {
        return this.position;
    }

    public OSSProgressCallback<AppendObjectRequest> getProgressCallback() {
        return this.progressCallback;
    }

    public byte[] getUploadData() {
        return this.uploadData;
    }

    public String getUploadFilePath() {
        return this.uploadFilePath;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setInitCRC64(Long r1) {
        this.initCRC64 = r1;
    }

    public void setMetadata(ObjectMetadata r1) {
        this.metadata = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }

    public void setPosition(long r1) {
        this.position = r1;
    }

    public void setProgressCallback(OSSProgressCallback<AppendObjectRequest> r1) {
        this.progressCallback = r1;
    }

    public void setUploadData(byte[] r1) {
        this.uploadData = r1;
    }

    public void setUploadFilePath(String r1) {
        this.uploadFilePath = r1;
    }
}
