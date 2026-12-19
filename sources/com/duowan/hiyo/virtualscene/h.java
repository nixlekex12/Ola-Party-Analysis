package com.duowan.hiyo.virtualscene;

import com.duowan.hiyo.virtualscene.dfm.VirtualDFMLoadingController;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.yy.appbase.core.d {
    public h() {
    }

    public static /* synthetic */ VirtualDFMLoadingController g(m r0) {
        return k(r0);
    }

    public static /* synthetic */ com.duowan.hiyo.virtualscene.base.d h(m r0, c0 r1) {
        return i(r0, r1);
    }

    private static final com.duowan.hiyo.virtualscene.base.d i(m r0, c0 r1) {
        Intrinsics.checkNotNullParameter(r0, "env");
        return new VirtualSceneService(r0);
    }

    private final void j() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.a0}, null, VirtualDFMLoadingController.class, new g());
    }

    private static final VirtualDFMLoadingController k(m r1) {
        Intrinsics.e(r1);
        return new VirtualDFMLoadingController(r1);
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.duowan.hiyo.virtualscene.base.d.class, new f());
    L5:
        j();
    }
}
