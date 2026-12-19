package com.bytedance.adsdk.ugeno.icD;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class Jd {
    private static Resources icD;
    private static String pvs;

    @SuppressLint({"StaticFieldLeak"})
    private static Context vG;

    static {
    }

    public static int icD(Context r1, String r2) {
        return pvs(r1, r2, "drawable");
    }

    private static int pvs(Context r1, String r2, String r3) {
        if (icD != null) goto L6;
        icD = r1.getResources();
    L6:
        return icD.getIdentifier(r2, r3, pvs(r1));
    }

    public static Drawable pvs(Context r1, String r2) {
        return r1.getResources().getDrawable(icD(r1, r2));
    }

    private static String pvs(Context r1) {
        if (pvs != null) goto L6;
        pvs = r1.getPackageName();
    L6:
        return pvs;
    }

    public static void pvs(String r0) {
        pvs = r0;
    }
}
