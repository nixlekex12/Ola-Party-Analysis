package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class GetBucketLifecycleResult extends OSSResult {
    private ArrayList<BucketLifecycleRule> mLifecycleRules;

    public GetBucketLifecycleResult() {
    }

    public void addLifecycleRule(BucketLifecycleRule r2) {
        if (this.mLifecycleRules != null) goto L5;
        this.mLifecycleRules = new ArrayList();
    L5:
        this.mLifecycleRules.add(r2);
    }

    public ArrayList<BucketLifecycleRule> getlifecycleRules() {
        return this.mLifecycleRules;
    }

    public void setLifecycleRules(ArrayList<BucketLifecycleRule> r1) {
        this.mLifecycleRules = r1;
    }
}
