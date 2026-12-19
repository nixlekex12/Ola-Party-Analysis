package com.yy.hiyo.user.profile.online;

import android.os.Handler;
import com.yy.base.logger.m;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
abstract class b implements Runnable {
    private volatile boolean a;
    private volatile boolean b;

    public b() {
    }

    public final synchronized boolean a() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.a == true) goto L8;
        if (this.b == true) goto L8;
        boolean r0 = true;
    L9:
        monitor-exit(this);
        return r0;
    L8:
        r0 = false;
        goto L9
    }

    protected abstract void b();

    public final boolean c() {
        return this.b;
    }

    public final synchronized boolean d(@NotNull Handler r3, long r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r3, "handler");     // Catch: Throwable -> L13
        if (a() == true) goto L8;
        monitor-exit(this);
        return false;
    L8:
        boolean r5 = r3.postDelayed(this, r4);     // Catch: Throwable -> L13
        if (r5 == false) goto L11;
        this.a = true;     // Catch: Throwable -> L13
        this.b = false;     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return r5;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Runnable
    public void run() {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (this.a == true) goto L6;
    L18:
        m.d("OnlineModel", "HandlerRunnable state is not valid", new Object[0]);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L6:
        if (this.b == true) goto L18;
        Unit r0 = Unit.a;     // Catch: Throwable -> L21
        monitor-exit(this);
        b();
        monitor-enter(this);
        this.a = false;     // Catch: Throwable -> L15
        this.b = true;     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }
}
