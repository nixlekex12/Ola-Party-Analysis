package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.a1;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.contribution.GiftContributionPresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.component.dragbar.game.RoomGamePublicScreenBgPresenter;
import com.yy.hiyo.channel.component.dragbar.game.RoomGamePublicScreenDragBarPresenter;
import com.yy.hiyo.channel.component.interactivegame.AbsInteractiveGamePresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.r;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.VoiceRoomBottomPresenterV2;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom.AssistGameBottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom.AssistGameBottomPresenterV2;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom.AssistGameRightBannerPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.gamelist.AssistRoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.latentfriend.LatentFriendsPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation.AssistGameWebPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.AssistGameSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppanel.AssistGameTopPanelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistChannelTLCornerActPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGiftContributionPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistNoticePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.GameOperationPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.common.InteractiveGameProfilePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.common.InteractiveGameRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.peekaboo.PeekabooPlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.WorldFightingPlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide.InteractiveGameGuidePresenter;
import com.yy.hiyo.game.service.bean.j;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends e0 {

    @NotNull
    private final a p;

    public static final class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(@NotNull j r4, int r5, @Nullable DefaultWindow r6) {
            Intrinsics.checkNotNullParameter(r4, "context");
            super.onLoadGameFinish(r4, r5, r6);
            if (((ChannelPageContext) this.a.r()).isDestroy() == false) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.plugins.voiceroom.b r7 = (com.yy.hiyo.channel.plugins.voiceroom.b) this.a.U();
            int r8 = a1.f().e();
            if (((IPublicScreenModulePresenter) ((ChannelPageContext) this.a.r()).getPresenter(IPublicScreenModulePresenter.class)).kf() == null) goto L13;
            View r9 = ((IPublicScreenModulePresenter) ((ChannelPageContext) this.a.r()).getPresenter(IPublicScreenModulePresenter.class)).kf();
            Intrinsics.e(r9);
            if (r9.getHeight() >= ((r8 * 4) / 9)) goto L14;
            ((PublicScreenDragBarPresenter) ((ChannelPageContext) this.a.r()).getPresenter(PublicScreenDragBarPresenter.class)).Nf(true);
            PublicScreenDragBarPresenter r10 = (PublicScreenDragBarPresenter) ((ChannelPageContext) this.a.r()).getPresenter(PublicScreenDragBarPresenter.class);
            View r11 = r7.o().findViewById(R.id.callUpGameCollapsedLayout);
            Intrinsics.checkNotNullExpressionValue(r11, "page.pageView.findViewBy…allUpGameCollapsedLayout)");
            r10.Of((ConstraintLayout) r11);
            ((PublicScreenDragBarPresenter) ((ChannelPageContext) this.a.r()).getPresenter(PublicScreenDragBarPresenter.class)).Lf(R.id.spaceDragTop);
            ((PublicScreenDragBarPresenter) ((ChannelPageContext) this.a.r()).getPresenter(PublicScreenDragBarPresenter.class)).Hf(R.id.gameContainerHolder);
            ((PublicScreenDragBarPresenter) ((ChannelPageContext) this.a.r()).getPresenter(PublicScreenDragBarPresenter.class)).Gf(false);
            YYPlaceHolderView r12 = r7.l(R.id.dragBarHolder);
            if (r12 == null) goto L15;
            ((PublicScreenDragBarPresenter) ((ChannelPageContext) this.a.r()).getPresenter(PublicScreenDragBarPresenter.class)).ta(r12);
            return;
        L15:
            return;
        L14:
            return;
        }
    }

    public static final class b implements r {
        b() {
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean Tc() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean k9() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean r9() {
            return false;
        }
    }

    public c(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallBack");
        super(r2, r3, r4, r5, r6);
        this.p = new a(this);
    }

    public static /* synthetic */ void e1(c r0, View r1) {
        j1(r0, r1);
    }

    private static final void j1(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K();
        com.yy.hiyo.channel.ad.b.b(r0.e());
    }

    private final InteractiveGameGuidePresenter k1(ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        return (InteractiveGameGuidePresenter) r2.getPresenter(InteractiveGameGuidePresenter.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void m1() {
        String r0 = na.b.a(Nd().getId());
        if (TextUtils.isEmpty(r0) == true) goto L5;
        com.yy.hiyo.channel.base.bean.theme.a r1 = new com.yy.hiyo.channel.base.bean.theme.a(r0);
    L6:
        r1.h(true);
        ((ThemePresenter) ((ChannelPageContext) r()).getPresenter(ThemePresenter.class)).Q9().q(r1);
        return;
    L5:
        r1 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.wangguojizhan_yuyinfang_bg);
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.b U0(AbsChannelWindow r1) {
        return f1(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0
    public /* bridge */ /* synthetic */ ChannelPageContext V0(ChannelPluginData r1) {
        return h1(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0
    protected void b1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.b1(r4, r5);
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        FragmentActivity r1 = r5.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView(r1, r4.o().findViewById(R.id.topPanelTop));
        ((ProfileCardPresenter) r5.getPresenter(ProfileCardPresenter.class)).yf(new b());
        m1();
        ((GamePlayPresenter) r5.getPresenter(GamePlayPresenter.class)).registerGameLifecycle(this.p);
        r5.getPresenter(InteractiveGamePresenter.class);
        if (Intrinsics.c("wangguojizhan_yuyinfang", Nd().getPluginId()) == false) goto L7;
        Class<T> r6 = WorldFightingPlayPresenter.class;
    L5:
        r5.getPresenter(r6);
        return;
    L7:
        if (Intrinsics.c("duomaomao_yuyinfang", Nd().getPluginId()) == false) goto L10;
        r6 = PeekabooPlayPresenter.class;
        goto L5
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.a f1(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.a(r2, this);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return f1(r1);
    }

    @NotNull
    protected InteractiveGameContext h1(@NotNull ChannelPluginData r3) {
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        return new InteractiveGameContext(getChannel(), p());
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return h1(r1);
    }

    protected void i1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.o0(r3, r4);
        YYPlaceHolderView r0 = r3.l(R.id.publicScreenBgHolder);
        if (r0 == null) goto L5;
        ((RoomGamePublicScreenBgPresenter) r4.getPresenter(RoomGamePublicScreenBgPresenter.class)).ta(r0);
    L5:
        ((AssistGameTopPanelPresenter) r4.getPresenter(AssistGameTopPanelPresenter.class)).nf(r3.o());
        YYPlaceHolderView r1 = r3.l(R.id.gameOperationHolder);
        if (r1 == null) goto L8;
        ((GameOperationPresenter) r4.getPresenter(GameOperationPresenter.class)).ta(r1);
    L8:
        ((RecycleImageView) r3.o().findViewById(R.id.backIv)).setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.b(this));
        ((LatentFriendsPresenter) r4.getPresenter(LatentFriendsPresenter.class)).qf();
        k1(r4);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, AssistGameSeatPresenter.class), o.a(ProfileCardPresenter.class, InteractiveGameProfilePresenter.class), o.a(NoticePresenter.class, AssistNoticePresenter.class), o.a(RoomGamePresenter.class, InteractiveGameRoomPresenter.class), o.a(VoiceRoomBottomPresenterV2.class, AssistGameBottomPresenterV2.class), o.a(RightBannerActivityPresenter.class, AssistGameRightBannerPresenter.class), o.a(GiftContributionPresenter.class, AssistGiftContributionPresenter.class), o.a(BottomMorePresenter.class, AssistGameBottomMorePresenter.class), o.a(ChannelTLCornerActPresenter.class, AssistChannelTLCornerActPresenter.class), o.a(TopPresenter.class, AssistGameTopPresenter.class), o.a(PublicScreenDragBarPresenter.class, RoomGamePublicScreenDragBarPresenter.class), o.a(RoomGameAndActivityListPresenter.class, AssistRoomGameAndActivityListPresenter.class), o.a(AbsInteractiveGamePresenter.class, InteractiveGamePresenter.class)}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void l() {
        ((GamePlayPresenter) ((ChannelPageContext) r()).getPresenter(GamePlayPresenter.class)).unRegisterGameLifecycle(this.p);
        super.l();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.e0, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        b1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void o0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        i1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void y(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.y(r3);
        if (r3.what == com.yy.appbase.a.d.P0) goto L5;
        return;
    L5:
        if ((r3.obj instanceof String) == false) goto L9;
        AssistGameWebPresenter r0 = (AssistGameWebPresenter) ((ChannelPageContext) r()).getPresenter(AssistGameWebPresenter.class);
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.String");
        r0.kf((String) r4);
        return;
    }
}
