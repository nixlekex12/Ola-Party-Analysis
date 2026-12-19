package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class CompleteMultipartUploadResult extends OSSResult {
    private String bucketName;
    private String eTag;
    private String location;
    private String objectKey;
    private String serverCallbackReturnBody;

    public CompleteMultipartUploadResult() {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getETag() {
        return this.eTag;
    }

    public String getLocation() {
        return this.location;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public String getServerCallbackReturnBody() {
        return this.serverCallbackReturnBody;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setETag(String r1) {
        this.eTag = r1;
    }

    public void setLocation(String r1) {
        this.location = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }

    public void setServerCallbackReturnBody(String r1) {
        this.serverCallbackReturnBody = r1;
    }
}
