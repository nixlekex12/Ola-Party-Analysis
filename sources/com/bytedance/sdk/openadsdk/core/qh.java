package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import androidx.browser.customtabs.g;
import androidx.core.os.e;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class qh {
    private static String Jd;
    private static boolean NB;
    private static String icD;
    private static String pvs;
    private static String vG;

    public qh() {
    }

    private static Context Jd(Context r0) {
        if (r0 == null) goto L4;
        return r0;
    L4:
        return mnm.pvs();
    }

    @RequiresPermission
    @SuppressLint({"HardwareIds"})
    private static void NB(Context r2) {
        if (NB == false) goto L5;
        return;
    L5:
        Context r3 = Jd(r2);
        if (r3 != null) goto L8;
        return;
    L8:
        icD = icD();
        vG = String.valueOf(Build.TIME);
        Jd = vG.pvs(r3).icD("uuid", null);
        NB = true;
    }

    private static String icD() {
        StringBuilder r0 = new StringBuilder();
        if (com.bytedance.sdk.openadsdk.utils.ny.NB() == false) goto L8;
        String r1 = "MIUI-";
    L6:
        r0.append(r1);     // Catch: Exception -> L19
    L16:
        r0.append(Build.VERSION.INCREMENTAL);     // Catch: Exception -> L19
        goto L18
    L8:
        if (com.bytedance.sdk.openadsdk.utils.ny.icD() == false) goto L10;
        r1 = "FLYME-";
        goto L6
    L10:
        String r2 = com.bytedance.sdk.openadsdk.utils.ny.IP();     // Catch: Exception -> L19
        if (com.bytedance.sdk.openadsdk.utils.ny.pvs(r2) == false) goto L14;
        r0.append("EMUI-");     // Catch: Exception -> L19
    L14:
        if (TextUtils.isEmpty(r2) == true) goto L16;
        r0.append(r2);     // Catch: Exception -> L19
        r1 = "-";
    L18:
        return r0.toString();
    }

    public static String icD(Context r2) {
        if (vG != null) goto L17;
        if (NB == true) goto L17;
        monitor-enter(qh.class);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (NB == true) goto L11;
        NB(r2);     // Catch: Throwable -> L13
    L11:
        monitor-exit(qh.class);     // Catch: Throwable -> L13
    L17:
        return vG;
    }

    public static String pvs() {
    L22:
        return "";
    L4:
        if (Build.VERSION.SDK_INT < 24) goto L6;
        Locale r2 = g.a(e.a(), 0);     // Catch: Throwable -> L22
    L7:
        if (r2 == null) goto L9;
        String r3 = r2.getLanguage();     // Catch: Throwable -> L22
    L10:
        if (r2 != null) goto L12;
    L21:
        return r3;
    L12:
        if ("zh".equals(r3) == false) goto L21;
        String r4 = r2.toString();     // Catch: Throwable -> L22
        if (r2.toString().length() < 5) goto L16;
        r4 = r4.substring(0, 5);     // Catch: Throwable -> L22
    L16:
        if (Locale.SIMPLIFIED_CHINESE.toString().equals(r4) == false) goto L19;
        return "zh";
    L19:
        return "zh-Hant";
    L9:
        r3 = "";
        goto L10
    L6:
        r2 = Locale.getDefault();     // Catch: Throwable -> L22
        goto L7
    }

    public static String pvs(Context r1) {
        if (TextUtils.isEmpty(pvs) == false) goto L5;
        sUS(r1);
        return pvs;
    L5:
        return pvs;
    }

    public static void pvs(Context r1, String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        if (r2.equals(pvs) == true) goto L8;
        vG.pvs(r1).pvs("did", r2);
        pvs = r2;
    L8:
        if (TextUtils.isEmpty(pvs) == true) goto L11;
        com.bytedance.sdk.openadsdk.core.NB.vG.icD(pvs);
        Wyp.pvs(pvs);
        return;
    }

    private static void sUS(Context r2) {
        Context r3 = Jd(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        pvs = vG.pvs(r3).icD("did", null);
    }

    public static String vG(Context r2) {
        if (TextUtils.isEmpty(Jd) == false) goto L17;
        if (NB == true) goto L17;
        monitor-enter(qh.class);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (NB == true) goto L11;
        NB(r2);     // Catch: Throwable -> L13
    L11:
        monitor-exit(qh.class);     // Catch: Throwable -> L13
    L17:
        return Jd;
    }
}
