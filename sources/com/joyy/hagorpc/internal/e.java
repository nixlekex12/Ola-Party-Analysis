package com.joyy.hagorpc.internal;

import android.os.Handler;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e implements com.joyy.hagorpc.d {

    @NotNull
    private final String a;
    private volatile long b;
    private long c;
    private long d;

    @Nullable
    private Runnable e;

    @Nullable
    private Runnable f;
    private int g;

    @NotNull
    private final Handler h;

    public e(long r3) {
        this.a = "FrequencyExecutorImp";
        this.b = r3;
        com.yy.base.taskexecutor.hook.b r4 = new com.yy.base.taskexecutor.hook.b("rpc_frequency_thread", "\u200bcom.joyy.hagorpc.internal.FrequencyExecutorImp", "com.joyy.hagorpc.internal.FrequencyExecutorImp#<init>");
        com.yy.base.taskexecutor.hook.f.h(r4, "\u200bcom.joyy.hagorpc.internal.FrequencyExecutorImp").start();
        this.h = new Handler(r4.getLooper());
    }

    public static /* synthetic */ void b(e r0) {
        c(r0);
    }

    private static final void c(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d();
    }

    private final synchronized void d() {
        monitor-enter(this);
        this.c = SystemClock.uptimeMillis();     // Catch: Throwable -> L8
        Runnable r0 = this.e;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        this.h.post(r0);     // Catch: Throwable -> L8
        this.e = null;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final synchronized void e(long r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.b == r4) goto L9;
        this.b = r4;     // Catch: Throwable -> L11
        Runnable r5 = this.f;     // Catch: Throwable -> L11
        if (r5 == null) goto L8;
        this.h.removeCallbacks(r5);     // Catch: Throwable -> L11
    L8:
        d();     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
    }

    @Override // com.joyy.hagorpc.d
    public void a(long r4) {
        if (this.b == r4) goto L6;
        e(r4);
        return;
    }

    @Override // com.joyy.hagorpc.d
    public synchronized void execute(@NotNull Runnable r11) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r11, "task");     // Catch: Throwable -> L40
        if (this.b > 0) goto L8;
        this.h.post(r11);     // Catch: Throwable -> L40
        monitor-exit(this);
        return;
    L8:
        this.e = r11;     // Catch: Throwable -> L40
        long r0 = this.b;     // Catch: Throwable -> L40
        long r4 = SystemClock.uptimeMillis();     // Catch: Throwable -> L40
        long r6 = this.c;     // Catch: Throwable -> L40
        long r8 = r4 - r6;     // Catch: Throwable -> L40
        if (r4 > 0) goto L11;
    L26:
        this.d = 0;     // Catch: Throwable -> L40
        r0 = 0;
    L27:
        Runnable r12 = this.f;     // Catch: Throwable -> L40
        if (r12 == null) goto L31;
        if (r12 == null) goto L33;
        this.h.removeCallbacks(r12);     // Catch: Throwable -> L40
    L33:
        if (r0 <= 0) goto L37;
        this.g++;     // Catch: Throwable -> L40
        Runnable r13 = this.f;     // Catch: Throwable -> L40
        if (r13 == null) goto L38;
        this.h.postDelayed(r13, r0);     // Catch: Throwable -> L40
    L38:
        monitor-exit(this);
        return;
    L37:
        d();     // Catch: Throwable -> L40
        goto L38
    L31:
        this.f = new d(this);     // Catch: Throwable -> L40
        goto L33
    L11:
        if (r6 <= 0) goto L26;
        if (r8 < 0) goto L26;
        if (r8 >= r0) goto L26;
        if (r8 <= 0) goto L18;
        long r5 = r0 - r8;     // Catch: Throwable -> L40
    L22:
        if (r5 > r0) goto L25;
        r0 = r5;
    L25:
        this.d = r0;     // Catch: Throwable -> L40
        goto L27
    L18:
        if (r8 != 0) goto L20;
        r5 = r0;
        goto L22
    L20:
        r5 = 0;
    L40:
        th = move-exception;
        throw th;
    }
}
