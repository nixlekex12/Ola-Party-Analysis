package com.yy.hiidostatis.inner.util.hdid;

import android.app.Application;
import android.content.Context;
import android.provider.Settings;
import java.io.File;
import java.io.FileFilter;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    private static Object a;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;

    static {
        a = FileFilter.class;
        b = "!QAZXSW@#E";
        c = "HdSdkBBAUuid";
        f = "hduuid_v1";
    }

    public i() {
    }

    public static String a(Context r6) {
        String r1 = e;
        if (r1 == null) goto L5;
        return r1;
    L5:
        Object r2 = a;
        monitor-enter(r2);
        String r3 = e;     // Catch: Throwable -> L26
        if (r3 == null) goto L11;
        monitor-exit(r2);     // Catch: Throwable -> L26
        return r3;
    L11:
        String r4 = d(b(r6));     // Catch: Throwable -> L26
        String r5 = c(r6);     // Catch: Throwable -> L26
        if (r4 == null) goto L19;
        com.yy.hiidostatis.inner.util.log.c.b(i.class, "uuid from data", new Object[0]);     // Catch: Throwable -> L26
        e = r4;     // Catch: Throwable -> L26
        if (r5 != null) goto L16;
        e(r6, r4);     // Catch: Throwable -> L26
    L16:
        String r7 = e;     // Catch: Throwable -> L26
        monitor-exit(r2);     // Catch: Throwable -> L26
        return r7;
    L19:
        if (r5 == null) goto L23;
        com.yy.hiidostatis.inner.util.log.c.b(i.class, "uuid from setting", new Object[0]);     // Catch: Throwable -> L26
        e = r5;     // Catch: Throwable -> L26
        f(b(r6), e);     // Catch: Throwable -> L26
        String r8 = e;     // Catch: Throwable -> L26
        monitor-exit(r2);     // Catch: Throwable -> L26
        return r8;
    L23:
        com.yy.hiidostatis.inner.util.log.c.b(i.class, "uuid createNew", new Object[0]);     // Catch: Throwable -> L26
        e = UUID.randomUUID().toString().replace("-", "");     // Catch: Throwable -> L26
        f(b(r6), e);     // Catch: Throwable -> L26
        e(r6, e);     // Catch: Throwable -> L26
        String r9 = e;     // Catch: Throwable -> L26
        monitor-exit(r2);     // Catch: Throwable -> L26
        return r9;
    L26:
        th = move-exception;
        throw th;
    }

    private static String b(Context r4) {
        if (d != null) goto L5;
        d = String.format("%s%s%s", new Object[]{r4.getFilesDir().getAbsolutePath(), File.separator, f});
    L5:
        com.yy.hiidostatis.inner.util.log.c.x(i.class, "data uuid path:%s", new Object[]{d});
        return d;
    }

    private static String c(Context r3) {
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(i.class, "getSetting throwable %s", new Object[]{th});
        return null;
    L3:
        if ((r3 instanceof Application) == true) goto L6;
        r3 = r3.getApplicationContext();     // Catch: Throwable -> L10
    L6:
        String r4 = Settings.System.getString(r3.getContentResolver(), c);     // Catch: Throwable -> L10
        if (r4 == null) goto L16;
        return com.yy.hiidostatis.inner.util.cipher.c.d(r4, b);
    L16:
        return null;
    }

    private static String d(String r3) {
        return com.yy.hiidostatis.inner.util.cipher.c.d(com.yy.hiidostatis.inner.util.d.a(r3), b);
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(i.class, "readUUid throwable %s", new Object[]{th});
        return null;
    }

    private static void e(Context r2, String r3) {
        if (com.yy.hiidostatis.inner.util.a.a(r2, "android.permission.WRITE_SETTINGS") == false) goto L15;
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(i.class, "saveSetting throwable %s", new Object[]{th});
        return;
    L5:
        if ((r2 instanceof Application) == true) goto L8;
        r2 = r2.getApplicationContext();     // Catch: Throwable -> L10
    L8:
        Settings.System.putString(r2.getContentResolver(), c, com.yy.hiidostatis.inner.util.cipher.c.f(r3, b));     // Catch: Throwable -> L10
        return;
    }

    private static void f(String r2, String r3) {
        com.yy.hiidostatis.inner.util.d.b(r2, com.yy.hiidostatis.inner.util.cipher.c.f(r3, b));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(i.class, "saveUUid throwable %s", new Object[]{th});
    }
}
