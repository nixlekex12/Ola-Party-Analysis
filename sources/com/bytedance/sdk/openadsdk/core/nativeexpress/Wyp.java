package com.bytedance.sdk.openadsdk.core.nativeexpress;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp {
    private static String icD;
    private static String pvs;

    @NonNull
    public static String icD() {
        if (pvs != null) goto L5;
        pvs = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("tt_sp", "js_render_ver", "");
    L5:
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r0 = com.bytedance.sdk.component.adexpress.pvs.icD.so.icD();
        if (r0 == null) goto L13;
        String r1 = r0.vG();
        if (r1 == null) goto L13;
        if (r1.equals(pvs) == true) goto L13;
        pvs = r1;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_sp", "js_render_ver", r1);
    L13:
        return pvs;
    }

    public static void pvs() {
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().pvs(new AnonymousClass1());
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().pvs(new AnonymousClass2());
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().pvs(new AnonymousClass3());
        com.bytedance.sdk.component.widget.pvs.pvs.pvs().pvs(new AnonymousClass4());
    }

    public static String vG() {
        if (icD != null) goto L5;
        icD = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("tt_sp", "js_render_v3_ver", "");
    L5:
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r0 = com.bytedance.sdk.component.adexpress.pvs.icD.so.icD();
        if (r0 == null) goto L17;
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r1 = r0.pvs();
        if (r1 == null) goto L17;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r2 = r1.get("v3");
        if (r2 == null) goto L17;
        String r3 = r2.vG();
        if (r3 == null) goto L17;
        if (r3.equals(icD) == true) goto L17;
        icD = r3;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_sp", "js_render_v3_ver", r3);
    L17:
        return icD;
    }
}
