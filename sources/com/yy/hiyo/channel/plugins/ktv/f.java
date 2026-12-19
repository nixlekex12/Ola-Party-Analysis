package com.yy.hiyo.channel.plugins.ktv;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.component.hat.HatPresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.ktv.bottombar.KTVBottomPresenterV2;
import com.yy.hiyo.channel.plugins.ktv.seat.KTVSeatPresenter;
import com.yy.hiyo.channel.plugins.ktv.seat.KtvFollowBubblePresenter;
import com.yy.hiyo.channel.plugins.ktv.upgrade.PopularityUpgradePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.mediaservice.d0;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends com.yy.hiyo.channel.plugins.voiceroom.c {

    public static final class a implements h0 {
        final /* synthetic */ f a;

        a(f r1) {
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
            m.l("RadioPlugin", "onOk SE_CHANNEL_PARTY", new Object[0]);
            v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.getChannel().e());
            f.f1(this.a, false, 1, null);
            return;
        L5:
            Object r0 = this.a.getChannel().v().getExtra("from_discover_people_party_card", Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(r0, "channel.enterParam.getEx…eople_party_card\", false)");
            if (((Boolean) r0).booleanValue() == false) goto L8;
            m.l("RadioPlugin", "enter channel from discover people page.", new Object[0]);
            v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.getChannel().e());
            f.T0(this.a, true);
            return;
        L8:
            m.l("RadioPlugin", "onOk else", new Object[0]);
            v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.getChannel().e());
            f.U0(this.a);
            com.yy.hiyo.channel.ad.b.b(this.a.e());
        }
    }

    public f(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void S0(f r0, View r1) {
        X0(r0, r1);
    }

    public static final /* synthetic */ void T0(f r0, boolean r1) {
        r0.e1(r1);
    }

    public static final /* synthetic */ void U0(f r0) {
        r0.u0();
    }

    private static final void X0(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K();
        com.yy.hiyo.channel.ad.b.b(r0.e());
    }

    private final void e1(boolean r3) {
        String r1 = null;
        ChannelDetailInfo r0 = getChannel().x().U5(null);
        if (r0 == null) goto L7;
        ChannelInfo r2 = r0.baseInfo;
        if (r2 == null) goto L7;
        r1 = r2.pid;
    L7:
        if (r1 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L15;
        return;
    L15:
        K0(r1, r3);
        return;
    L9:
        if (h.C(r1) == true) goto L12;
        r4 = false;
        goto L13
    }

    static /* synthetic */ void f1(f r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.e1(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void h1() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
        String r1 = null;
        if (r0 == null) goto L8;
        if ((r0 instanceof na) == false) goto L8;
        r1 = ((na) r0).a(Nd().getId());
    L8:
        if (p1.E(r1) == false) goto L10;
        com.yy.hiyo.channel.base.bean.theme.a r2 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_ktv_plugin);
    L11:
        ((ThemePresenter) ((ChannelPageContext) r()).getPresenter(ThemePresenter.class)).Q9().q(r2);
        return;
    L10:
        r2 = new com.yy.hiyo.channel.base.bean.theme.a(r1);
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return KTVPresenter.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean J() {
        if (((ChannelPageContext) r()).Eb(KTVPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((KTVPresenter) ((ChannelPageContext) r()).getPresenter(KTVPresenter.class)).o3() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        c0 r0 = ServiceManagerProxy.d();
        boolean r1 = false;
        if (r0 == null) goto L9;
        d0 r2 = (d0) r0.U(d0.class);
        if (r2 == null) goto L9;
        if (r2.isStreaming() != true) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L13;
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(new f0(x0.k(R.string.tips_radio_video_back_dialog), x0.k(R.string.btn_radio_video_back_dialog_ok), x0.k(R.string.btn_radio_video_back_dialog_cancel), true, new a(this)));
        return true;
    L13:
        return super.K();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void Q() {
        super.Q();
        ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.c().U(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().Q0(e());
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b V0(@NotNull AbsChannelWindow r5) {
        Intrinsics.checkNotNullParameter(r5, "window");
        d r0 = new d(r5, this);
        View r1 = r0.o().findViewById(R.id.iv_back);
        if (r1 == null) goto L5;
        r1.setOnClickListener(new e(this));
    L5:
        StatusBarManager r2 = StatusBarManager.INSTANCE;
        Context r6 = r5.getContext();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.app.Activity");
        r2.offsetView((Activity) r6, r1);
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> Z0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    public boolean a1() {
        return true;
    }

    protected void b1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.l0(r2, r3);
        SeatFollowPresenter r4 = (SeatFollowPresenter) r3.getPresenter(SeatFollowPresenter.class);
        ((KTVPresenter) r3.getPresenter(KTVPresenter.class)).Hf();
        r3.getPresenter(HatPresenter.class);
        ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.c().U(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().m();
        ((PopularityUpgradePresenter) r3.getPresenter(PopularityUpgradePresenter.class)).mf();
    }

    protected void d1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.m0(r4, r5);
        YYPlaceHolderView r0 = r4.l(R.id.ktvHolder);
        if (r0 == null) goto L5;
        ((KTVPresenter) r5.getPresenter(KTVPresenter.class)).ta(r0);
    L5:
        ((TopPresenter) r5.getPresenter(TopPresenter.class)).Mf();
        if (w0.g(r5.getContext()) > 1920) goto L11;
        PublicScreenDragBarPresenter r1 = (PublicScreenDragBarPresenter) r5.getPresenter(PublicScreenDragBarPresenter.class);
        r1.Nf(true);
        View r2 = r4.o().findViewById(R.id.ktvCollapsedLayout);
        Intrinsics.checkNotNullExpressionValue(r2, "page.pageView.findViewBy…(R.id.ktvCollapsedLayout)");
        r1.Of((ConstraintLayout) r2);
        r1.Lf(R.id.seat_guideline1);
        r1.Hf(R.id.seat_bottom_line);
        YYPlaceHolderView r6 = r4.l(R.id.dragBarHolder);
        if (r6 == null) goto L11;
        r1.ta(r6);
    L11:
        if (a1() == false) goto L13;
        ((SeatLocationPresenter) r5.getPresenter(SeatLocationPresenter.class)).lf(Z0());
    L13:
        h1();
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return V0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @SuppressLint({"MissingSuperCall"})
    @NotNull
    protected Map<Class<? extends androidx.lifecycle.d0>, Class<? extends androidx.lifecycle.d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(BottomPresenter.class, KTVBottomPresenterV2.class), o.a(SeatFollowPresenter.class, KtvFollowBubblePresenter.class), o.a(SeatPresenter.class, KTVSeatPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        b1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        d1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.e();
    }
}
