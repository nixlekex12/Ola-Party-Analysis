package com.yy.hiyo.channel.plugins.radio;

import android.graphics.drawable.BitmapDrawable;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.d0;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioLiveEndPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter;
import com.yy.hiyo.channel.cbase.view.VerticalSlidingLayout;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.contributionnew.NewContributionPresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.invite.voiceroom.VoiceRoomInvitePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.r;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.wish.VideoWishPresenter;
import com.yy.hiyo.channel.module.follow.FollowPresenter;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.module.publicspeak.ScreenSpeakGuidePresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.radio.bottom.RadioBottomPresenterV2;
import com.yy.hiyo.channel.plugins.radio.bottommore.RadioBottomMorePresenter;
import com.yy.hiyo.channel.plugins.radio.bottommore.RadioProxyPresenter;
import com.yy.hiyo.channel.plugins.radio.bubble.BubblePresenter;
import com.yy.hiyo.channel.plugins.radio.cloudgame.RadioCloudGameLikePresenter;
import com.yy.hiyo.channel.plugins.radio.cloudgame.RadioCloudGameOperationPresenter;
import com.yy.hiyo.channel.plugins.radio.cloudgame.RadioCloudGamePresenter;
import com.yy.hiyo.channel.plugins.radio.cloudgame.RadioCloudGameQuickGiftPresenter;
import com.yy.hiyo.channel.plugins.radio.end.RadioLiveEndPresenter;
import com.yy.hiyo.channel.plugins.radio.fansclub.FansClubGuidePresenter;
import com.yy.hiyo.channel.plugins.radio.fansclub.FansClubPresenter;
import com.yy.hiyo.channel.plugins.radio.forecast.ForeCastPresenter;
import com.yy.hiyo.channel.plugins.radio.ktv.VideoLyricViewModel;
import com.yy.hiyo.channel.plugins.radio.paidlive.PaidLiveMainPresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.PaidLiveMsgNoticePresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.PaidLiveTicketNoticePresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.PaidLiveTopRankEntryPresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.RadioAuthorizationPresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.StreamBlockPresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.StreamPreviewCountdownPresenter;
import com.yy.hiyo.channel.plugins.radio.previewsnapshot.PreviewSnapShotPresenter;
import com.yy.hiyo.channel.plugins.radio.screenrecord.CaptureScreenPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.star.StarEntryVM;
import com.yy.hiyo.channel.plugins.radio.sticker.StickerPresenter;
import com.yy.hiyo.channel.plugins.radio.video.RadioMinimizePresenter;
import com.yy.hiyo.channel.plugins.radio.video.RadioThemePresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoFollowPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LinkStreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LiveHeartBeatMonitorPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.RadioLiveHeartBeatPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioNewContributionPresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioNoticePresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTLCornerActPresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.radio.IRadioPluginPresenter;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.PlayerStatus;
import com.yy.mediaservice.w0;
import com.yy.webservice.event.IJsEventCallback;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class t extends com.yy.hiyo.channel.plugins.voiceroom.c {
    public String p;
    private RadioNewPresenter q;
    private com.yy.hiyo.channel.plugins.voiceroom.b r;

    @Nullable
    private RadioPage s;
    private boolean t;
    private final com.yy.hiyo.channel.cbase.context.pagelifecycle.b u;
    private final w0 v;
    private final com.yy.weight.span.d w;

    class a implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ t a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.t$a$a, reason: collision with other inner class name */
        class RunnableC1648a implements Runnable {
            final /* synthetic */ a a;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.t$a$a$a, reason: collision with other inner class name */
            class RunnableC1649a implements Runnable {
                final /* synthetic */ RunnableC1648a a;

                RunnableC1649a(RunnableC1648a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    t.S0(this.a.a.a);
                }
            }

            RunnableC1648a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l(this.a.a.p, "onWindowShown", new Object[0]);
                com.yy.base.taskexecutor.u.X(new RunnableC1649a(this), 3000);
            }
        }

        a(t r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            com.yy.base.taskexecutor.u.W(new RunnableC1648a(this));
        }
    }

    class b extends w0 {
        final /* synthetic */ t a;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                t.S0(this.a.a);
            }
        }

        b(t r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void J3(@NonNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
            super.J3(r1, r2, r3);
            com.yy.base.logger.m.l(this.a.p, "onVideoStarted", new Object[0]);
            com.yy.base.taskexecutor.u.X(new a(this), 500);
        }
    }

    class c implements Runnable {
        final /* synthetic */ t a;

        c(t r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.S0(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ t a;

        d(t r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.S0(this.a);
        }
    }

    class e implements r {
        final /* synthetic */ t a;

        e(t r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean Tc() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean k9() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean r9() {
            return false;
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ t a;

        f(t r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.K();
            com.yy.hiyo.channel.ad.b.b(this.a.e());
        }
    }

    class g implements h0 {
        final /* synthetic */ t a;

        g(t r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (this.a.getChannel().v().isFromChannelParty() == false) goto L5;
            com.yy.base.logger.m.l("RadioPlugin", "onOk SE_CHANNEL_PARTY", new Object[0]);
            com.yy.framework.core.v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.getChannel().e());
            String r0 = this.a.getChannel().x().U5(null).baseInfo.pid;
            t.T0(this.a, r0, false);
            return;
        L5:
            com.yy.base.logger.m.l("RadioPlugin", "onOk else", new Object[0]);
            com.yy.framework.core.v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.getChannel().e());
            t.U0(this.a);
            com.yy.hiyo.channel.ad.b.b(this.a.e());
        }
    }

    public t(@NotNull com.yy.hiyo.channel.base.service.j r1, @NotNull EnterParam r2, @NotNull ChannelPluginData r3, @NotNull com.yy.framework.core.m r4, @NotNull com.yy.hiyo.channel.cbase.j r5) {
        super(r1, r2, r3, r4, r5);
        this.p = "RadioPlugin";
        this.u = new a(this);
        this.v = new b(this);
        this.w = new com.yy.weight.span.d();
        this.p = "RadioPlugin_" + r1.e();
    }

    static /* synthetic */ void S0(t r0) {
        r0.j1();
    }

    static /* synthetic */ void T0(t r0, String r1, boolean r2) {
        r0.K0(r1, r2);
    }

    static /* synthetic */ void U0(t r0) {
        r0.u0();
    }

    private void f1(AbsChannelWindow r9, RadioPage r10) {
        if (getChannel().v().swipeEnd == false) goto L13;
        RadioPage r0 = this.s;
        if (r0 != null) goto L7;
    L9:
        com.yy.hiyo.channel.cbase.module.radio.screen.h r1 = new com.yy.hiyo.channel.cbase.module.radio.screen.h();
        r1.g(r9.getContext(), r10.p0(), r10.o(), r9.getExtLayer(), getChannel().x());
        r1.k(false);
        VerticalSlidingLayout r11 = ((ChannelWindow) r9).getSlidingLayout();
        if (r11 == null) goto L14;
        r11.setCanSetLimitArea(false);
        return;
    L14:
        return;
    L7:
        if (r0.p0().getVisibility() == 4) goto L9;
        this.s.p0().setVisibility(4);
        goto L9
    }

    private static void h1(@NonNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NonNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        r3.getPresenter(PaidLiveMainPresenter.class);
        ((PaidLiveTopRankEntryPresenter) r3.getPresenter(PaidLiveTopRankEntryPresenter.class)).ta(r2.m(R.id.paid_live_top_rank_entry));
        ((PaidLiveTicketNoticePresenter) r3.getPresenter(PaidLiveTicketNoticePresenter.class)).ta(r2.m(R.id.paid_live_ticket_notice_holder));
        r3.getPresenter(PaidLiveMsgNoticePresenter.class);
        r3.getPresenter(RadioAuthorizationPresenter.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j1() {
        if (this.q.isDestroyed() == false) goto L5;
        return;
    L5:
        if (this.t == true) goto L10;
        com.yy.base.logger.m.l(this.p, "initPresenterReal", new Object[0]);
        this.t = true;
        super.p0(this.r, (ChannelPageContext) r());
        this.q.Pf();
        n1();
        com.yy.hiyo.channel.statistics.a.a.d();
        return;
    }

    private void k1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        ((PreviewSnapShotPresenter) r3.getPresenter(PreviewSnapShotPresenter.class)).ta(r2.m(R.id.snapHolder));
    }

    private void m1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        ((ThemePresenter) r5.getPresenter(ThemePresenter.class)).ta(r4.m(R.id.themeHolder));
        ((ThemePresenter) r5.getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_black_cc));
    }

    private void n1() {
        ChannelDetailInfo r0 = getChannel().x().a1();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.baseInfo.carouselType <= 0) goto L7;
        com.yy.base.env.l.m0(e(), r0.baseInfo.carouselType + "");
        return;
    L7:
        com.yy.base.env.l.m0(e(), "3");
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    protected /* bridge */ /* synthetic */ void D(@NotNull com.yy.hiyo.channel.cbase.c r1, @NotNull com.yy.hiyo.channel.cbase.context.c r2) {
        i1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return RadioPresenter.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        if (V0() == false) goto L6;
        return true;
    L6:
        if (getChannel().T2().g6().hasUserInSeat() == true) goto L14;
        if (((ChannelPageContext) r()).isDestroy() == true) goto L14;
        if (((RadioLiveEndPresenter) ((ChannelPageContext) r()).getPresenter(RadioLiveEndPresenter.class)).jf() == false) goto L14;
        com.yy.base.logger.m.l("RadioPlugin", "isEndPageVisible", new Object[0]);
        com.yy.framework.core.v.r().d(com.yy.appbase.a.d.g, -1, -1, getChannel().e());
        u0();
        return true;
    L14:
        return super.K();
    }

    protected void O() {
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(new f0(x0.k(R.string.tips_radio_video_back_dialog), x0.k(R.string.btn_radio_video_back_dialog_ok), x0.k(R.string.btn_radio_video_back_dialog_cancel), true, new g(this)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void Q() {
        super.Q();
        if (this.t == false) goto L9;
        RadioPage r0 = this.s;
        if (r0 == null) goto L9;
        if (r0.u() == false) goto L9;
        ((ProxyPresenter) ((ChannelPageContext) r()).getPresenter(ProxyPresenter.class)).qf().j5(false);
    L9:
        com.yy.base.env.l.k0(e(), "");
        com.yy.base.env.l.m0(e(), "");
        ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).no();
    }

    protected boolean V0() {
        boolean r0 = getChannel().t().baseInfo.isGroupParty();
        if (r0 == false) goto L5;
    L6:
        if (r0 == true) goto L8;
        return false;
    L8:
        if (getChannel().t3().N() == true) goto L10;
        return false;
    L10:
        if (getChannel().R2().yf().isVideoMode() == false) goto L16;
        O();
        return true;
    L16:
        return false;
    L5:
        if (getChannel().t3().S1() == true) goto L10;
        goto L6
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b X0(@NotNull AbsChannelWindow r8) {
        com.yy.hiyo.channel.base.utils.c.c(e()).a("createPage", new Object[0]);
        com.yy.hiyo.channel.component.channelswipe.l r0 = com.yy.hiyo.channel.component.channelswipe.l.a;
        com.yy.hiyo.channel.cbase.module.radio.a r2 = r0.g(e());
        if ((r2 instanceof RadioPage) == false) goto L5;
        RadioPage r3 = (RadioPage) r2;
    L7:
        if (r3 == null) goto L9;
        com.yy.base.logger.m.l("ReusedPage", "createPage cache page:%d", new Object[]{Integer.valueOf(r3.hashCode())});
        r3.c(r8, this);
        r0.f(e());
    L15:
        r3.I0(new f(this));
        boolean r1 = w.a.a();
        com.yy.base.logger.m.l(this.p, "createPage end, isPageReuse: " + r1, new Object[0]);
        if (r1 == false) goto L18;
        this.s = r3;
        r3.D(true);
    L18:
        f1(r8, r3);
        return r3;
    L9:
        com.yy.hiyo.channel.cbase.module.radio.a r4 = r0.h();
        if ((r4 instanceof RadioPage) == false) goto L12;
        r3 = (RadioPage) r4;
    L12:
        if (r3 == null) goto L14;
        com.yy.base.logger.m.l("ReusedPage", "reuse page:%d", new Object[]{Integer.valueOf(r3.hashCode())});
        r3.c(r8, this);
        goto L15
    L14:
        r3 = new RadioPage(r8, this);
        com.yy.base.logger.m.l("ReusedPage", "createPage new a page:%d", new Object[]{Integer.valueOf(r3.hashCode())});
        goto L15
    L5:
        r3 = null;
        goto L7
    }

    @NotNull
    protected ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> Z0(@NotNull ChannelPluginData r4) {
        RadioContext r0 = new RadioContext(getChannel(), p(), r4);
        if (w.a.a() == false) goto L5;
        BaseChannelPresenter.f.a(new WeakReference(r0));
    L5:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public androidx.lifecycle.t<Map<Long, FacePoint>> a1() {
        return ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
    }

    public boolean b1() {
        return true;
    }

    protected void d1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r7, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r8) {
        com.yy.base.logger.m.l(this.p, "initFinalPresenter", new Object[0]);
        super.l0(r7, r8);
        r8.getPresenter(IRadioModulePresenter.class);
        ((RadioPresenter) r8.getPresenter(RadioPresenter.class)).Tf();
        r8.getPresenter(ScreenSpeakGuidePresenter.class);
        r8.getPresenter(VideoPresenter.class);
        r8.getPresenter(RadioJsEventPresenter.class);
        r8.getPresenter(RadioLiveEndPresenter.class);
        r8.getPresenter(CaptureScreenPresenter.class);
        r8.getPresenter(FansClubPresenter.class);
        if (r8.getChannel().getOwnerUid() != com.yy.appbase.account.b.n()) goto L5;
        r8.getViewModel(StarEntryVM.class);
    L5:
        r8.getPresenter(LiveHeartBeatMonitorPresenter.class);
        r8.getViewModel(VideoLyricViewModel.class);
        r8.getPresenter(ForeCastPresenter.class);
        r8.getPresenter(FansClubGuidePresenter.class);
        View r0 = r7.m(R.id.gameLiveHolder);
        if (r0 == null) goto L8;
        ((RadioCloudGamePresenter) r8.getPresenter(RadioCloudGamePresenter.class)).ta(r0);
    L9:
        View r1 = r7.m(R.id.cloudGameLikeHolder);
        if (r1 == null) goto L12;
        ((RadioCloudGameLikePresenter) r8.getPresenter(RadioCloudGameLikePresenter.class)).ta(r1);
    L13:
        View r2 = r7.m(R.id.cloudGameQuickGiftHolder);
        if (r2 == null) goto L16;
        ((RadioCloudGameQuickGiftPresenter) r8.getPresenter(RadioCloudGameQuickGiftPresenter.class)).ta(r2);
    L17:
        View r3 = r7.m(R.id.gameOperationHolder);
        if (r3 == null) goto L20;
        ((RadioCloudGameOperationPresenter) r8.getPresenter(RadioCloudGameOperationPresenter.class)).ta(r3);
    L21:
        View r4 = r7.m(R.id.dragBarHolder);
        if (r4 == null) goto L24;
        PublicScreenDragBarPresenter r5 = (PublicScreenDragBarPresenter) r8.getPresenter(PublicScreenDragBarPresenter.class);
        r5.Nf(false);
        r5.Gf(false);
        r5.Of((ConstraintLayout) r7.o().findViewById(R.id.ll_container));
        r5.Lf(R.id.publicScreenTopHolder);
        r5.Hf(R.id.publicScreenBottomHolder);
        r5.ta(r4);
        r5.vf();
        r5.setVisible(false);
    L25:
        View r6 = r7.m(R.id.giftWishHolder);
        if (r6 == null) goto L28;
        ((VideoWishPresenter) r8.getPresenter(VideoWishPresenter.class)).ta(r6);
    L28:
        h1(r7, r8);
        return;
    L24:
        com.yy.base.logger.m.d(this.p, "initAfterCommonPresenter cloudGamePublicScreenDragHolder is null", new Object[0]);
        goto L25
    L20:
        com.yy.base.logger.m.d(this.p, "initAfterCommonPresenter cloudGameOperationHolder is null", new Object[0]);
        goto L21
    L16:
        com.yy.base.logger.m.d(this.p, "initAfterCommonPresenter cloudGameQuickGiftHolder is null", new Object[0]);
        goto L17
    L12:
        com.yy.base.logger.m.d(this.p, "initAfterCommonPresenter cloudGameLikeHolder is null", new Object[0]);
        goto L13
    L8:
        com.yy.base.logger.m.d(this.p, "initAfterCommonPresenter cloudGameLiveHolder is null", new Object[0]);
        goto L9
    }

    protected void e1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        super.m0(r4, r5);
        com.yy.base.logger.m.l(this.p, "initCommonPresenter", new Object[0]);
        if (b1() == false) goto L5;
        ((SeatLocationPresenter) r5.getPresenter(SeatLocationPresenter.class)).lf(a1());
    L5:
        r5.getPresenter(RadioMinimizePresenter.class);
        ((StickerPresenter) r5.getPresenter(StickerPresenter.class)).ta(r4.o().findViewById(R.id.stickerHolder));
        if (i.a.c() == false) goto L8;
        ((BubblePresenter) r5.getPresenter(BubblePresenter.class)).ta(r4.o().findViewById(R.id.touchBubbleLayout));
    L8:
        ((ProfileCardPresenter) r5.getPresenter(ProfileCardPresenter.class)).yf(new e(this));
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public long g0() {
        if (this.q.If() == true) goto L5;
        return 500;
    L5:
        if (this.q.Jf() == false) goto L7;
        return 500;
    L7:
        return 1000;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(@NotNull AbsChannelWindow r1) {
        return X0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(@NotNull ChannelPluginData r1) {
        return Z0(r1);
    }

    protected void i1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r5, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r6) {
        this.r = r5;
        k1(r5, r6);
        m1(r5, r6);
        ((StreamBlockPresenter) r6.getPresenter(StreamBlockPresenter.class)).ta(r5.m(R.id.video_block_hint));
        ((StreamPreviewCountdownPresenter) r6.getPresenter(StreamPreviewCountdownPresenter.class)).ta(r5.m(R.id.preview_countdown_holder));
        ((StreamBlockPresenter) r6.getPresenter(StreamBlockPresenter.class)).uf(r5.m(R.id.cover_mask));
        boolean r1 = false;
        com.yy.base.logger.m.l(this.p, "initPresenter", new Object[0]);
        RadioNewPresenter r0 = (RadioNewPresenter) r6.getPresenter(RadioNewPresenter.class);
        this.q = r0;
        r0.Hf();
        if (r5.t() == true) goto L5;
        r6.E5().G4(this.u);
    L7:
        if (getChannel().T2().g6().hasUserInSeat() == true) goto L9;
    L16:
        r1 = true;
    L17:
        if (r1 == false) goto L19;
        com.yy.base.taskexecutor.u.X(new d(this), 500);
    L20:
        r6.getPresenter(RadioThemePresenter.class);
        return;
    L19:
        this.q.Ef().Kf(this.v);
        goto L20
    L9:
        if (getChannel().t3().N() == true) goto L16;
        if (getChannel().R2().yf().isVideoMode() == false) goto L16;
        if (this.q.Ef().Qf() == PlayerStatus.PLAYED) goto L16;
        if (this.q.Ef().Qf() != PlayerStatus.STOPPED) goto L17;
    L5:
        com.yy.base.taskexecutor.u.X(new c(this), 3000);
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        LinkedHashMap r1 = new LinkedHashMap();
        Map<Class<? extends d0>, Class<? extends d0>> r2 = super.k();
        if (r2 == null) goto L5;
        r1.putAll(r2);
    L5:
        r1.put(AbsPluginPresenter.class, F0());
        r1.put(SeatPresenter.class, RadioSeatPresenter.class);
        r1.put(ProfileCardPresenter.class, VoiceRoomProfileCardPresenter.class);
        r1.put(InvitePresenter.class, VoiceRoomInvitePresenter.class);
        r1.put(ProxyPresenter.class, RadioProxyPresenter.class);
        r1.put(BottomMorePresenter.class, RadioBottomMorePresenter.class);
        r1.put(TopPresenter.class, RadioTopBarPresenter.class);
        r1.put(com.yy.hiyo.channel.cbase.module.radio.config.c.class, com.yy.hiyo.channel.cbase.module.radio.config.c.class);
        r1.put(BottomPresenter.class, RadioBottomPresenterV2.class);
        r1.put(FollowPresenter.class, VideoFollowPresenter.class);
        r1.put(NoticePresenter.class, RadioNoticePresenter.class);
        r1.put(ChannelTLCornerActPresenter.class, RadioTLCornerActPresenter.class);
        r1.put(NewContributionPresenter.class, RadioNewContributionPresenter.class);
        r1.put(IVideoLinkMicPresenter.class, VideoPkPresenter.class);
        r1.put(IRadioPluginPresenter.class, RadioPresenter.class);
        r1.put(IRadioLiveEndPresenter.class, RadioLiveEndPresenter.class);
        r1.put(LiveHeartBeatMonitorPresenter.class, RadioLiveHeartBeatPresenter.class);
        return r1;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void l() {
        com.yy.base.logger.m.l(this.p, "destroy", new Object[0]);
        this.q.Ef().hg(this.v);
        super.l();
        com.yy.hiyo.channel.statistics.a.a.e();
        RadioPage r0 = this.s;
        if (r0 != null) goto L5;
    L11:
        this.s = null;
        this.r = null;
        return;
    L5:
        if (r0.u() == false) goto L11;
        this.s.ec();     // Catch: Exception -> L8
    L10:
        this.s.c(null, null);
        com.yy.hiyo.channel.component.channelswipe.l.a.m(this.s);
        this.s.I0(null);
    L8:
        e = move-exception;
        com.yy.base.logger.m.c(this.p, "destroy", e, new Object[0]);
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected /* bridge */ /* synthetic */ void l0(@NotNull CommonStylePage r1, @NotNull com.yy.hiyo.channel.cbase.context.c r2) {
        d1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected /* bridge */ /* synthetic */ void m0(@NotNull CommonStylePage r1, @NotNull com.yy.hiyo.channel.cbase.context.c r2) {
        e1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected /* bridge */ /* synthetic */ void p0(@NotNull CommonStylePage r1, @NotNull com.yy.hiyo.channel.cbase.context.c r2) {
        i1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void y(@NotNull Message r4) {
        super.y(r4);
        int r1 = r4.what;
        if (r1 != com.yy.hiyo.channel.cbase.d.i) goto L8;
        if ((r4.obj instanceof IJsEventCallback) == false) goto L13;
        ((RadioJsEventPresenter) ((ChannelPageContext) r()).getPresenter(RadioJsEventPresenter.class)).qf((IJsEventCallback) r4.obj);
        return;
    L13:
        return;
    L8:
        if (r1 == com.yy.hiyo.channel.cbase.d.j) goto L10;
        return;
    L10:
        if ((r4.obj instanceof com.yy.hiyo.channel.cbase.module.videopk.a) == false) goto L16;
        ((RadioJsEventPresenter) ((ChannelPageContext) r()).getPresenter(RadioJsEventPresenter.class)).rf((com.yy.hiyo.channel.cbase.module.videopk.a) r4.obj);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    @Nullable
    public Object z(@NonNull Message r8) {
        int r5 = r8.what;
        if (r5 != com.yy.hiyo.channel.cbase.d.D) goto L7;
        int r9 = ((StreamAudiencePresenter) ((ChannelPageContext) r()).getPresenter(StreamAudiencePresenter.class)).Tf();
        int r0 = ((StreamAudiencePresenter) ((ChannelPageContext) r()).getPresenter(StreamAudiencePresenter.class)).Uf();
        com.yy.weight.span.d r1 = this.w;
        r1.b = r9;
        r1.a = r0;
        return r1;
    L7:
        if (r5 != com.yy.hiyo.channel.cbase.d.E) goto L11;
        return Integer.valueOf(((UserLinkMicPresenter) ((ChannelPageContext) r()).getPresenter(UserLinkMicPresenter.class)).Wf());
    L11:
        if (r5 != com.yy.hiyo.channel.cbase.d.F) goto L15;
        return Boolean.valueOf(((UserLinkMicPresenter) ((ChannelPageContext) r()).getPresenter(UserLinkMicPresenter.class)).jg());
    L15:
        if (r5 != com.yy.hiyo.channel.cbase.d.G) goto L19;
        return Boolean.valueOf(((LinkStreamAudiencePresenter) ((ChannelPageContext) r()).getPresenter(LinkStreamAudiencePresenter.class)).pf());
    L19:
        if (r5 != com.yy.hiyo.channel.cbase.d.H) goto L29;
        if (((ChannelPageContext) r()).isDestroy() == true) goto L27;
        if (((ChannelPageContext) r()).Eb(ILunMicPresenter.class) == false) goto L27;
        return Boolean.valueOf(!((ILunMicPresenter) ((ChannelPageContext) r()).getPresenter(ILunMicPresenter.class)).jf());
    L27:
        return Boolean.TRUE;
    L29:
        if (r5 != com.yy.hiyo.channel.cbase.d.I) goto L50;
        if (((StreamBlockPresenter) ((ChannelPageContext) r()).getPresenter(StreamBlockPresenter.class)).tf() == true) goto L33;
        StreamAudiencePresenter r10 = (StreamAudiencePresenter) ((ChannelPageContext) r()).getPresenter(StreamAudiencePresenter.class);
        if (r10 == null) goto L48;
        com.yy.hiyo.voice.base.mediav1.bean.c r2 = r10.Rf();
        int r3 = r10.Uf();
        int r11 = r10.Tf();
        if (r2 == null) goto L44;
        if (r2.d() != StreamType.STREAM_TYPE_CDN) goto L44;
        if (r3 <= r11) goto L44;
        return 1;
    L44:
        if (((LinkStreamAudiencePresenter) ((ChannelPageContext) r()).getPresenter(LinkStreamAudiencePresenter.class)).pf() == false) goto L48;
        return 1;
    L48:
        return 0;
    L33:
        return 0;
    L50:
        if (r5 != com.yy.hiyo.channel.cbase.d.K) goto L59;
        com.yy.hiyo.channel.plugins.voiceroom.b r12 = this.r;
        if (r12 != null) goto L54;
    L57:
        return null;
    L54:
        if ((r12 instanceof RadioPage) == false) goto L57;
        return ((RadioPage) r12).Q();
    L59:
        if (r5 != com.yy.hiyo.channel.cbase.d.f930J) goto L68;
        if (((StreamBlockPresenter) ((ChannelPageContext) r()).getPresenter(StreamBlockPresenter.class)).tf() == true) goto L63;
        return null;
    L63:
        BitmapDrawable r13 = com.yy.hiyo.channel.module.main.enter.p.b((String) getChannel().v().getExtra("live_cover_url", ""));
        if (r13 == null) goto L66;
        return r13;
    L66:
        return x0.e(com.yy.hiyo.channel.module.main.enter.p.c());
    L68:
        if (r5 != com.yy.appbase.a.d.l) goto L75;
        RadioNewPresenter r14 = this.q;
        if (r14 != null) goto L72;
        return null;
    L72:
        return Boolean.valueOf(r14.c());
    L75:
        return super.z(r8);
    }
}
