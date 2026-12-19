package com.yy.hiyo.newhome.homgdialog.gold;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.coins.base.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    private final h a;

    @Nullable
    private a b;

    @NotNull
    private final Runnable c;

    public c(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "dialogLinkManager");
        this.a = r2;
        this.c = new b(this);
    }

    public static /* synthetic */ void a(c r0) {
        c(r0);
    }

    private static final void c(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.a();
    }

    private final void d(int r3) {
        if (this.a.m() == false) goto L5;
        return;
    L5:
        h r0 = this.a;
        a r1 = new a(r3);
        this.b = r1;
        r0.x(r1);
        u.X(this.c, 2000);
    }

    public final void b() {
        if (com.yy.appbase.account.b.r() == false) goto L5;
        return;
    L5:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L8;
        h5 r1 = (h5) r0;
    L9:
        if (r1 != null) goto L12;
        return;
    L12:
        if (r1.a().l().a() == false) goto L19;
        g r2 = (g) ServiceManagerProxy.getService(g.class);
        if (r2 == null) goto L20;
        int r3 = r2.D9();
        if (r3 <= 0) goto L21;
        d(r3);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L8:
        r1 = null;
        goto L9
    }
}
