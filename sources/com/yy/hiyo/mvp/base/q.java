package com.yy.hiyo.mvp.base;

import androidx.lifecycle.Lifecycle;
import com.yy.base.utils.d1;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends androidx.lifecycle.o {
    public q(@NotNull androidx.lifecycle.n r2) {
        Intrinsics.checkNotNullParameter(r2, "provider");
        super(r2);
    }

    private static final void A(q r1, androidx.lifecycle.m r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$observer");
        super.c(r2);
    }

    private static final void B(q r1, Lifecycle.State r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$state");
        super.o(r2);
    }

    public static /* synthetic */ void q(q r0, androidx.lifecycle.m r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void r(q r0, Lifecycle.State r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void s(q r0, Lifecycle.Event r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void t(q r0, androidx.lifecycle.m r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void u(q r0, Lifecycle.State r1) {
        B(r0, r1);
    }

    private static final void v(q r1, androidx.lifecycle.m r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$observer");
        super.a(r2);
    }

    private static final void w(q r1, Lifecycle.Event r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$event");
        super.h(r2);
    }

    private final boolean x() {
        if (b() != Lifecycle.State.DESTROYED) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean y() {
        return d1.g("livedata_event_intercept", true);
    }

    private static final void z(q r1, Lifecycle.State r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$state");
        super.j(r2);
    }

    @Override // androidx.lifecycle.o, androidx.lifecycle.Lifecycle
    public void a(@NotNull final androidx.lifecycle.m r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        if (x() == false) goto L9;
        if (y() == false) goto L9;
        com.yy.base.logger.m.d("MainThreadLifecycleRegistry", "addObserver " + r3, new Object[0]);
        return;
    L9:
        if (com.yy.base.taskexecutor.u.O() == true) goto L11;
        com.yy.base.taskexecutor.u.W(new n(this, r3));
        return;
    L11:
        super.a(r3);
    }

    @Override // androidx.lifecycle.o, androidx.lifecycle.Lifecycle
    public void c(@NotNull final androidx.lifecycle.m r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        if (com.yy.base.taskexecutor.u.O() == true) goto L5;
        com.yy.base.taskexecutor.u.W(new l(this, r2));
        return;
    L5:
        super.c(r2);
    }

    @Override // androidx.lifecycle.o
    public void h(@NotNull final Lifecycle.Event r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (x() == false) goto L9;
        if (y() == false) goto L9;
        com.yy.base.logger.m.d("MainThreadLifecycleRegistry", "handleLifecycleEvent " + r3, new Object[0]);
        return;
    L9:
        if (com.yy.base.taskexecutor.u.O() == true) goto L11;
        com.yy.base.taskexecutor.u.W(new p(this, r3));
        return;
    L11:
        super.h(r3);
    }

    @Override // androidx.lifecycle.o
    @Deprecated
    public void j(@NotNull final Lifecycle.State r3) {
        Intrinsics.checkNotNullParameter(r3, "state");
        if (x() == false) goto L9;
        if (y() == false) goto L9;
        com.yy.base.logger.m.d("MainThreadLifecycleRegistry", "markState " + r3, new Object[0]);
        return;
    L9:
        if (com.yy.base.taskexecutor.u.O() == true) goto L11;
        com.yy.base.taskexecutor.u.W(new m(this, r3));
        return;
    L11:
        super.j(r3);
    }

    @Override // androidx.lifecycle.o
    public void o(@NotNull final Lifecycle.State r3) {
        Intrinsics.checkNotNullParameter(r3, "state");
        if (x() == false) goto L9;
        if (y() == false) goto L9;
        com.yy.base.logger.m.d("MainThreadLifecycleRegistry", "setCurrentState " + r3, new Object[0]);
        return;
    L9:
        if (com.yy.base.taskexecutor.u.O() == true) goto L11;
        com.yy.base.taskexecutor.u.W(new o(this, r3));
        return;
    L11:
        super.o(r3);
    }
}
