package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: classes2.dex */
public class PAGErrorModel {
    private final String icD;
    private final int pvs;

    public PAGErrorModel(int r1, String r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public int getErrorCode() {
        return this.pvs;
    }

    public String getErrorMessage() {
        return this.icD;
    }
}
