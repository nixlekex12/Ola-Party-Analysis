package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class GetBucketRefererResult extends OSSResult {
    private String mAllowEmpty;
    private ArrayList<String> mReferers;

    public GetBucketRefererResult() {
    }

    public void addReferer(String r2) {
        if (this.mReferers != null) goto L5;
        this.mReferers = new ArrayList();
    L5:
        this.mReferers.add(r2);
    }

    public String getAllowEmpty() {
        return this.mAllowEmpty;
    }

    public ArrayList<String> getReferers() {
        return this.mReferers;
    }

    public void setAllowEmpty(String r1) {
        this.mAllowEmpty = r1;
    }

    public void setReferers(ArrayList<String> r1) {
        this.mReferers = r1;
    }
}
