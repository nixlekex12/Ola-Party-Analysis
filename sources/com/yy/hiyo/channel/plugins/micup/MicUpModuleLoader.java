package com.yy.hiyo.channel.plugins.micup;

import androidx.annotation.Keep;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.plugins.micup.songrepo.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public final class MicUpModuleLoader extends com.yy.appbase.core.a {
    public MicUpModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.micup.result.m g(com.yy.framework.core.m r0) {
        return registerChannelMicUpResultWindowController$lambda$0(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.micup.guide.g h(com.yy.framework.core.m r0) {
        return registerChannelMicUpGuideWindowController$lambda$1(r0);
    }

    public static /* synthetic */ n i(com.yy.framework.core.m r0) {
        return registerChannelSongRepoController$lambda$2(r0);
    }

    private final void registerChannelMicUpGuideWindowController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.plugins.micup.common.a.c}, null, com.yy.hiyo.channel.plugins.micup.guide.g.class, new c());
    }

    private static final com.yy.hiyo.channel.plugins.micup.guide.g registerChannelMicUpGuideWindowController$lambda$1(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.channel.plugins.micup.guide.g(r1);
    }

    private final void registerChannelMicUpResultWindowController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.plugins.micup.common.a.a, com.yy.hiyo.channel.plugins.micup.common.a.b}, null, com.yy.hiyo.channel.plugins.micup.result.m.class, new d());
    }

    private static final com.yy.hiyo.channel.plugins.micup.result.m registerChannelMicUpResultWindowController$lambda$0(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.channel.plugins.micup.result.m(r1);
    }

    private final void registerChannelSongRepoController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.cbase.d.m}, null, n.class, new b());
    }

    private static final n registerChannelSongRepoController$lambda$2(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new n(r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        registerChannelMicUpResultWindowController();
        registerChannelMicUpGuideWindowController();
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupOneSecond();
        registerChannelSongRepoController();
    }
}
