package com.yy.im.chatim;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class OfficialModule {

    @NotNull
    private final com.yy.framework.core.k a;

    @NotNull
    private final kotlin.j b;

    public OfficialModule(@NotNull com.yy.framework.core.k r2, @NotNull final com.yy.im.module.room.refactor.a r3) {
        Intrinsics.checkNotNullParameter(r2, "controller");
        Intrinsics.checkNotNullParameter(r3, "clickVm");
        this.a = r2;
        this.b = kotlin.k.b(new OfficialModule$officialContext$2(this, r3));
        c();
        b().E0(Lifecycle.Event.ON_CREATE);
    }

    public static final /* synthetic */ com.yy.framework.core.k a(OfficialModule r0) {
        return r0.a;
    }

    private final void c() {
        com.yy.base.logger.m.l("IMModule", "initViewModel cost " + (System.currentTimeMillis() - System.currentTimeMillis()) + " ms", new Object[0]);
    }

    @NotNull
    public final OfficialContext b() {
        return (OfficialContext) this.b.getValue();
    }

    public final void d() {
        b().E0(Lifecycle.Event.ON_START);
    }

    public final void e() {
        b().onDestroy();
    }

    public final void f() {
        b().E0(Lifecycle.Event.ON_STOP);
    }

    public final void g() {
        b().E0(Lifecycle.Event.ON_RESUME);
    }
}
