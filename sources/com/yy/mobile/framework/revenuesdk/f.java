package com.yy.mobile.framework.revenuesdk;

import android.util.SparseArray;
import androidx.annotation.VisibleForTesting;
import com.yy.mobile.framework.revenuesdk.baseapi.data.i;

/* JADX INFO: loaded from: classes10.dex */
public class f {

    @VisibleForTesting
    public static SparseArray<b> a;

    static {
        a = new SparseArray();
    }

    public static void a(com.yy.mobile.framework.revenuesdk.baseapi.log.a r0) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.a(r0);
    }

    public static synchronized b b(int r6) {
        monitor-enter(f.class);
        b r1 = a.get(r6);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("RevenueSdk", "getRevenue == null,appId = %d", new Object[]{Integer.valueOf(r6)});     // Catch: Throwable -> L9
    L7:
        monitor-exit(f.class);
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    public static synchronized b c(int r6, d r7) {
        monitor-enter(f.class);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("RevenueSdk", "initRevenue: appId = %d", new Object[]{Integer.valueOf(r6)});     // Catch: Throwable -> L17
        if (a.get(r6) == null) goto L20;
        e.a(r6, r7);     // Catch: Throwable -> L17
    L14:
        b r8 = a.get(r6);     // Catch: Throwable -> L17
        monitor-exit(f.class);
        return r8;
    L20:
        c r1 = new c(r6, r7.u());     // Catch: Exception -> L8 Throwable -> L17
        r1.i(r7);     // Catch: Exception -> L8 Throwable -> L17
        i.a().registerDataReceivers(r1);     // Catch: Exception -> L8 Throwable -> L17
        a.put(r6, r1);     // Catch: Throwable -> L17
        goto L14
    L8:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("RevenueSdk", "initRevenue error.", e);     // Catch: Throwable -> L17
        return null;
    L17:
        th = move-exception;
        throw th;
    }
}
