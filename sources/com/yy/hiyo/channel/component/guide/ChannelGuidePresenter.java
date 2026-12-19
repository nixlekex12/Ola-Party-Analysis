package com.yy.hiyo.channel.component.guide;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private int h;

    public ChannelGuidePresenter() {
        this.h = 3;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r3 instanceof q2) == false) goto L8;
        r2 r4 = ((q2) r3).a();
        if (r4 == null) goto L9;
        this.h = r4.u1;
        return;
    L9:
        return;
    }

    public final boolean jf() {
        e0 r0 = getChannel();
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L9;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L9;
        int r3 = r2.mode;
    L10:
        int r4 = d1.l("key_channel_open_list_count", 0);
        if (r4 != 0) goto L13;
    L14:
        if (r3 <= 1) goto L16;
        return true;
    L16:
        return false;
    L13:
        if ((r4 + 1) != this.h) goto L16;
    L9:
        r3 = 1;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
