package com.yy.hiyo.channel.plugins.teamup;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.plugins.teamup.push.TeamUpNotifyController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class TeamUpModuleLoader extends com.yy.appbase.core.e {
    public TeamUpModuleLoader() {
    }

    private static final TeamUpNotifyController afterStartupFiveSecond$lambda$1(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new TeamUpNotifyController(r1);
    }

    private static final com.yy.hiyo.teamup.base.push.a afterStartupFiveSecond$lambda$2(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.channel.plugins.teamup.push.k();
    }

    private static final m1 afterStartupThreeSecond$lambda$0(com.yy.framework.core.m r0, c0 r1) {
        return new TeamUpGameService();
    }

    public static /* synthetic */ com.yy.hiyo.teamup.base.push.a g(com.yy.framework.core.m r0, c0 r1) {
        return afterStartupFiveSecond$lambda$2(r0, r1);
    }

    public static /* synthetic */ TeamUpNotifyController h(com.yy.framework.core.m r0) {
        return afterStartupFiveSecond$lambda$1(r0);
    }

    public static /* synthetic */ m1 i(com.yy.framework.core.m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$0(r0, r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.r.e}, new int[]{com.yy.framework.core.e.k}, TeamUpNotifyController.class, new o());
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        r0.a(com.yy.hiyo.teamup.base.push.a.class, new p());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        super.afterStartupTenSecond();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        r0.a(m1.class, new n());
    }
}
