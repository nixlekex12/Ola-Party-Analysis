package com.xiaomi.channel.commonutils.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    private static volatile Handler a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Object f16a = null;
    private static volatile Handler b;

    static {
        f16a = new Object();
    }

    public g() {
    }

    public static Intent a(Context r1, BroadcastReceiver r2, IntentFilter r3, int r4) {
        return a(r1, r2, r3, null, r4);
    }

    public static Intent a(Context r6, BroadcastReceiver r7, IntentFilter r8, String r9, int r10) {
        return a(r6, r7, r8, r9, b(), r10);
    }

    public static Intent a(Context r2, BroadcastReceiver r3, IntentFilter r4, String r5, Handler r6, int r7) {
        if (r2 == null) goto L12;
        if (r3 == null) goto L14;
        if (r4 != null) goto L7;
        return null;
    L7:
        if (Build.VERSION.SDK_INT < 33) goto L11;
        return androidx.core.content.g.a(r2, r3, r4, r5, r6, r7);
    L11:
        return r2.registerReceiver(r3, r4, r5, r6);
    L14:
        return null;
    L12:
        return null;
    }

    public static Handler a() {
        if (b != null) goto L15;
        Object r0 = f16a;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("receiver_task", "\u200bcom.xiaomi.channel.commonutils.android.g", "com.xiaomi.channel.commonutils.android.g#a");     // Catch: Throwable -> L11
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.xiaomi.channel.commonutils.android.g").start();     // Catch: Throwable -> L11
        b = new Handler(r1.getLooper());     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    private static Handler b() {
        if (a != null) goto L15;
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("handle_receiver", "\u200bcom.xiaomi.channel.commonutils.android.g", "com.xiaomi.channel.commonutils.android.g#b");     // Catch: Throwable -> L11
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.xiaomi.channel.commonutils.android.g").start();     // Catch: Throwable -> L11
        a = new Handler(r1.getLooper());     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }
}
