package com.yy.yylite.crash;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.VersionUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes10.dex */
public class h {
    public static /* synthetic */ void a(Function1 r0, boolean r1) {
        i(r0, r1);
    }

    static Map<String, String> b() {
        HashMap r0 = new HashMap();
        r0.put("versionName", VersionUtils.f());     // Catch: Exception -> L14
        r0.put("buildNumber", String.valueOf(VersionUtils.h()));     // Catch: Exception -> L14
        r0.put("lang", SystemUtils.g());     // Catch: Exception -> L14
        r0.put("android_sdk_version", Build.VERSION.RELEASE + "(" + Build.VERSION.SDK_INT + ")");     // Catch: Exception -> L14
        String[] r1 = com.yy.hiyo.crash.a.a;     // Catch: Exception -> L14
        if (r1 == null) goto L16;
        int r2 = r1.length;     // Catch: Exception -> L14
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L16;
        String r5 = r1[r4];     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r5) == true) goto L13;
        String[] r6 = r5.split("#");     // Catch: Exception -> L14
        if (r6.length != 2) goto L13;
        r0.put(r6[0], r6[1]);     // Catch: Exception -> L14
    L13:
        r4 = r4 + 1;
    L16:
        return r0;
    L14:
        e = move-exception;
        m.e("CrashUtils", e);
        goto L16
    }

    public static int c(Context r3) {
        int r0 = 0;
        Iterator<ActivityManager.RunningAppProcessInfo> r4 = ((ActivityManager) r3.getSystemService("activity")).getRunningAppProcesses().iterator();     // Catch: Exception -> L9
    L5:
        if (r4.hasNext() == false) goto L11;
        if (r4.next().processName.contains("hiyoGame") == false) goto L5;
        r0 = r0 + 1;
    L11:
        return r0;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public static List<String> d() {
        com.yy.hago.xlog.g.g();
        return g(com.yy.hago.xlog.g.p());
    }

    public static List<String> e(String r0) {
        return g(com.yy.hago.xlog.g.o(r0));
    }

    public static void f(final Function1<List<String>, Unit> r1) {
        com.yy.hago.xlog.g.h(new g(r1));
    }

    private static List<String> g(File[] r8) {
        if (r8 == null) goto L10;
        ArrayList r7 = new ArrayList();     // Catch: Exception -> L11
        long r4 = System.currentTimeMillis() / 1000;     // Catch: Exception -> L11
        com.yy.base.logger.i.d(r8, r7, r4 - 600, r4, 2097152.0f);     // Catch: Exception -> L11
        ArrayList r9 = new ArrayList();     // Catch: Exception -> L11
        Iterator r0 = r7.iterator();     // Catch: Exception -> L11
    L5:
        if (r0.hasNext() == false) goto L8;
        r9.add(((File) r0.next()).getAbsolutePath());     // Catch: Exception -> L11
    L8:
        return r9;
    L10:
        return new ArrayList();
    }

    public static String h(String r8, String r9, String r10, int r11) {
        return com.yy.sdk.crashreport.i.z(r8, r9, com.yy.sdk.crashreport.i.l(System.currentTimeMillis()), com.yy.sdk.crashreport.i.o(), r10, r11);
    }

    private static /* synthetic */ void i(Function1 r0, boolean r1) {
        r0.invoke(g(com.yy.hago.xlog.g.p()));
    }
}
