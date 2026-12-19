package com.duowan.hiyo.furniture;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.yy.appbase.core.a {
    public b() {
    }

    public static /* synthetic */ com.duowan.hiyo.furniture.base.c g(m r0, c0 r1) {
        return h(r0, r1);
    }

    private static final com.duowan.hiyo.furniture.base.c h(m r0, c0 r1) {
        Intrinsics.checkNotNullParameter(r0, "env");
        return new FurnitureService(r0);
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.duowan.hiyo.furniture.base.c.class, new a());
        return;
    }
}
