package com.bytedance.sdk.openadsdk.multipro.aidl.pvs;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.settings.kj;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class sUS extends com.bytedance.sdk.component.sUS.pvs.sUS.pvs {
    private static volatile sUS pvs;

    public sUS() {
    }

    public static sUS icD() {
        if (pvs != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new sUS();     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS
    public int pvs(Uri r2, ContentValues r3, String r4, String[] r5) {
        if (kj.pvs() == true) goto L7;
        return 0;
    L7:
        return com.bytedance.sdk.openadsdk.multipro.NB.pvs(mnm.pvs()).pvs(r2, r3, r4, r5);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS
    public int pvs(Uri r2, String r3, String[] r4) {
        if (kj.pvs() == true) goto L7;
        return 0;
    L7:
        return com.bytedance.sdk.openadsdk.multipro.NB.pvs(mnm.pvs()).pvs(r2, r3, r4);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS
    public String pvs(Uri r2) {
        if (kj.pvs() == true) goto L7;
        return null;
    L7:
        return com.bytedance.sdk.openadsdk.multipro.NB.pvs(mnm.pvs()).pvs(r2);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS
    public String pvs(Uri r3, ContentValues r4) {
        if (kj.pvs() == true) goto L5;
        return null;
    L5:
        Uri r5 = com.bytedance.sdk.openadsdk.multipro.NB.pvs(mnm.pvs()).pvs(r3, r4);
        if (r5 != null) goto L8;
        return null;
    L8:
        return r5.toString();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.sUS
    public Map pvs(Uri r9, String[] r10, String r11, String[] r12, String r13) {
        if (kj.pvs() == true) goto L8;
        return null;
    L8:
        return com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(com.bytedance.sdk.openadsdk.multipro.NB.pvs(mnm.pvs()).pvs(r9, r10, r11, r12, r13));
    L7:
        return null;
    }
}
