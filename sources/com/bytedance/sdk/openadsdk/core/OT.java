package com.bytedance.sdk.openadsdk.core;

import androidx.annotation.MainThread;

/* JADX INFO: loaded from: classes2.dex */
public class OT {
    private static OT pvs;
    private com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs Jd;
    private com.bytedance.sdk.openadsdk.apiImpl.icD.icD NB;
    private com.bytedance.sdk.openadsdk.core.model.pvs icD;
    private com.bytedance.sdk.openadsdk.apiImpl.vG.icD sUS;
    private com.bytedance.sdk.openadsdk.core.model.cR vG;

    private OT() {
    }

    @MainThread
    public static OT pvs() {
        if (pvs != null) goto L6;
        pvs = new OT();
    L6:
        return pvs;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.icD.icD Jd() {
        return this.NB;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.vG.icD NB() {
        return this.sUS;
    }

    public com.bytedance.sdk.openadsdk.core.model.cR icD() {
        return this.vG;
    }

    public void pvs(com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r1) {
        this.Jd = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.apiImpl.icD.icD r1) {
        this.NB = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.apiImpl.vG.icD r1) {
        this.sUS = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.model.cR r1) {
        this.vG = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.model.pvs r1) {
        this.icD = r1;
    }

    public void sUS() {
        this.vG = null;
        this.icD = null;
        this.Jd = null;
        this.NB = null;
        this.sUS = null;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs vG() {
        return this.Jd;
    }

    public com.bytedance.sdk.openadsdk.core.model.pvs yiw() {
        return this.icD;
    }
}
