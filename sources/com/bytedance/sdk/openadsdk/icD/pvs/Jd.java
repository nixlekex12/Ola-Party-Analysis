package com.bytedance.sdk.openadsdk.icD.pvs;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.mnm;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    public static final AtomicBoolean icD = null;
    public static AtomicInteger pvs;

    static {
        pvs = new AtomicInteger(0);
        icD = new AtomicBoolean(false);
    }

    public static void icD() {
        com.bytedance.sdk.component.sUS.pvs.icD.vG();
    }

    public static com.bytedance.sdk.openadsdk.Wyp.vG.icD pvs() {
        return kj.pvs;
    }

    public static void pvs(Context r3, boolean r4) {
        if (icD.compareAndSet(false, true) == false) goto L6;
        com.bytedance.sdk.component.sUS.pvs.icD.pvs(new com.bytedance.sdk.component.sUS.pvs.pvs.C0216pvs().pvs(new Wyp()).icD(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs.vG()).vG(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs.NB()).pvs(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs.Jd()).pvs(r4).pvs(new qh()).pvs(so.pvs).icD(mnm.Jd().bNS()).pvs(mnm.Jd().mnm()).pvs(mnm.Jd().tCd()).pvs(), r3);
        icD();
        return;
    }

    public static void pvs(com.bytedance.sdk.openadsdk.icD.pvs r2) {
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs.pvs r0 = new com.bytedance.sdk.component.sUS.pvs.Jd.pvs.pvs(r2.Jd(), r2);
        if (r2.NB() == false) goto L5;
        byte r3 = 1;
    L6:
        r0.icD(r3);
        r0.pvs((byte) 0);
        if (com.bytedance.sdk.component.sUS.pvs.icD.icD() == false) goto L9;
        pvs(mnm.pvs(), com.bytedance.sdk.openadsdk.multipro.icD.vG());
    L9:
        com.bytedance.sdk.component.sUS.pvs.icD.pvs(r0);
        return;
    L5:
        r3 = 2;
        goto L6
    }

    public static void pvs(String r1) {
        pvs(r1, false);
    }

    public static void pvs(String r2, boolean r3) {
        if (com.bytedance.sdk.component.sUS.pvs.icD.icD() == false) goto L5;
        pvs(mnm.pvs(), com.bytedance.sdk.openadsdk.multipro.icD.vG());
    L5:
        com.bytedance.sdk.component.sUS.pvs.icD.pvs(r2, r3);
    }

    public static void pvs(final List<String> r2, final int r3, final String r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        final String r1 = "track";
        com.bytedance.sdk.openadsdk.icD.vG.pvs(new AnonymousClass1(r1, r2, r3, r4));
    }

    public static void vG() {
        com.bytedance.sdk.component.sUS.pvs.icD.Jd();     // Catch: Throwable -> L4
        com.bytedance.sdk.component.sUS.pvs.icD.NB();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdLogSwitchUtils", th.getMessage());
    }
}
