package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MultipartUploadRequest<T extends MultipartUploadRequest> extends OSSRequest {
    protected String bucketName;
    protected Map<String, String> callbackParam;
    protected Map<String, String> callbackVars;
    protected ObjectMetadata metadata;
    protected String objectKey;
    protected long partSize;
    protected OSSProgressCallback<T> progressCallback;
    protected String uploadFilePath;
    protected String uploadId;

    public MultipartUploadRequest(String r2, String r3, String r4) {
        this(r2, r3, r4, null);
    }

    public MultipartUploadRequest(String r3, String r4, String r5, ObjectMetadata r6) {
        this.partSize = 262144;
        setBucketName(r3);
        setObjectKey(r4);
        setUploadFilePath(r5);
        setMetadata(r6);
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

    public long getPartSize() {
        return this.partSize;
    }

    public OSSProgressCallback<T> getProgressCallback() {
        return this.progressCallback;
    }

    public String getUploadFilePath() {
        return this.uploadFilePath;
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

    public void setPartSize(long r1) {
        this.partSize = r1;
    }

    public void setProgressCallback(OSSProgressCallback<T> r1) {
        this.progressCallback = r1;
    }

    public void setUploadFilePath(String r1) {
        this.uploadFilePath = r1;
    }

    public void setUploadId(String r1) {
        this.uploadId = r1;
    }
}
