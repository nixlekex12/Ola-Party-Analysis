package com.yy.hiyo.channel.plugins.radio.paidlive;

import android.view.View;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PaidLiveTopRankEntryPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {
    public PaidLiveTopRankEntryPresenter() {
    }

    public static final /* synthetic */ void jf(PaidLiveTopRankEntryPresenter r0) {
        r0.xe();
    }

    private final void xe() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.I0();
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 0;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        new OnPaidLiveChangedListener((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), new PaidLiveTopRankEntryPresenter$setContainer$1(r4, this));
    }
}
