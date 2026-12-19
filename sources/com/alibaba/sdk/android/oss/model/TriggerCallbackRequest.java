package com.alibaba.sdk.android.oss.model;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TriggerCallbackRequest extends OSSRequest {
    private String mBucketName;
    private Map<String, String> mCallbackParam;
    private Map<String, String> mCallbackVars;
    private String mObjectKey;

    public TriggerCallbackRequest(String r1, String r2, Map<String, String> r3, Map<String, String> r4) {
        setBucketName(r1);
        setObjectKey(r2);
        setCallbackParam(r3);
        setCallbackVars(r4);
    }

    public String getBucketName() {
        return this.mBucketName;
    }

    public Map<String, String> getCallbackParam() {
        return this.mCallbackParam;
    }

    public Map<String, String> getCallbackVars() {
        return this.mCallbackVars;
    }

    public String getObjectKey() {
        return this.mObjectKey;
    }

    public void setBucketName(String r1) {
        this.mBucketName = r1;
    }

    public void setCallbackParam(Map<String, String> r1) {
        this.mCallbackParam = r1;
    }

    public void setCallbackVars(Map<String, String> r1) {
        this.mCallbackVars = r1;
    }

    public void setObjectKey(String r1) {
        this.mObjectKey = r1;
    }
}
