package com.yy.hiyo.channel.plugins.radio.lunmic;

import androidx.lifecycle.d0;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.bottom.AnchorLoopMicTabPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.notice.LoopMicNoticePresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.preview.AnchorPreviewPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.roomfollow.LoopMicRoomFollowPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.seat.LoopMicSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.video.LoopMicThemePresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.video.LoopMicVideoPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.t;
import com.yy.hiyo.channel.plugins.radio.video.RadioThemePresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LiveHeartBeatMonitorPresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioNoticePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import defpackage.LoopMicLiveHeartBeatPresenter;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends t {
    public g(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    private final boolean p1() {
        m1 r0 = getChannel().T2().g6().getSeatByIndex(1);
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.b != com.yy.appbase.account.b.n()) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.t, com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return LoopMicPresenter.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.radio.t, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        if (((ChannelPageContext) r()).Eb(AnchorPreviewPresenter.class) == false) goto L9;
        if (((AnchorPreviewPresenter) ((ChannelPageContext) r()).getPresenter(AnchorPreviewPresenter.class)).Bf() == false) goto L9;
        ((AnchorPreviewPresenter) ((ChannelPageContext) r()).getPresenter(AnchorPreviewPresenter.class)).Jf();
        return true;
    L9:
        return super.K();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.t
    protected boolean V0() {
        if (p1() == false) goto L6;
        O();
        return true;
    L6:
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.t
    protected void d1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.d1(r2, r3);
        r3.getPresenter(AnchorLoopMicTabPresenter.class);
        r3.getPresenter(ILunMicPresenter.class);
        r3.getPresenter(LoopMicSeatPresenter.class);
        r3.getPresenter(LoopMicRoomFollowPresenter.class);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.t, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        Map<Class<? extends d0>, Class<? extends d0>> r0 = super.k();
        Intrinsics.checkNotNullExpressionValue(r0, "super.createPresenterClassInterceptor()");
        return j0.o(r0, j0.k(new Pair[]{o.a(RadioNewPresenter.class, LoopMicPreLoadPresenter.class), o.a(VideoPresenter.class, LoopMicVideoPresenter.class), o.a(RadioThemePresenter.class, LoopMicThemePresenter.class), o.a(RadioPresenter.class, LoopMicPresenter.class), o.a(LiveHeartBeatMonitorPresenter.class, LoopMicLiveHeartBeatPresenter.class), o.a(RadioNoticePresenter.class, LoopMicNoticePresenter.class), o.a(RadioSeatPresenter.class, LoopMicSeatPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.t, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        d1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.t, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.i();
    }
}
