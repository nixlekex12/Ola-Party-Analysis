package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CompleteMultipartUploadRequest extends OSSRequest {
    private String bucketName;
    private Map<String, String> callbackParam;
    private Map<String, String> callbackVars;
    private ObjectMetadata metadata;
    private String objectKey;
    private List<PartETag> partETags;
    private String uploadId;

    public CompleteMultipartUploadRequest(String r2, String r3, String r4, List<PartETag> r5) {
        this.partETags = new ArrayList();
        setBucketName(r2);
        setObjectKey(r3);
        setUploadId(r4);
        setPartETags(r5);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public Map<String, String> getCallbackParam() {
        return this.callbackParam;
    }

    public Map<String, String> getCallbackVars() {
        return this.callbackVars;
    }

    public ObjectMetadata getMetadata() {
        return this.metadata;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public List<PartETag> getPartETags() {
        return this.partETags;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setCallbackParam(Map<String, String> r1) {
        this.callbackParam = r1;
    }

    public void setCallbackVars(Map<String, String> r1) {
        this.callbackVars = r1;
    }

    public void setMetadata(ObjectMetadata r1) {
        this.metadata = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }

    public void setPartETags(List<PartETag> r1) {
        this.partETags = r1;
    }

    public void setUploadId(String r1) {
        this.uploadId = r1;
    }
}
