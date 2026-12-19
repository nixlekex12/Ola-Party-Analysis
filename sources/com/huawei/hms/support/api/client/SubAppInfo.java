package com.huawei.hms.support.api.client;

/* JADX INFO: loaded from: classes4.dex */
public class SubAppInfo {
    private String subAppID;

    public SubAppInfo(SubAppInfo r1) {
        if (r1 == null) goto L6;
        this.subAppID = r1.getSubAppID();
        return;
    }

    public SubAppInfo(String r1) {
        this.subAppID = r1;
    }

    public String getSubAppID() {
        return this.subAppID;
    }

    public void setSubAppInfoID(String r1) {
        this.subAppID = r1;
    }
}
