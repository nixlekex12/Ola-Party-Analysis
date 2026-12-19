package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PutBucketLifecycleRequest extends OSSRequest {
    ArrayList<BucketLifecycleRule> lifecycleRules;
    private String mBucketName;

    public PutBucketLifecycleRequest() {
    }

    public String getBucketName() {
        return this.mBucketName;
    }

    public ArrayList<BucketLifecycleRule> getLifecycleRules() {
        return this.lifecycleRules;
    }

    public void setBucketName(String r1) {
        this.mBucketName = r1;
    }

    public void setLifecycleRules(ArrayList<BucketLifecycleRule> r1) {
        this.lifecycleRules = r1;
    }
}
