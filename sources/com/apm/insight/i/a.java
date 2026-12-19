package com.apm.insight.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.apm.insight.runtime.s;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile UUID a = null;
    private static String b = "";

    static {
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    private a(Context r4) {
        if (a == null) goto L5;
        return;
    L5:
        monitor-enter(a.class);
    L23:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L21;
        String r2 = null;
        String r1 = s.a().a(null);     // Catch: Throwable -> L23
        if (r1 == null) goto L31;
        a = UUID.fromString(r1);     // Catch: Throwable -> L23
        goto L21
    L31:
        r2 = Settings.Secure.getString(r4.getContentResolver(), "android_id");     // Catch: Throwable -> L14
    L29:
        if (r2 == null) goto L18;
        UUID r5 = UUID.nameUUIDFromBytes(r2.getBytes("utf8"));     // Catch: Throwable -> L27
    L17:
        a = r5;     // Catch: Throwable -> L27
        goto L33
    L18:
        r5 = UUID.randomUUID();     // Catch: Throwable -> L27
    L33:
        s.a().c(a.toString());     // Catch: Throwable -> L28
    L21:
        monitor-exit(a.class);     // Catch: Throwable -> L23
    }

    public static synchronized String a(Context r2) {
        monitor-enter(a.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(b) == false) goto L9;
        UUID r3 = new a(r2).a();     // Catch: Throwable -> L12
        if (r3 == null) goto L9;
        b = r3.toString();     // Catch: Throwable -> L12
    L9:
        String r4 = b;     // Catch: Throwable -> L12
        monitor-exit(a.class);
        return r4;
    }

    public UUID a() {
        return a;
    }
}
