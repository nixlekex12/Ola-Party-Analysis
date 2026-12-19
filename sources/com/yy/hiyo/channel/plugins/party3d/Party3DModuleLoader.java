package com.yy.hiyo.channel.plugins.party3d;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.channel.plugins.party3d.anchoract.Party3dAnchorActService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3DModuleLoader extends com.yy.appbase.core.a {

    @NotNull
    private final kotlin.j a;

    public Party3DModuleLoader() {
        this.a = kotlin.k.b(Party3DModuleLoader$party3dAnchorActService$2.INSTANCE);
    }

    public static /* synthetic */ anchoract.a g(Party3DModuleLoader r0, com.yy.framework.core.m r1, c0 r2) {
        return h(r0, r1, r2);
    }

    private static final anchoract.a h(Party3DModuleLoader r0, com.yy.framework.core.m r1, c0 r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return r0.i();
    }

    private final Party3dAnchorActService i() {
        return (Party3dAnchorActService) this.a.getValue();
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupFiveSecond();
        ServiceManagerProxy.c().a(anchoract.a.class, new b(this));
    }
}
