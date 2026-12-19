package com.yy.hiyo.channel.component.channellist;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.component.channellist.ui.PartyDataModel;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ChannelDrawerModuleLoader extends com.yy.appbase.core.d {
    public ChannelDrawerModuleLoader() {
    }

    private static final com.yy.hiyo.channel.cbase.widget.c afterStartup$lambda$0(m r0, c0 r1) {
        return new e();
    }

    public static /* synthetic */ com.yy.hiyo.channel.cbase.widget.c g(m r0, c0 r1) {
        return afterStartup$lambda$0(r0, r1);
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        ServiceManagerProxy.c().a(com.yy.hiyo.channel.cbase.widget.c.class, new a());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        PartyDataModel.c.b();
    }
}
