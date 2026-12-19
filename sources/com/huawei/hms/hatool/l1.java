package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l1 {
    public static j1 a;

    public static synchronized j1 a() {
        monitor-enter(l1.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = o1.c().b();     // Catch: Throwable -> L10
    L7:
        j1 r1 = a;     // Catch: Throwable -> L10
        monitor-exit(l1.class);
        return r1;
    }

    public static void a(int r1, String r2, LinkedHashMap<String, String> r3) {
        if (a() != null) goto L5;
        return;
    L5:
        if (w0.b().a() == true) goto L7;
        return;
    L7:
        if (r1 == 1) goto L11;
        if (r1 == 0) goto L11;
        y.d("hmsSdk", "Data type no longer collects range.type: " + r1);
        return;
    L11:
        a.a(r1, r2, r3);
    }

    @Deprecated
    public static void a(Context r1, String r2, String r3) {
        if (a() == null) goto L6;
        a.a(r1, r2, r3);
        return;
    }

    public static boolean b() {
        return o1.c().a();
    }

    public static void c() {
        if (a() != null) goto L5;
        return;
    L5:
        if (w0.b().a() == false) goto L9;
        a.a(-1);
        return;
    }
}
