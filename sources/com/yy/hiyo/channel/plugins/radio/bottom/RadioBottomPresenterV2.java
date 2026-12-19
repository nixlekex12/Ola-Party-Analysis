package com.yy.hiyo.channel.plugins.radio.bottom;

import android.view.View;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.radio.fansclub.FansClubPresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.OnPaidLiveChangedListener;
import com.yy.hiyo.channel.plugins.radio.screenrecord.CaptureScreenPresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.VoiceRoomBottomPresenterV2;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.JoinMicType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioBottomPresenterV2 extends VoiceRoomBottomPresenterV2 {
    private boolean O;

    @Nullable
    private Runnable P;
    private int Q;

    @NotNull
    private final Runnable R;

    @NotNull
    private final kotlin.j S;

    public RadioBottomPresenterV2() {
        this.R = new m(this);
        this.S = kotlin.k.b(new RadioBottomPresenterV2$onVideoModeListener$2(this));
    }

    private final void Aj(boolean r5) {
        u.Y(this.R);
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L5;
        r0.h4(false);
    L5:
        if (r5 == true) goto L7;
        this.O = false;
        return;
    L7:
        if (d1.g("key_is_audience_mic_link_filter_guide_show", false) == true) goto L13;
        this.O = true;
        if (s1.r(d1.m("key_audience_mic_link_show_bubble_time"), System.currentTimeMillis()) == true) goto L14;
        u.X(this.R, 5000);
        return;
    L14:
        return;
    }

    private final void Bj(boolean r5) {
        View r0 = bf().m(R.id.payStyleLinkMicSpace);
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = xg();
        View r3 = null;
        if ((r1 instanceof View) == false) goto L8;
        View r2 = (View) r1;
    L9:
        if (r2 == null) goto L11;
        r3 = r2.findViewById(R.id.bottomLinkMicHolder);
    L11:
        if (r3 != null) goto L13;
        return;
    L13:
        ((LinkMicBottomPresenter) getViewModel(LinkMicBottomPresenter.class)).rf(r5, r3, r0);
        return;
    L8:
        r2 = null;
        goto L9
    }

    private final RadioBottomPresenterV2$onVideoModeListener$2.a Cj() {
        return (RadioBottomPresenterV2$onVideoModeListener$2.a) this.S.getValue();
    }

    private final void Dj() {
        if (getChannel().R2().yf().isPaidLive() == false) goto L7;
        View r1 = bf().m(R.id.payStyleLinkMicSpace);
        if (r1 == null) goto L16;
        ((LinkMicBottomPresenter) getViewModel(LinkMicBottomPresenter.class)).Gf(r1);
        return;
    L16:
        return;
    L7:
        Object r2 = xg();
        if ((r2 instanceof View) == false) goto L10;
        View r3 = (View) r2;
    L11:
        if (r3 == null) goto L18;
        View r4 = r3.findViewById(R.id.bottomLinkMicHolder);
        if (r4 == null) goto L19;
        ((LinkMicBottomPresenter) getViewModel(LinkMicBottomPresenter.class)).Df(r4);
        return;
    L19:
        return;
    L18:
        return;
    L10:
        r3 = null;
        goto L11
    }

    private static final void Ej(RadioBottomPresenterV2 r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.bottombar.f r3 = r1.xg();
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.X4(r2.booleanValue());
        return;
    }

    private static final void Fj(RadioBottomPresenterV2 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.bottombar.f r3 = r2.xg();
        if (r3 == null) goto L9;
        r3.h4(true);
        d1.x("key_audience_mic_link_show_bubble_time", System.currentTimeMillis());
        return;
    }

    private static final void Hj(RadioBottomPresenterV2 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.ej() != r3.Q) goto L5;
        r3.kj(0);
    L5:
        r3.Q = 0;
        r3.nj(false);
    }

    public static /* synthetic */ void uj(RadioBottomPresenterV2 r0, Boolean r1) {
        Ej(r0, r1);
    }

    public static /* synthetic */ void vj(RadioBottomPresenterV2 r0) {
        Hj(r0);
    }

    public static /* synthetic */ void wj(RadioBottomPresenterV2 r0) {
        Fj(r0);
    }

    public static final /* synthetic */ void xj(RadioBottomPresenterV2 r0, boolean r1) {
        r0.Bj(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.bottombar.f yj(RadioBottomPresenterV2 r0) {
        return r0.xg();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    @Nullable
    public FansBadgeBean A8() {
        return ((FansClubPresenter) getPresenter(FansClubPresenter.class)).rf();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Eg(int r2) {
        super.Eg(r2);
        if (this.O == false) goto L6;
        d1.u("key_is_audience_mic_link_filter_guide_show", true);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Eh(int r1, boolean r2) {
        super.Eh(r1, r2);
        LinkMicBottomPresenter r3 = (LinkMicBottomPresenter) getViewModel(LinkMicBottomPresenter.class);
        if (r3 == null) goto L6;
        r3.Af(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ei() {
        if (getChannel().t3().S1() == false) goto L16;
        ChannelDetailInfo r0 = getChannel().x().a1();
        if (r0 == null) goto L16;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L16;
        if (r1.isGroupParty() == false) goto L16;
        if (getChannel().t3().N() == true) goto L16;
        getChannel().Q().wl(false);
        com.yy.hiyo.channel.component.bottombar.f r2 = xg();
        if (r2 == null) goto L18;
        r2.setAddView(0);
        return;
    L18:
        return;
    L16:
        super.Ei();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L6;
        Bj(getChannel().R2().yf().isPaidLive());
        return;
    }

    public final void Gj(@Nullable String r7, int r8) {
        this.Q = r8;
        kj(r8);
        nj(true);
        oi(r7, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, 1500);
        Runnable r9 = this.P;
        if (r9 == null) goto L5;
        u.Y(r9);
    L5:
        Runnable r10 = new n(this);
        this.P = r10;
        u.X(r10, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public long K() {
        return ((FansClubPresenter) getPresenter(FansClubPresenter.class)).K();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Li() {
        if (com.yy.hiyo.channel.plugins.radio.i.a.a(getChannel()) == false) goto L5;
        return;
    L5:
        super.Li();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Xg() {
        if ((getPresenter(TopPresenter.class) instanceof RadioTopBarPresenter) == false) goto L6;
        BasePresenter r0 = getPresenter(TopPresenter.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter");
        ((RadioTopBarPresenter) r0).Ug();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Zb() {
        com.yy.hiyo.channel.base.bean.fansgroup.a r0 = ((FansClubPresenter) getPresenter(FansClubPresenter.class)).qf();
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L7:
        return CommonExtensionsKt.k(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    @NotNull
    public List<FansBadgeBean> b5() {
        List<FansBadgeBean> r0 = ((FansClubPresenter) getPresenter(FansClubPresenter.class)).pf();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r.m();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter
    public boolean dj() {
        if (isDestroyed() == false) goto L5;
        return false;
    L5:
        if (getChannel().T2().T9() == true) goto L8;
        return false;
    L8:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(VideoPresenter.class) == false) goto L10;
        boolean r1 = ((VideoPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(VideoPresenter.class)).nf();
    L12:
        if (r1 == true) goto L14;
    L22:
        boolean r0 = false;
    L23:
        Aj(r0);
        if (getChannel().R2().yf().isVideoMode() == true) goto L26;
        return false;
    L26:
        if (com.yy.hiyo.channel.cbase.module.radio.config.a.a.a() == false) goto L33;
        if (r1 == false) goto L29;
        if (r0 == true) goto L29;
        return false;
    L29:
        return true;
    L33:
        return false;
    L14:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(UserLinkMicPresenter.class) == false) goto L22;
        UserLinkMicPresenter r2 = (UserLinkMicPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(UserLinkMicPresenter.class);
        if (r2.mf() == false) goto L22;
        if (r2.Wf() != JoinMicType.JAT_VIDEO.getValue()) goto L22;
        if (r2.jg() == false) goto L22;
        r0 = true;
        goto L23
    L10:
        r1 = false;
        goto L12
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter
    protected boolean fj() {
        return true;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().R2().Y2(Cj());
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean jb() {
        return ((FansClubPresenter) getPresenter(FansClubPresenter.class)).jb();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Y(this.R);
        Runnable r0 = this.P;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        getChannel().R2().k1(Cj());
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        super.ta(r3);
        zj(com.yy.hiyo.channel.plugins.radio.i.a.a(getChannel()));
        CaptureScreenPresenter r4 = (CaptureScreenPresenter) getPresenter(CaptureScreenPresenter.class);
        if (r4 == null) goto L5;
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        Intrinsics.e(r0);
        r4.Wf(r0);
    L5:
        Dj();
        ((LinkMicBottomPresenter) getPresenter(LinkMicBottomPresenter.class)).yf().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), new l(this));
        new OnPaidLiveChangedListener((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), new RadioBottomPresenterV2$setContainer$2(this));
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public void x2(@Nullable FansBadgeBean r2) {
        super.x2(r2);
        ((FansClubPresenter) getPresenter(FansClubPresenter.class)).x2(r2);
    }

    public void zj(boolean r2) {
        if (r2 == false) goto L7;
        com.yy.hiyo.channel.component.bottombar.f r3 = xg();
        if (r3 == null) goto L9;
        r3.setMicView(0);
    L9:
        LinkMicBottomPresenter r4 = (LinkMicBottomPresenter) getViewModel(LinkMicBottomPresenter.class);
        if (r4 == null) goto L13;
        r4.zf();
        return;
    L13:
        return;
    L7:
        if (xg() == null) goto L9;
        Li();
        goto L9
    }
}
