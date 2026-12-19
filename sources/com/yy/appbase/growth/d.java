package com.yy.appbase.growth;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends e {

    @Nullable
    private volatile AbsExperiment d;

    public static final class a {
    }

    public d() {
    }

    private final boolean n() {
        if (s() == true) goto L6;
        return false;
    L6:
        if (o() == true) goto L8;
        return false;
    L8:
        if (v() == true) goto L10;
        return false;
    L10:
        if (y() == false) goto L15;
        return true;
    L15:
        return false;
    }

    private final boolean o() {
        if (t() == false) goto L5;
        boolean r0 = g();
    L6:
        com.yy.base.logger.m.l(f(), "check account pass: " + r0, new Object[0]);
        return r0;
    L5:
        r0 = true;
        goto L6
    }

    private final boolean v() {
        q();
        return true;
    }

    @NotNull
    protected abstract AbsExperiment p();

    @Nullable
    protected a q() {
        return null;
    }

    @Nullable
    public final AbsExperiment r() {
        if (this.d != null) goto L22;
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L6:
        if (this.d == null) goto L8;
    L15:
        Unit r0 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(this);
        goto L22
    L8:
        if (n() == false) goto L15;
        AbsExperiment r1 = p();     // Catch: Throwable -> L18
        r1.O(this);     // Catch: Throwable -> L18
        if (r1.b() != null) goto L14;
        com.yy.appbase.abtest.j<?> r2 = b();     // Catch: Throwable -> L18
        if (r2 == null) goto L14;
        r1.a(r2);     // Catch: Throwable -> L18
    L14:
        com.yy.base.logger.m.l(f(), "createExperiment: " + r1.getClass().getName(), new Object[0]);     // Catch: Throwable -> L18
        this.d = r1;     // Catch: Throwable -> L18
    L22:
        return this.d;
    }

    protected abstract boolean s();

    public abstract boolean t();

    public final boolean u() {
        if (this.d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean w() {
        return false;
    }

    protected void x() {
    }

    protected abstract boolean y();

    public final void z() {
        com.yy.base.logger.m.l(f(), "recycle creator", new Object[0]);
        if (this.d == null) goto L12;
        monitor-enter(this);
        this.d = null;     // Catch: Throwable -> L9
        Unit r0 = Unit.a;     // Catch: Throwable -> L9
        monitor-exit(this);
    L9:
        th = move-exception;
        throw th;
    L12:
        x();
    }
}
