package com.bytedance.sdk.component.adexpress.Jd;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.app.d;
import androidx.browser.customtabs.g;
import com.bytedance.sdk.component.utils.uc;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class yiw {
    private static boolean pvs;

    private static float Jd(Context r4) {
        if (pvs == false) goto L8;
        Class<?> r0 = r4.getClassLoader().loadClass("android.util.DisplayMetrics");     // Catch: Exception -> L9
        Method r1 = r0.getDeclaredMethod("getDeviceDensity", new Class[0]);     // Catch: Exception -> L9
        r1.setAccessible(true);     // Catch: Exception -> L9
        return ((Integer) r1.invoke(r0, new Object[0])).intValue() / 160.0f;
    L8:
        return r4.getResources().getDisplayMetrics().density;
    }

    public static int icD(Context r1) {
        if (r1 != null) goto L4;
        r1 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().icD();
    L4:
        Display r2 = ((WindowManager) r1.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r0 = new DisplayMetrics();
        r2.getRealMetrics(r0);
        return r0.heightPixels;
    }

    public static int icD(Context r1, float r2) {
        if (r1 != null) goto L4;
        r1 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().icD();
    L4:
        float r3 = Jd(r1);
        if (r3 > 0.0f) goto L8;
        r3 = 1.0f;
    L8:
        return (int) ((r2 / r3) + 0.5f);
    }

    public static float pvs(Context r0, float r1) {
        if (r0 != null) goto L5;
        r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().icD();
    L5:
        return (r1 * Jd(r0)) + 0.5f;
    }

    public static int pvs(float r2, float r3, float r4, float r5) {
        return (((((int) ((r2 * 255.0f) + 0.5f)) << 24) | (((int) ((r3 * 255.0f) + 0.5f)) << 16)) | (((int) ((r4 * 255.0f) + 0.5f)) << 8)) | ((int) ((r5 * 255.0f) + 0.5f));
    }

    public static int pvs(Context r0) {
        if (r0 != null) goto L5;
        r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().icD();
    L5:
        return r0.getResources().getDisplayMetrics().widthPixels;
    }

    private static String pvs(String r2) {
        r2.hashCode();
        byte r1 = -1;
        switch(r2.hashCode()) {
            case 3121: goto L22;
            case 3383: goto L18;
            case 3428: goto L14;
            case 3494: goto L10;
            case 3886: goto L6;
            default: goto L25;
        };
    L25:
        switch(r1) {
            case 0: goto L31;
            case 1: goto L30;
            case 2: goto L29;
            case 3: goto L28;
            case 4: goto L27;
            default: goto L37;
        };
    L27:
        return "cn";
    L28:
        return "my";
    L29:
        return "korea";
    L30:
        return "japan";
    L31:
        return "aa";
    L37:
        return r2;
    L6:
        if (r2.equals("zh") == false) goto L25;
        r1 = 4;
        goto L25
    L10:
        if (r2.equals("ms") == false) goto L25;
        r1 = 3;
        goto L25
    L14:
        if (r2.equals("ko") == false) goto L25;
        r1 = 2;
        goto L25
    L18:
        if (r2.equals("ja") == false) goto L25;
        r1 = 1;
        goto L25
    L22:
        if (r2.equals("ar") == false) goto L25;
        r1 = 0;
        goto L25
    }

    public static float vG(Context r0, float r1) {
        if (r0 != null) goto L5;
        r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().icD();
    L5:
        return r1 * Jd(r0);
    }

    public static String vG(Context r2) {
    L11:
        String r0 = "";
    L13:
        return pvs(r0);
    L3:
        if (Build.VERSION.SDK_INT < 24) goto L5;
        Locale r3 = g.a(d.a(uc.icD(r2).getConfiguration()), 0);     // Catch: Throwable -> L11
    L6:
        r0 = r3.getLanguage();     // Catch: Throwable -> L11
        if (r3.getCountry().equals("TW") == false) goto L13;
        r0 = "zhHant";
        goto L13
    L5:
        r3 = Locale.getDefault();     // Catch: Throwable -> L11
        goto L6
    }
}
