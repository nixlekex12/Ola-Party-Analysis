package com.yy.hiyo.channel.plugins.cloudgame;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.view.VerticalSlidingLayout;
import com.yy.hiyo.channel.component.contributionnew.NewContributionPresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom.AssistGameBottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game.AssistGameRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.gamelist.AssistRoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.AssistGameSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppanel.AssistGameTopPanelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistChannelTLCornerActPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGiftContributionPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends com.yy.hiyo.channel.plugins.voiceroom.c {
    public l(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void S0(l r0, View r1) {
        Z0(r0, r1);
    }

    public static /* synthetic */ void T0(com.yy.hiyo.channel.cbase.module.radio.screen.h r0) {
        V0(r0);
    }

    private static final void V0(com.yy.hiyo.channel.cbase.module.radio.screen.h r1) {
        Intrinsics.checkNotNullParameter(r1, "$helper");
        r1.m(true);
    }

    private static final void Z0(l r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K();
        com.yy.hiyo.channel.ad.b.b(r0.e());
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b U0(@NotNull AbsChannelWindow r9) {
        Intrinsics.checkNotNullParameter(r9, "window");
        i r0 = new i(r9, this);
        final com.yy.hiyo.channel.cbase.module.radio.screen.h r7 = new com.yy.hiyo.channel.cbase.module.radio.screen.h();
        Context r2 = r9.getContext();
        View r3 = r0.o().findViewById(R.id.ll_container);
        View r4 = r0.o();
        RelativeLayout r5 = r9.getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r5, "window.extLayer");
        r7.g(r2, r3, r4, r5, getChannel().x());
        r7.k(true);
        VerticalSlidingLayout r10 = ((ChannelWindow) r9).getSlidingLayout();
        if (r10 == null) goto L5;
        r10.setCanSetLimitArea(false);
    L5:
        com.yy.base.thread.c.f(1, new j(r7), 2000);
        return r0;
    }

    protected void X0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.l0(r3, r4);
        ((AssistGameTopPanelPresenter) r4.getPresenter(AssistGameTopPanelPresenter.class)).nf(r3.o());
        YYPlaceHolderView r0 = r3.l(R.id.gameOperationHolder);
        if (r0 == null) goto L5;
        ((CloudGameOperationPresenter) r4.getPresenter(CloudGameOperationPresenter.class)).ta(r0);
    L5:
        YYPlaceHolderView r1 = r3.l(R.id.cloudGameLikeHolder);
        if (r1 == null) goto L8;
        ((CloudGameLikePresenter) r4.getPresenter(CloudGameLikePresenter.class)).ta(r1);
    L8:
        YYPlaceHolderView r2 = r3.l(R.id.cloudGameQuickGiftHolder);
        if (r2 == null) goto L11;
        ((CloudGameQuickGiftPresenter) r4.getPresenter(CloudGameQuickGiftPresenter.class)).ta(r2);
    L11:
        PublicScreenDragBarPresenter r5 = (PublicScreenDragBarPresenter) r4.getPresenter(PublicScreenDragBarPresenter.class);
        r5.Nf(false);
        r5.Gf(false);
        View r6 = r3.o().findViewById(R.id.ll_container);
        Intrinsics.checkNotNullExpressionValue(r6, "page.pageView.findViewById(R.id.ll_container)");
        r5.Of((ConstraintLayout) r6);
        r5.Lf(R.id.publicScreenTopHolder);
        r5.Hf(R.id.publicScreenBottomHolder);
        YYPlaceHolderView r7 = r3.l(R.id.dragBarHolder);
        if (r7 == null) goto L14;
        r5.ta(r7);
    L14:
        r5.vf();
        ((RecycleImageView) r3.o().findViewById(R.id.backIv)).setOnClickListener(new k(this));
    }

    protected void a1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.m0(r3, r4);
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        FragmentActivity r5 = r4.getContext();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView(r5, r3.o().findViewById(R.id.topPanelTop));
    }

    protected void b1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.o0(r2, r3);
        YYPlaceHolderView r4 = r2.l(R.id.gameLiveHolder);
        if (r4 == null) goto L6;
        ((CloudGamePresenter) r3.getPresenter(CloudGamePresenter.class)).ta(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return U0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends androidx.lifecycle.d0>, Class<? extends androidx.lifecycle.d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{kotlin.o.a(SeatPresenter.class, AssistGameSeatPresenter.class), kotlin.o.a(RoomGamePresenter.class, AssistGameRoomPresenter.class), kotlin.o.a(NewContributionPresenter.class, AssistGiftContributionPresenter.class), kotlin.o.a(BottomMorePresenter.class, AssistGameBottomMorePresenter.class), kotlin.o.a(ChannelTLCornerActPresenter.class, AssistChannelTLCornerActPresenter.class), kotlin.o.a(TopPresenter.class, AssistGameTopPresenter.class), kotlin.o.a(RoomGameAndActivityListPresenter.class, AssistRoomGameAndActivityListPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        X0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        a1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void o0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        b1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected boolean q0() {
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.g();
    }
}
