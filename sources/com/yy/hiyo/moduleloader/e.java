package com.yy.hiyo.moduleloader;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.w;
import com.yy.hiyo.mixmodule.z;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class e implements com.yy.hiyo.main.base.a {

    @NotNull
    private final h a;

    public e(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ g0 a(com.yy.framework.core.m r0, c0 r1) {
        return c(r0, r1);
    }

    public static /* synthetic */ w b(com.yy.framework.core.m r0, c0 r1) {
        return e(r0, r1);
    }

    private static final g0 c(com.yy.framework.core.m r0, c0 r1) {
        return p.a.h(r0);
    }

    private final void d() {
        z.m();
        com.yy.hiyo.moduleloader.wrapper.screenshot.a.a();
        com.yy.hiyo.moduleloader.wrapper.wallet.a.b();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(w.class, new d());
        return;
    }

    private static final w e(com.yy.framework.core.m r0, c0 r1) {
        return p.a.g(r0);
    }

    @Override // com.yy.hiyo.main.base.a
    public void afterEnvInit() {
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartup() {
        d();
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartupFiveSecond() {
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartupOneSecond() {
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartupTenSecond() {
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartupThreeSecond() {
        a r0 = p.a;
        this.a.a("com.yy.hiyo.mixmodule.whatsappsticker.WhatsAppStickerModuleLoader", r0.f());
        this.a.a("com.yy.hiyo.search.SearchModuleLoader", new com.yy.hiyo.moduleloader.fakeModules.search.f());
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleDeforeStartup() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(g0.class, new c());
        return;
    }
}
