package com.yy.hiyo.ktvtool.service;

import android.view.View;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.ktv.base.g;
import com.yy.hiyo.channel.cbase.module.ktv.base.h;
import com.yy.hiyo.ktvtool.model.record.l;
import com.yy.hiyo.ktvtool.videoktv.RadioKTVController;
import com.yy.webservice.WebEnvSettings;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class KTVService implements com.yy.hiyo.ktvtool.base.service.d {

    @NotNull
    private final j a;

    public KTVService() {
        this.a = k.b(KTVService$mPopularityService$2.INSTANCE);
    }

    private final KTVPopularityService b() {
        return (KTVPopularityService) this.a.getValue();
    }

    @Override // com.yy.hiyo.ktvtool.base.service.d
    @NotNull
    public h As(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull g r3) {
        Intrinsics.checkNotNullParameter(r2, "roomPageContext");
        Intrinsics.checkNotNullParameter(r3, "ktvCallback");
        return new RadioKTVController(r2, r3);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.d
    @NotNull
    public com.yy.hiyo.ktvtool.base.inter.controller.a Ca(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "channelContext");
        return new com.yy.hiyo.ktvtool.space.b(r2);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.d
    public void Fo(long r2) {
        String r3 = UriProvider.u0(Long.valueOf(r2));
        WebEnvSettings r4 = new WebEnvSettings();
        r4.url = r3;
        r4.isShowBackBtn = false;
        r4.isFullScreen = true;
        r4.disablePullRefresh = true;
        r4.usePageTitle = false;
        r4.webViewBackgroundColor = 0;
        r4.webWindowAnimator = false;
        r4.hideLastWindow = false;
        ((h0) ServiceManagerProxy.c().U(h0.class)).loadUrl(r4);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.d
    @NotNull
    public View R4(@NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        return new com.yy.hiyo.ktvtool.ktvworks.page.d(r3, false);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.d
    @NotNull
    public com.yy.hiyo.ktvtool.base.service.c Yg() {
        return b();
    }

    @Override // com.yy.hiyo.ktvtool.base.service.d
    @NotNull
    public com.yy.hiyo.ktvtool.base.inter.controller.b sI(@NotNull ChannelPageContext<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "channelContext");
        return new com.yy.hiyo.ktvtool.b(r2);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.d
    public void ua(@NotNull com.yy.appbase.common.b<Long, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        l.a.p(r2);
    }
}
