package com.yy.hiyo.channel;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.WorldFightingService;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ChannelGameModuleLoader extends com.yy.appbase.core.b {
    public ChannelGameModuleLoader() {
    }

    private static final com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b afterStartupThreeSecond$lambda$0(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new WorldFightingService();
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return afterStartupThreeSecond$lambda$0(r0, r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class, new d());
        return;
    }
}
