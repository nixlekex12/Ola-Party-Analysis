package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs {
    private final Runnable Jd;
    private com.bytedance.sdk.component.adexpress.icD.yiw icD;
    private final com.bytedance.sdk.component.adexpress.icD.Ju pvs;
    private final com.bytedance.sdk.component.so.so vG;

    public Jd(Context r1, ThemeStatusBroadcastReceiver r2, boolean r3, com.bytedance.sdk.component.adexpress.dynamic.Jd.so r4, com.bytedance.sdk.component.adexpress.icD.Ju r5, com.bytedance.sdk.component.adexpress.dynamic.NB.pvs r6) {
        super(r1, r2, r3, r4, r5, r6);
        final String r7 = "dynamic_render_template";
        this.vG = new AnonymousClass1(this, r7);
        this.Jd = new AnonymousClass2(this);
        this.pvs = r5;
    }

    static /* synthetic */ Runnable icD(Jd r0) {
        return r0.Jd;
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.icD.Ju pvs(Jd r0) {
        return r0.pvs;
    }

    static /* synthetic */ void pvs(Jd r0, com.bytedance.sdk.component.adexpress.icD.yiw r1) {
        super.pvs(r1);
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.icD.yiw vG(Jd r0) {
        return r0.icD;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs
    public void icD() {
        super.icD();
        com.bytedance.sdk.openadsdk.core.Ju.vG().removeCallbacks(this.Jd);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs, com.bytedance.sdk.component.adexpress.icD.Jd
    public void pvs(com.bytedance.sdk.component.adexpress.icD.yiw r1) {
        this.icD = r1;
        ae.icD(this.vG);
    }
}
