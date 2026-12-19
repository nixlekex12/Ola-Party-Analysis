package com.com.bytedance.overseas.sdk.icD;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.vG;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static volatile pvs icD;
    private String pvs;

    static {
    }

    private pvs() {
        this.pvs = "";
    }

    public static pvs pvs() {
        if (icD != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new pvs();     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    public static void pvs(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        vG.pvs(mnm.pvs()).pvs("gaid", r2);
        return;
    }

    public String icD() {
        if (mnm.Jd().ae("gaid") == true) goto L5;
        return "";
    L5:
        if (TextUtils.isEmpty(this.pvs) == false) goto L7;
        String r0 = vG.pvs(mnm.pvs()).icD("gaid", "");
        this.pvs = r0;
        return r0;
    L7:
        return this.pvs;
    }

    public void icD(String r1) {
        this.pvs = r1;
    }
}
