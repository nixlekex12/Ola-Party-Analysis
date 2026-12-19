package com.yy.hiyo.channel.plugins.voiceroom.uncompatible;

import androidx.lifecycle.t;
import com.live.party.R;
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
import com.yy.hiyo.channel.plugins.voiceroom.c;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.UnCompatiblePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends c {
    public b(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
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
        return UnCompatiblePluginPresenter.class;
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b S0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new a(r2, this);
    }

    @NotNull
    protected ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> T0(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        return new UnCompatibleContext(getChannel(), p(), r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> U0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    protected void V0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.m0(r2, r3);
        YYPlaceHolderView r4 = r2.l(R.id.gameContainerHolder);
        if (r4 == null) goto L5;
        ((UnCompatiblePresenter) r3.getPresenter(UnCompatiblePresenter.class)).ta(r4);
    L5:
        ((SeatLocationPresenter) r3.getPresenter(SeatLocationPresenter.class)).lf(U0());
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return S0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return T0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        V0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }
}
