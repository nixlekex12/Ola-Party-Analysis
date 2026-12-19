package com.bytedance.sdk.openadsdk.component.icD;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.common.Jd;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.uc;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.utils.gA;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static volatile pvs pvs;
    private final vA icD;

    private pvs() {
        this.icD = mnm.vG();
    }

    public static pvs pvs() {
        if (pvs != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new pvs();     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    public void pvs(final Context r10, final AdSlot r11, final Jd r12) {
        final gA r5 = gA.pvs();
        this.icD.pvs(r11, new uc(), 5, new AnonymousClass1(this, r12, r10, r11, r5));
    }
}
