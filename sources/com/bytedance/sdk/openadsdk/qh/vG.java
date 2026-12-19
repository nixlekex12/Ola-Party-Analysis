package com.bytedance.sdk.openadsdk.qh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.icD.pvs.Jd;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class vG {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile vG pvs;
    private final com.bytedance.sdk.component.yiw.pvs icD;
    private com.bytedance.sdk.openadsdk.qh.pvs.vG vG;

    private vG(Context r4) {
        com.bytedance.sdk.component.yiw.pvs.C0224pvs r5 = new com.bytedance.sdk.component.yiw.pvs.C0224pvs();
        TimeUnit r0 = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.yiw.pvs r6 = r5.pvs(10000, r0).icD(10000, r0).vG(10000, r0).pvs(true).pvs();
        this.icD = r6;
        com.bytedance.sdk.component.icD.pvs.pvs.pvs.pvs.pvs(new AnonymousClass1(this));
        Jd r7 = r6.NB().pvs();
        if (r7 == null) goto L6;
        r7.pvs(32);
        return;
    }

    private void Jd() {
        if (this.vG != null) goto L6;
        this.vG = new com.bytedance.sdk.openadsdk.qh.pvs.vG();
        return;
    }

    public static vG pvs() {
        if (pvs != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new vG(mnm.pvs());     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    public com.bytedance.sdk.component.yiw.pvs icD() {
        return this.icD;
    }

    public void pvs(int r2, final ImageView r3, final cR r4) {
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r4.sUS()).pvs(r2).icD(r2).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())).vG(2).pvs(com.bytedance.sdk.openadsdk.sUS.vG.pvs(r4, r4.sUS(), r3));
        if (r3 == null) goto L6;
        r3.setOnClickListener(new AnonymousClass2(this, r3, r4));
        return;
    }

    public void pvs(bNS r3, ImageView r4, cR r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3.pvs()) == true) goto L9;
        if (r4 == null) goto L10;
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r3).vG(2).pvs(com.bytedance.sdk.openadsdk.sUS.vG.pvs(r5, r3.pvs(), r4));
        return;
    L10:
        return;
    }

    public void pvs(String r2, int r3, int r4, ImageView r5, cR r6) {
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r2).pvs(r3).icD(r4).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())).vG(2).pvs(com.bytedance.sdk.openadsdk.sUS.vG.pvs(r6, r2, r5));
    }

    public com.bytedance.sdk.openadsdk.qh.pvs.vG vG() {
        Jd();
        return this.vG;
    }
}
