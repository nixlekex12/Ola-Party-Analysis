package com.duowan.sword.plugin.trace.tracer;

import android.content.Context;
import androidx.annotation.CallSuper;
import com.duowan.sword.plugin.h;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements h {
    private volatile boolean a;

    public g() {
    }

    @Override // com.duowan.sword.plugin.h
    public void a(Context r1, boolean r2) {
    }

    public boolean d() {
        com.duowan.sword.plugin.d r0 = t.f;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.d();
    }

    @CallSuper
    protected void e() {
        s.f("Tracer", "[onAlive] %s", new Object[]{getClass().getName()});
    }

    public final synchronized void f() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.a == false) goto L6;
        this.a = false;     // Catch: Throwable -> L8
        g();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    @CallSuper
    protected void g() {
        s.f("Tracer", "[onDead] %s", new Object[]{getClass().getName()});
    }

    public final synchronized void h() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.a == true) goto L6;
        this.a = true;     // Catch: Throwable -> L8
        e();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }
}
