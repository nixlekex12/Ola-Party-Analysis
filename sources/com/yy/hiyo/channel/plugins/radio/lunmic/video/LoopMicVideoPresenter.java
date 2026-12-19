package com.yy.hiyo.channel.plugins.radio.lunmic.video;

import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.seat.LoopMicSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LiveHeartBeatMonitorPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicVideoPresenter extends VideoPresenter {
    private boolean h;
    private long i;
    private long j;

    public LoopMicVideoPresenter() {
    }

    public final void Af(long r5) {
        if (this.h == true) goto L5;
        return;
    L5:
        m.l("LoopMicModule_LoopMicVideoPresenter", "stopRadioLive: " + r5, new Object[0]);
        ((LiveHeartBeatMonitorPresenter) getPresenter(LiveHeartBeatMonitorPresenter.class)).tf(r5);
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Zf(false);
        this.h = false;
        super.vf();
        ((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).Yf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(c r1) {
        pf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = false;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        pf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoPresenter
    public void pf(@NotNull ChannelPageContext<b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.pf(r2);
    }

    public final void wf(long r5) {
        if (r5 == com.yy.appbase.account.b.n()) goto L8;
        if (this.h == false) goto L8;
        Af(com.yy.appbase.account.b.n());
    L8:
        if (r5 > 0) goto L10;
        BasePresenter r6 = getPresenter(StreamAudiencePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r6, "getPresenter(StreamAudiencePresenter::class.java)");
        StreamAudiencePresenter.pg((StreamAudiencePresenter) r6, false, 1, null);
        l.W(e(), false);
        return;
    L10:
        if (r5 != com.yy.appbase.account.b.n()) goto L12;
        yf(r5);
    L13:
        l.W(e(), true);
        return;
    L12:
        zf(r5);
        goto L13
    }

    public final void xf(long r4) {
        if (this.j != r4) goto L5;
        return;
    L5:
        this.i = r4;
        m.l("LoopMicModule_LoopMicVideoPresenter", "resetLastAnchorInfo: " + r4, new Object[0]);
        this.j = r4;
    }

    public final void yf(long r5) {
        if (this.h == false) goto L5;
        return;
    L5:
        m.l("LoopMicModule_LoopMicVideoPresenter", "startRadioLive: " + r5, new Object[0]);
        this.h = true;
        ((LiveHeartBeatMonitorPresenter) getPresenter(LiveHeartBeatMonitorPresenter.class)).sf(r5);
        ((LoopMicSeatPresenter) getPresenter(LoopMicSeatPresenter.class)).rh();
        RadioPage.S0(lf(), false, false, 2, null);
        super.tf();
        ((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).Yf();
    }

    public final void zf(long r4) {
        m.l("LoopMicModule_LoopMicVideoPresenter", "startRadioWatch: " + r4, new Object[0]);
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).lg(r4);
    }
}
