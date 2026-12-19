package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PutBucketRefererRequest extends OSSRequest {
    private boolean mAllowEmpty;
    private String mBucketName;
    private ArrayList<String> mReferers;

    public PutBucketRefererRequest() {
    }

    public String getBucketName() {
        return this.mBucketName;
    }

    public ArrayList<String> getReferers() {
        return this.mReferers;
    }

    public boolean isAllowEmpty() {
        return this.mAllowEmpty;
    }

    public void setAllowEmpty(boolean r1) {
        this.mAllowEmpty = r1;
    }

    public void setBucketName(String r1) {
        this.mBucketName = r1;
    }

    public void setReferers(ArrayList<String> r1) {
        this.mReferers = r1;
    }
}
