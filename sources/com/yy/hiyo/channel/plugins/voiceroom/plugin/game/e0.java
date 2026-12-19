package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.seat.followbubble.GameFollowBubblePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class e0 extends com.yy.hiyo.channel.plugins.voiceroom.c {
    public e0(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void S0(e0 r0, com.yy.hiyo.channel.cbase.k r1, Boolean r2) {
        Z0(r0, r1, r2);
    }

    public static /* synthetic */ void T0(e0 r0, Function1 r1, Boolean r2) {
        d1(r0, r1, r2);
    }

    private static final void Z0(e0 r0, com.yy.hiyo.channel.cbase.k r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        super.C(r1);
    }

    private static final void d1(e0 r0, Function1 r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        super.T(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void C(@Nullable final com.yy.hiyo.channel.cbase.k r3) {
        ((RoomGamePresenter) ((ChannelPageContext) r()).getPresenter(RoomGamePresenter.class)).Xf(new d0(this, r3));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return RoomGamePresenter.class;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean J() {
        return ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).isPlaying();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void T(@Nullable final Function1<? super Boolean, Unit> r3) {
        ((RoomGamePresenter) ((ChannelPageContext) r()).getPresenter(RoomGamePresenter.class)).Xf(new c0(this, r3));
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b U0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new l0(r2, this);
    }

    @NotNull
    protected ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> V0(@NotNull ChannelPluginData r3) {
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        return new RoomGameContext(getChannel(), p());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public androidx.lifecycle.t<Map<Long, FacePoint>> X0() {
        androidx.lifecycle.t<Map<Long, FacePoint>> r0 = ((RoomGamePresenter) ((ChannelPageContext) r()).getPresenter(RoomGamePresenter.class)).bg();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).gameRelSeatMapLocation");
        return r0;
    }

    public boolean a1() {
        return true;
    }

    protected void b1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.m0(r3, r4);
        YYPlaceHolderView r5 = r3.l(R.id.gameContainerHolder);
        if (r5 == null) goto L5;
        ((RoomGamePresenter) r4.getPresenter(RoomGamePresenter.class)).ta(r5);
    L5:
        ((ProfileCardPresenter) r4.getPresenter(ProfileCardPresenter.class)).yf((com.yy.hiyo.channel.component.profile.profilecard.base.r) r4.getPresenter(RoomGamePresenter.class));
        SeatFollowPresenter r6 = (SeatFollowPresenter) r4.getPresenter(SeatFollowPresenter.class);
        if (a1() == false) goto L9;
        ((SeatLocationPresenter) r4.getPresenter(SeatLocationPresenter.class)).lf(X0());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return U0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return V0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends androidx.lifecycle.d0>, Class<? extends androidx.lifecycle.d0>> k() {
        return kotlin.collections.j0.o(super.k(), kotlin.collections.j0.e(kotlin.o.a(SeatFollowPresenter.class, GameFollowBubblePresenter.class)));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        b1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected boolean q0() {
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((RoomGamePresenter) ((ChannelPageContext) r()).getPresenter(RoomGamePresenter.class)).nf().f(), Boolean.TRUE) == false) goto L7;
        return true;
    }
}
