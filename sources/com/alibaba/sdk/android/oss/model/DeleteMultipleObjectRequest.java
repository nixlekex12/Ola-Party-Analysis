package com.alibaba.sdk.android.oss.model;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeleteMultipleObjectRequest extends OSSRequest {
    private String bucketName;
    private boolean isQuiet;
    private List<String> objectKeys;

    public DeleteMultipleObjectRequest(String r1, List<String> r2, Boolean r3) {
        setBucketName(r1);
        setObjectKeys(r2);
        setQuiet(r3);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public List<String> getObjectKeys() {
        return this.objectKeys;
    }

    public Boolean getQuiet() {
        return Boolean.valueOf(this.isQuiet);
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setObjectKeys(List<String> r1) {
        this.objectKeys = r1;
    }

    public void setQuiet(Boolean r1) {
        this.isQuiet = r1.booleanValue();
    }
}
