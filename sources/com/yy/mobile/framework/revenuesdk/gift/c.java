package com.yy.mobile.framework.revenuesdk.gift;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static c c;
    private final Handler a;
    private ConcurrentHashMap<String, o> b;

    public c() {
        this.a = new Handler(Looper.getMainLooper());
        this.b = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(o r0, int r1, String r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void b(o r0, Object r1) {
        e(r0, r1);
    }

    public static c c() {
        monitor-enter(c.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        c = new c();     // Catch: Throwable -> L10
    L7:
        monitor-exit(c.class);     // Catch: Throwable -> L10
        return c;
    }

    private static /* synthetic */ void d(o r0, int r1, String r2) {
        r0.onFail(r1, r2);
    }

    private static /* synthetic */ void e(o r0, Object r1) {
        r0.onSuccess(r1);
    }

    public void f(String r3, final int r4, final String r5) {
        final o r0 = this.b.remove(r3);
        if (r0 != null) goto L5;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseStatusUtils", "onCallbackFail--- callback can not find! seq=" + r3, new Object[0]);
        return;
    L5:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L7;
        r0.onFail(r4, r5);
        return;
    L7:
        this.a.post(new b(r0, r4, r5));
    }

    public <T> void g(String r3, final T r4) {
        final o r0 = this.b.remove(r3);
        if (r0 != null) goto L5;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseStatusUtils", "onCallbackSuccess--- callback can not find! seq=" + r3, new Object[0]);
        return;
    L5:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L7;
        r0.onSuccess(r4);
        return;
    L7:
        this.a.post(new a(r0, r4));
    }

    public void h(String r2, o r3) {
        this.b.put(r2, r3);
    }

    @Nullable
    public o i(String r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return this.b.remove(r2);
    }
}
