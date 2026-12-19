package com.xiaomi.channel.commonutils.android;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.push.z;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    private static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f17a;

    static {
    }

    public static int a() {
        Class<?> r0 = a(null, "miui.os.Build");     // Catch: Exception -> L12
        if (r0.getField("IS_STABLE_VERSION").getBoolean(null) == false) goto L6;
        return 3;
    L6:
        if (r0.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) == false) goto L10;
        return 2;
    L10:
        return 1;
    L12:
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Context m184a() {
        return a;
    }

    public static Class<?> a(Context r5, String r6) {
        if (r6 == null) goto L20;
        if (r6.trim().length() == 0) goto L20;
        if (r5 == null) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == true) goto L11;
    L24:
        return Class.forName(r6);
    L16:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("loadClass fail hasContext= %s, errMsg = %s", new Object[]{Boolean.valueOf(r2), th.getLocalizedMessage()}));
        throw new ClassNotFoundException("loadClass fail ", th);
    L11:
        if (Build.VERSION.SDK_INT < 29) goto L24;
        return r5.getClassLoader().loadClass(r6);
    L8:
        r2 = false;
    L20:
        throw new ClassNotFoundException("class is empty");
    }

    public static void a(Context r0) {
        a = r0.getApplicationContext();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m185a() {
        return TextUtils.equals((String) z.a("android.os.SystemProperties", "get", new Object[]{"sys.boot_completed"}), "1");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m186a(Context r1) {
        if ((r1.getApplicationInfo().flags & 2) == 0) goto L13;
        return true;
    L13:
        return false;
    L8:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return false;
    }
}
