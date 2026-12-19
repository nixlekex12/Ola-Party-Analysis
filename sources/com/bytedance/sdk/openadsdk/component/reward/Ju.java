package com.bytedance.sdk.openadsdk.component.reward;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
class Ju {
    private final String pvs;

    Ju(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = "";
    L5:
        this.pvs = r2;
    }

    private String NB(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r3 = "0";
    L6:
        return this.pvs + "_cache_" + r3;
    }

    void Jd(String r1) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs(NB(r1));     // Catch: Throwable -> L4
        return;
    }

    long icD(String r4) {
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs(NB(r4), "create_time", 0);
    L8:
        return 0;
    }

    String pvs(String r3) {
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD(NB(r3), "material_data", null);
    L5:
        return null;
    }

    void pvs(String r5, String r6) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs(NB(r5), "has_played", Boolean.FALSE);     // Catch: Throwable -> L4
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs(NB(r5), "create_time", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L4
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs(NB(r5), "material_data", r6);     // Catch: Throwable -> L4
        return;
    }

    boolean vG(String r3) {
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs(NB(r3), "has_played", true);
    L5:
        return true;
    }
}
