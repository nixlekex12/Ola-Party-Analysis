package com.yy.im.chatim;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import com.yy.im.module.room.refactor.viewmodel.PrivacyGuideVM;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    private final com.yy.framework.core.k a;

    @Nullable
    private final Bundle b;

    @NotNull
    private final com.yy.im.chatim.ui.c c;

    @NotNull
    private final IMContext d;

    public b(@NotNull com.yy.framework.core.k r2, @Nullable Bundle r3, @NotNull com.yy.im.chatim.ui.c r4, @NotNull com.yy.im.module.room.lifecycle.a r5, @NotNull com.yy.framework.core.ui.dialog.frame.h r6) {
        Intrinsics.checkNotNullParameter(r2, "controller");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "mImLifeEventDispatcher");
        Intrinsics.checkNotNullParameter(r6, "dialogLinkManager");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        IMContext r0 = new IMContext(r2, r4, r5, r6);
        this.d = r0;
        r0.o0(com.yy.im.chatim.data.a.f1010J.a(r3));
        b();
        r0.E0(Lifecycle.Event.ON_CREATE);
    }

    private final void b() {
        long r0 = System.currentTimeMillis();
        this.d.z();
        this.d.u();
        this.d.J();
        this.d.h0();
        this.d.w();
        this.d.k();
        this.d.C();
        this.d.p();
        this.d.o();
        this.d.r();
        this.d.G();
        this.d.T();
        this.d.A();
        this.d.t();
        this.d.y();
        this.d.D();
        this.d.u();
        this.d.I();
        this.d.E();
        this.d.n();
        this.d.X();
        this.d.U();
        this.d.g0();
        this.d.c0();
        this.d.R();
        this.d.getViewModel(PrivacyGuideVM.class);
        com.yy.base.logger.m.l("IMModule", "initViewModel cost " + (System.currentTimeMillis() - r0) + " ms", new Object[0]);
    }

    @NotNull
    public final IMContext a() {
        return this.d;
    }

    public final void c() {
        this.d.m0();
    }

    public final void d() {
        this.d.E0(Lifecycle.Event.ON_PAUSE);
    }

    public final void e() {
        this.d.E0(Lifecycle.Event.ON_START);
    }

    public final void f() {
        this.d.onDestroy();
    }

    public final void g() {
        this.d.E0(Lifecycle.Event.ON_STOP);
    }

    public final void h() {
        this.d.E0(Lifecycle.Event.ON_RESUME);
        this.d.onResume();
    }
}
