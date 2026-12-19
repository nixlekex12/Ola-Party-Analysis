package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.bytedance.sdk.openadsdk.core.act.AdActAction;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class cR {
    private static com.bytedance.sdk.openadsdk.Wyp.pvs.icD icD(String r1, int r2, com.bytedance.sdk.openadsdk.core.model.cR r3) {
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r0 = new com.bytedance.sdk.openadsdk.Wyp.pvs.icD();
        r0.pvs(r1);
        r0.pvs(r3);
        r0.icD(jlb.pvs(r3));
        r0.pvs(r2);
        r0.pvs(false);
        r0.icD(r3.jhZ());
        return r0;
    }

    public static boolean icD(Context r6, String r7, com.bytedance.sdk.openadsdk.core.model.cR r8, String r9) {
        if ((r6 instanceof Activity) == true) goto L5;
        Activity r0 = com.bytedance.sdk.openadsdk.core.IP.pvs().NB().icD();
        if (r0 != null) goto L10;
    L12:
        if (r6 != null) goto L15;
        r6 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
    L15:
        if (r6 != null) goto L18;
        return false;
    L18:
        if (pvs(r7) == true) goto L20;
        return false;
    L20:
        Uri r1 = Uri.parse(r7);
        Intent r2 = new Intent("android.intent.action.VIEW");
        r2.setData(r1);
        HashMap r3 = new HashMap();
        r3.put("deeplink_url", r7);
        r3.put("jsb_deeplink", 1);
        if (jlb.so(r6) == true) goto L23;
    L36:
        return false;
    L32:
        if ((r6 instanceof Activity) == true) goto L34;
        r2.addFlags(268435456);     // Catch: Exception -> L36
    L34:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r8, r9, "open_url_app", r3);     // Catch: Exception -> L36
        r6.startActivity(r2);     // Catch: Exception -> L36
        com.bytedance.sdk.openadsdk.icD.kj.pvs().pvs(r3).pvs(r8, r9);     // Catch: Exception -> L36
        return true;
    L23:
        if (jlb.pvs(r6, r2) == false) goto L30;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r8, r9, "open_url_app", r3);
        if ((r6 instanceof Activity) == true) goto L28;
        r2.addFlags(268435456);     // Catch: Throwable -> L37
    L28:
        r6.startActivity(r2);     // Catch: Throwable -> L37
        com.bytedance.sdk.openadsdk.icD.kj.pvs().pvs(r3).pvs(r8, r9);     // Catch: Throwable -> L37
        return true;
    L30:
        return false;
    L10:
        if (pvs(r0) == false) goto L12;
        r6 = r0;
        goto L12
    L5:
        if (pvs((Activity) r6) == true) goto L12;
        r6 = null;
        goto L12
    }

    private static boolean icD(Context r2, String r3, com.bytedance.sdk.openadsdk.core.model.cR r4, String r5, String r6) {
        Intent r7 = new Intent("android.intent.action.VIEW");
        r7.setData(Uri.parse(r3));     // Catch: Throwable -> L13
        if ((r2 instanceof Activity) == true) goto L17;
        r7.addFlags(268435456);
    L17:
        r2.startActivity(r7);     // Catch: Throwable -> L9
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r8 = icD(r5, 100, r4);     // Catch: Throwable -> L9
        r8.pvs(true);     // Catch: Throwable -> L9
        r8.icD(2);     // Catch: Throwable -> L9
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r8);     // Catch: Throwable -> L9
        return true;
    L9:
        th = move-exception;
        String r9 = th.getMessage();
        int r10 = 7;
    L11:
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r11 = icD(r5, r10, r4);
        r11.vG(r9);
        r11.icD(2);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r11);
        return false;
    L13:
        th = move-exception;
        r9 = th.getMessage();
        r10 = 6;
        goto L11
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.Wyp.pvs.icD pvs(String r0, int r1, com.bytedance.sdk.openadsdk.core.model.cR r2) {
        return icD(r0, r1, r2);
    }

    public static boolean pvs(Activity r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.isDestroyed() == false) goto L9;
        return false;
    L9:
        if (r2.isFinishing() == true) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean pvs(Context r11, final String r12, final com.bytedance.sdk.openadsdk.core.model.cR r13, final String r14) {
        if ((r11 instanceof Activity) == true) goto L5;
        Activity r0 = com.bytedance.sdk.openadsdk.core.IP.pvs().NB().icD();
        if (r0 != null) goto L10;
    L12:
        if (r11 != null) goto L15;
        r11 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
    L15:
        if (r11 != null) goto L17;
        return false;
    L17:
        final String r8 = jlb.pvs(r13);
        if (com.bytedance.sdk.component.utils.mnm.pvs(r12) == true) goto L21;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(icD(r14, 5, r13));
        return false;
    L21:
        final String r3 = com.bytedance.sdk.openadsdk.core.model.cR.icD(r11, r13);
        if (TextUtils.isEmpty(r3) == true) goto L33;
        final CustomTabsIntent.b r1 = new CustomTabsIntent.b();     // Catch: Throwable -> L29
        r1.n(false);     // Catch: Throwable -> L29
        r1.j(2);     // Catch: Throwable -> L29
        if ((r11 instanceof Activity) == false) goto L26;
        int r2 = ((Activity) r11).getWindow().getNavigationBarColor();     // Catch: Throwable -> L29
        r1.e(new androidx.browser.customtabs.b.a().b(r2).a());     // Catch: Throwable -> L29
    L26:
        final Context r4 = r11;
        new AdActAction(r11, r13, r14, r12).pvs(new AnonymousClass1(r1, r4, r3, r12, r14, r13, r8));     // Catch: Throwable -> L29
        return true;
    L29:
        th = move-exception;
        String r5 = th.getMessage();
        com.bytedance.sdk.component.utils.Ju.pvs("OpenUtils", r5);
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r6 = icD(r14, 12, r13);
        r6.vG(r5);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r6);
        return icD(r11, r12, r13, r14, r8);
    L33:
        return icD(r11, r12, r13, r14, r8);
    L10:
        if (pvs(r0) == false) goto L12;
        r11 = r0;
        goto L12
    L5:
        if (pvs((Activity) r11) == true) goto L12;
        r11 = null;
        goto L12
    }

    static /* synthetic */ boolean pvs(Context r0, String r1, com.bytedance.sdk.openadsdk.core.model.cR r2, String r3, String r4) {
        return icD(r0, r1, r2, r3, r4);
    }

    public static boolean pvs(String r0) {
        if (TextUtils.isEmpty(r0) == true) goto L6;
        return true;
    L6:
        return false;
    }
}
