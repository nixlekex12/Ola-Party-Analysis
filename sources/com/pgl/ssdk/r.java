package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class r {
    private static String a;
    private static long[][] b;
    private static String c;

    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(r.a()) == false) goto L6;
            r.a(r.b());
            L.b(C3992v.b(), "romtype", r.a());
            return;
        }
    }

    static /* synthetic */ String a() {
        return c;
    }

    public static String a(Context r2) {
        String r0 = a;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (Build.VERSION.SDK_INT < 24) goto L8;
        String r3 = Settings.Global.getString(r2.getContentResolver(), "boot_count");
    L9:
        a = r3;
        return a;
    L8:
        r3 = "lowapi";
        goto L9
    }

    static /* synthetic */ String a(String r0) {
        c = r0;
        return r0;
    }

    static String b() {
        if (b("com.samsung.android.knox.SemPersonaManager") == false) goto L5;
    L55:
        return "samsung";
    L5:
        if (b("com.samsung.android.knoxguard.KnoxGuardManager") == true) goto L55;
        if (b("androidhnext.Manifest") == false) goto L9;
    L54:
        return "honor";
    L9:
        if (b("androidhnext.R") == true) goto L54;
        if (b("androidhwext.Manifest") == false) goto L13;
    L53:
        return "huawei";
    L13:
        if (b("androidhwext.R") == true) goto L53;
        if (b("oppo.Manifest") == false) goto L17;
    L52:
        return "oppo";
    L17:
        if (b("oppo.R") == true) goto L52;
        if (b("oplus.Manifest") == true) goto L52;
        if (b("oplus.R") == true) goto L52;
        if (b("com.oneplus.Manifest") == true) goto L52;
        if (b("com.oneplus.R") == true) goto L52;
        if (b("vivo.Manifest") == false) goto L29;
    L51:
        return "vivo";
    L29:
        if (b("vivo.R") == true) goto L51;
        if (b("miui.Manifest") == false) goto L33;
    L50:
        return "xiaomi";
    L33:
        if (b("miui.R") == true) goto L50;
        if (b("miui.os.Build") == true) goto L50;
        if (b("lineageos.platform.Manifest") == false) goto L39;
    L49:
        return "lineage";
    L39:
        if (b("lineageos.platform.R") == true) goto L49;
        if (c("/system/framework/com.motorola.motosignature.jar") == false) goto L44;
        return "moto";
    L44:
        if (c("/system/framework/transsion-framework.jar") == false) goto L46;
    L48:
        return "transsion";
    L46:
        if (c("/system/framework/transsion-services.jar") == true) goto L48;
        return "other";
    }

    private static boolean b(String r0) {
        Class.forName(r0);     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    public static JSONArray[] b(Context r11) {
        if (b != null) goto L5;
        b = (long[][]) com.pgl.ssdk.ces.a.meta(157, r11, null);
    L5:
        long[][] r12 = b;
        if (r12 != null) goto L8;
    L16:
        b = null;
        return null;
    L8:
        if (r12.length != 2) goto L16;
        long r1 = System.currentTimeMillis() / 1000;
        long[][] r13 = b;
        long[] r4 = r13[0];
        long[] r14 = r13[1];
        JSONArray r6 = new JSONArray();
        JSONArray r7 = new JSONArray();
        int r8 = 0;
    L19:
        if (r8 >= r4.length) goto L15;
        r6.put(r8, r1 - r4[r8]);     // Catch: JSONException -> L18
        r7.put(r8, r1 - r14[r8]);     // Catch: JSONException -> L18
        r8 = r8 + 1;
    L15:
        return new JSONArray[]{r6, r7};
    }

    public static String c() {
        if (TextUtils.isEmpty(c) == false) goto L5;
        String r0 = L.a(C3992v.b(), "romtype", null);
        c = r0;
        if (TextUtils.isEmpty(r0) == false) goto L9;
        AbstractC3974c.a(new a());
        return "";
    L9:
        return c;
    L5:
        return c;
    }

    private static boolean c(String r1) {
        return new File(r1).exists();
    L4:
        return false;
    }
}
