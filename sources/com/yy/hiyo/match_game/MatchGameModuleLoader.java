package com.yy.hiyo.match_game;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class MatchGameModuleLoader extends com.yy.appbase.core.b {
    public MatchGameModuleLoader() {
    }

    private static final com.yy.hiyo.match_game.base.service.a afterStartupFiveSecond$lambda$0(com.yy.framework.core.m r0, c0 r1) {
        return new m();
    }

    public static /* synthetic */ MatchGameController g(com.yy.framework.core.m r0) {
        return registerTeamUpListController$lambda$1(r0);
    }

    public static /* synthetic */ com.yy.hiyo.match_game.base.service.a h(com.yy.framework.core.m r0, c0 r1) {
        return afterStartupFiveSecond$lambda$0(r0, r1);
    }

    private final void registerTeamUpListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.n.a}, null, MatchGameController.class, new c());
    }

    private static final MatchGameController registerTeamUpListController$lambda$1(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new MatchGameController(r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.match_game.base.service.a.class, new b());
    L5:
        registerTeamUpListController();
    }
}
