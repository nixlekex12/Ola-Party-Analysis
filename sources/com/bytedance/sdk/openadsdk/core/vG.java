package com.bytedance.sdk.openadsdk.core;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static volatile vG pvs;

    static {
    }

    private vG() {
    }

    public static vG pvs(Context r1) {
        if (pvs != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new vG();     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    public int icD(String r2, int r3) {
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("ttopenadsdk", r2, r3);
    }

    public Long icD(String r2, long r3) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("ttopenadsdk", r2, r3));
    }

    public String icD(String r2, String r3) {
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("ttopenadsdk", r2, r3);
    }

    public void pvs(String r2, int r3) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("ttopenadsdk", r2, Integer.valueOf(r3));
    }

    public void pvs(String r1, long r2) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("ttopenadsdk", r1, Long.valueOf(r2));
    }

    public void pvs(String r2, String r3) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("ttopenadsdk", r2, r3);
    }
}
