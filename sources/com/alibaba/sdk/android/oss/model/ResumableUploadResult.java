package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class ResumableUploadResult extends CompleteMultipartUploadResult {
    public ResumableUploadResult(CompleteMultipartUploadResult r2) {
        setRequestId(r2.getRequestId());
        setResponseHeader(r2.getResponseHeader());
        setStatusCode(r2.getStatusCode());
        setClientCRC(r2.getClientCRC());
        setServerCRC(r2.getServerCRC());
        setBucketName(r2.getBucketName());
        setObjectKey(r2.getObjectKey());
        setETag(r2.getETag());
        setLocation(r2.getLocation());
        setServerCallbackReturnBody(r2.getServerCallbackReturnBody());
    }
}
