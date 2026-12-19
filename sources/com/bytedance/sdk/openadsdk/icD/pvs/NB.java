package com.bytedance.sdk.openadsdk.icD.pvs;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public class NB implements com.bytedance.sdk.openadsdk.multipro.pvs {
    private final com.bytedance.sdk.component.sUS.pvs.icD.icD.icD pvs;

    public NB(com.bytedance.sdk.component.sUS.pvs.icD.icD.icD r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(Uri r2, ContentValues r3, String r4, String[] r5) {
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.pvs(r2, r3, r4, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(Uri r2, String r3, String[] r4) {
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.pvs(r2, r3, r4);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Cursor pvs(Uri r7, String[] r8, String r9, String[] r10, String r11) {
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.pvs(r7, r8, r9, r10, r11);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Uri pvs(Uri r2, ContentValues r3) {
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.pvs(r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public String pvs() {
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.vG();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public String pvs(Uri r2) {
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.pvs(r2);
    }
}
