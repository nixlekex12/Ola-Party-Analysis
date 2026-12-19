package com.hago.android.discover;

import com.hago.android.discover.modules.square.MasterSquareController;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DiscoverModuleLoader extends com.yy.appbase.core.a {

    @NotNull
    private final kotlin.j a;

    public DiscoverModuleLoader() {
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, DiscoverModuleLoader$serviceManager$2.INSTANCE);
    }

    public static /* synthetic */ q g(com.yy.framework.core.m r0, c0 r1) {
        return j(r0, r1);
    }

    private final c0 getServiceManager() {
        return (c0) this.a.getValue();
    }

    public static /* synthetic */ com.hago.android.discover.modules.olddiscover.a h(com.yy.framework.core.m r0) {
        return n(r0);
    }

    public static /* synthetic */ MasterSquareController i(com.yy.framework.core.m r0) {
        return l(r0);
    }

    private static final q j(com.yy.framework.core.m r0, c0 r1) {
        return new DiscoverService();
    }

    private final void k() {
        ((com.yy.framework.service.d) getServiceManager().U(com.yy.framework.service.d.class)).a0(new int[]{f.a.b()}, null, MasterSquareController.class, new e());
    }

    private static final MasterSquareController l(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new MasterSquareController(r2);
    }

    private final void m() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.i.a}, null, com.hago.android.discover.modules.olddiscover.a.class, new c());
    }

    private static final com.hago.android.discover.modules.olddiscover.a n(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.hago.android.discover.modules.olddiscover.a(r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        getServiceManager().a(q.class, new d());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        ((q) getServiceManager().U(q.class)).xf();
        m();
        k();
    }
}
