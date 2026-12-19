package com.yy.hiyo.mixmodule.windowconfig;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public static /* synthetic */ void a() {
        c();
    }

    private static final void c() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L5;
        boolean r1 = ((q2) r0).a().d0;
    L6:
        h0.a r2 = new h0.a();
        if (r1 == false) goto L9;
        r2.c(true);
    L10:
        AbstractWindow.mWindowConfigure = r2.a();
        return;
    L9:
        r2.c(false);
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    public final void b() {
        u.q(new a());
    }
}
