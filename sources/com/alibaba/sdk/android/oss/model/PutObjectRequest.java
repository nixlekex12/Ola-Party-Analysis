package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.callback.OSSRetryCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class PutObjectRequest extends OSSRequest {
    private String bucketName;
    private Map<String, String> callbackParam;
    private Map<String, String> callbackVars;
    private ObjectMetadata metadata;
    private String objectKey;
    private OSSProgressCallback<PutObjectRequest> progressCallback;
    private OSSRetryCallback retryCallback;
    private byte[] uploadData;
    private String uploadFilePath;

    public PutObjectRequest(String r2, String r3, String r4) {
        this(r2, r3, r4, null);
    }

    public PutObjectRequest(String r1, String r2, String r3, ObjectMetadata r4) {
        setBucketName(r1);
        setObjectKey(r2);
        setUploadFilePath(r3);
        setMetadata(r4);
    }

    public PutObjectRequest(String r2, String r3, byte[] r4) {
        this(r2, r3, r4, null);
    }

    public PutObjectRequest(String r1, String r2, byte[] r3, ObjectMetadata r4) {
        setBucketName(r1);
        setObjectKey(r2);
        setUploadData(r3);
        setMetadata(r4);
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

    public OSSProgressCallback<PutObjectRequest> getProgressCallback() {
        return this.progressCallback;
    }

    public OSSRetryCallback getRetryCallback() {
        return this.retryCallback;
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

    public void setProgressCallback(OSSProgressCallback<PutObjectRequest> r1) {
        this.progressCallback = r1;
    }

    public void setRetryCallback(OSSRetryCallback r1) {
        this.retryCallback = r1;
    }

    public void setUploadData(byte[] r1) {
        this.uploadData = r1;
    }

    public void setUploadFilePath(String r1) {
        this.uploadFilePath = r1;
    }
}
