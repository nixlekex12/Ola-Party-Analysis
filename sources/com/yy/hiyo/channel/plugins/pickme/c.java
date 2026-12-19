package com.yy.hiyo.channel.plugins.pickme;

import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.yy.appbase.common.FacePoint;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.pickme.seat.PickMeFollowBubblePresenter;
import com.yy.hiyo.channel.plugins.pickme.seat.PickMeSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.yy.hiyo.channel.plugins.voiceroom.c {
    public c(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return PickMePresenter.class;
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b S0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new b(r2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> T0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    public boolean U0() {
        return true;
    }

    protected void V0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.l0(r2, r3);
        SeatFollowPresenter r4 = (SeatFollowPresenter) r3.getPresenter(SeatFollowPresenter.class);
    }

    protected void X0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.m0(r2, r3);
        r3.getPresenter(PickMePresenter.class);
        if (U0() == false) goto L6;
        ((SeatLocationPresenter) r3.getPresenter(SeatLocationPresenter.class)).lf(T0());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return S0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, PickMeSeatPresenter.class), o.a(SeatFollowPresenter.class, PickMeFollowBubblePresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        V0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        X0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.g();
    }
}
