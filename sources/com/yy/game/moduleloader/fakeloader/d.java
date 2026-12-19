package com.yy.game.moduleloader.fakeloader;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.j;
import com.yy.hiyo.game.service.r;
import com.yy.hiyo.game.service.y;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends j {
    public d() {
    }

    public static /* synthetic */ y f(m r0, c0 r1) {
        return h(r0, r1);
    }

    public static /* synthetic */ r g(m r0, c0 r1) {
        return i(r0, r1);
    }

    private static final y h(m r0, c0 r1) {
        return new e();
    }

    private static final r i(m r0, c0 r1) {
        return new a();
    }

    @Override // com.yy.hiyo.game.framework.j
    public void e() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(y.class, new b());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L9;
        r1.a(r.class, new c());
        return;
    }
}
