package com.alibaba.sdk.android.oss.model;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class MultipartUpload {
    private Date initiated;
    private String key;
    private String storageClass;
    private String uploadId;

    public MultipartUpload() {
    }

    public Date getInitiated() {
        return this.initiated;
    }

    public String getKey() {
        return this.key;
    }

    public String getStorageClass() {
        return this.storageClass;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setInitiated(Date r1) {
        this.initiated = r1;
    }

    public void setKey(String r1) {
        this.key = r1;
    }

    public void setStorageClass(String r1) {
        this.storageClass = r1;
    }

    public void setUploadId(String r1) {
        this.uploadId = r1;
    }
}
