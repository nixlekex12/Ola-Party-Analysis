package com.bytedance.sdk.component.adexpress.icD;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* JADX INFO: loaded from: classes.dex */
public class icD implements Wyp {
    private so Jd;
    private Ju NB;
    private com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs icD;
    private Context pvs;
    private int sUS;
    private ThemeStatusBroadcastReceiver vG;

    public icD(Context r8, Ju r9, ThemeStatusBroadcastReceiver r10, boolean r11, com.bytedance.sdk.component.adexpress.dynamic.Jd.so r12, so r13, com.bytedance.sdk.component.adexpress.dynamic.NB.pvs r14, com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs r15) {
        this.pvs = r8;
        this.NB = r9;
        this.vG = r10;
        this.Jd = r13;
        if (r15 == null) goto L5;
        this.icD = r15;
    L6:
        this.icD.pvs(this.Jd);
        if ((r12 instanceof com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw) == false) goto L11;
        int r16 = 3;
    L9:
        this.sUS = r16;
        return;
    L11:
        r16 = 2;
        goto L9
    L5:
        this.icD = new com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs(r8, r10, r11, r12, r9, r14);
        goto L6
    }

    static /* synthetic */ Ju icD(icD r0) {
        return r0.NB;
    }

    static /* synthetic */ int pvs(icD r0) {
        return r0.sUS;
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs vG(icD r0) {
        return r0.icD;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.Jd icD() {
        com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Jd();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp
    public void pvs() {
        com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs r0 = this.icD;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp
    public boolean pvs(final Wyp.pvs r3) {
        this.NB.NB().pvs(this.sUS);
        this.icD.pvs(new AnonymousClass1(this, r3));
        return true;
    }
}
