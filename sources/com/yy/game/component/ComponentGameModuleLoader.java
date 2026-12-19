package com.yy.game.component;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.g;
import com.yy.hiyo.game.framework.j;
import com.yy.hiyo.game.service.d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ComponentGameModuleLoader extends j {
    public ComponentGameModuleLoader() {
    }

    public static /* synthetic */ d f(m r0, c0 r1) {
        return g(r0, r1);
    }

    private static final d g(m r0, c0 r1) {
        Intrinsics.e(r0);
        return new ComponentGameService(r0);
    }

    @Override // com.yy.hiyo.game.framework.j
    public void a() {
        super.a();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(d.class, new a());
        return;
    }

    @Override // com.yy.hiyo.game.framework.j
    public void e() {
        g.d.d(8, ComponentGameModuleLoader$initModule$1.INSTANCE);
    }
}
