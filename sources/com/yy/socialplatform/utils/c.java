package com.yy.socialplatform.utils;

import android.content.Context;
import android.text.TextUtils;
import com.vk.sdk.VKSdk;
import com.yy.base.logger.m;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static volatile boolean a;

    static {
    }

    private static Integer a(Context r3, String r4) {
        int r5 = r3.getResources().getIdentifier(r4, "integer", r3.getPackageName());
        return Integer.valueOf(r3.getResources().getInteger(r5));
    L6:
        return 0;
    }

    private static String b(Context r3, String r4, String r5) {
        String r6 = r3.getString(r3.getResources().getIdentifier(r4, "string", r3.getPackageName()));     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r6) == false) goto L7;
        return r5;
    L7:
        return r6;
    L12:
        return r5;
    }

    public static synchronized void c(Context r11) {
        monitor-enter(c.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (a == false) goto L9;
        monitor-exit(c.class);
        return;
    L9:
        a = true;     // Catch: Throwable -> L15
        int r2 = a(r11, "com_vk_sdk_AppId").intValue();     // Catch: Exception -> L12 Throwable -> L15
        String r3 = b(r11, "com_vk_sdk_ApiVersion", "5.21");     // Catch: Exception -> L12 Throwable -> L15
        int r5 = VKSdk.a;     // Catch: Exception -> L12 Throwable -> L15
        Method r4 = VKSdk.class.getDeclaredMethod("initialize", new Class[]{Context.class, Integer.TYPE, String.class});     // Catch: Exception -> L12 Throwable -> L15
        r4.setAccessible(true);     // Catch: Exception -> L12 Throwable -> L15
        r4.invoke(null, new Object[]{r11, Integer.valueOf(r2), r3});     // Catch: Exception -> L12 Throwable -> L15
        m.o();     // Catch: Exception -> L12 Throwable -> L15
    L13:
        monitor-exit(c.class);
        return;
    L12:
        m.o();     // Catch: Throwable -> L15
        goto L13
    }
}
