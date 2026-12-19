package com.yy.hiyo.channel.plugins.radio.video.live;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.ToastUtils;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.u0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.RadioToolsHelper;
import com.yy.hiyo.channel.plugins.radio.forecast.ForeCastPresenter;
import com.yy.hiyo.channel.plugins.radio.previewsnapshot.PreviewSnapShotPresenter;
import com.yy.hiyo.channel.plugins.radio.screenrecord.CaptureScreenPresenter;
import com.yy.hiyo.channel.plugins.radio.video.RadioAnchorJankPresenter;
import com.yy.hiyo.channel.v2;
import com.yy.mediaservice.d0;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioLivePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.framework.core.t {

    @NotNull
    public static final a s = null;
    private static int t;
    private static int u;
    private boolean h;
    private boolean i;
    private int j;
    private volatile boolean k;
    private volatile boolean l;
    private int m;
    private boolean n;

    @NotNull
    private com.yy.appbase.util.m o;

    @NotNull
    private Runnable p;

    @NotNull
    private b q;

    @NotNull
    private final Runnable r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.mediaservice.rtc.callback.f {
        final /* synthetic */ RadioLivePresenter a;

        b(RadioLivePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(RadioLivePresenter r0) {
            b(r0);
        }

        private static final void b(RadioLivePresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.isDestroyed() == false) goto L5;
            return;
        L5:
            ((PreviewSnapShotPresenter) r1.getPresenter(PreviewSnapShotPresenter.class)).jf();
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void P() {
            super.P();
            com.yy.base.taskexecutor.u.Y(RadioLivePresenter.pf(this.a));
            com.yy.base.taskexecutor.u.X(RadioLivePresenter.pf(this.a), 500);
            if (RadioLivePresenter.qf(this.a) == true) goto L5;
            return;
        L5:
            if (RadioLivePresenter.nf(this.a) == true) goto L9;
            RadioLivePresenter.rf(this.a, true);
            final RadioLivePresenter r0 = this.a;
            com.yy.base.taskexecutor.u.W(new p(r0));
            return;
        }
    }

    static {
        s = new a(null);
        t = 1;
        u = 2;
    }

    public RadioLivePresenter() {
        com.yy.hiyo.voice.base.channelvoice.c r0 = com.yy.hiyo.voice.base.channelvoice.c.a;
        boolean r3 = true;
        this.h = r0.b().getBoolean("CAMERA_TYPE", true);
        if (r0.b().getInt("MIRROR_TYPE", u) == u) goto L6;
        r3 = false;
    L6:
        this.i = r3;
        com.yy.hiyo.channel.cbase.module.common.a r1 = com.yy.hiyo.channel.cbase.module.common.a.a;
        if (r1.a() == false) goto L9;
        int r2 = r1.g();
    L10:
        this.j = r2;
        this.o = new com.yy.appbase.util.m();
        this.p = new l(this);
        this.q = new b(this);
        this.r = new m(this);
        return;
    L9:
        r2 = r1.f();
        goto L10
    }

    private static final void Af(RadioLivePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.zf();
        r2.l = true;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.channel.cbase.module.radio.c.a, -1));
    }

    private final void Bf(int r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "livequality");
        r0.f("ifield", r4);
        com.yy.hiyo.channel.cbase.module.common.a r5 = com.yy.hiyo.channel.cbase.module.common.a.a;
        r0.f("ifieldtwo", r5.h());
        if (r5.k() == false) goto L5;
        int r6 = r5.h();
    L6:
        r0.f("ifieldthree", r6);
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L5:
        r6 = u0.e();
        goto L6
    }

    private static final void Df(RadioLivePresenter r4, Integer r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isDestroyed() == false) goto L5;
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        r4.m = r5.intValue();
        com.yy.yylite.commonbase.hiido.i.I("live/beautylevel", 0, String.valueOf(r5));
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "BEAUTY_DEVICE");
        r0.f("ifield", r4.m);
        r0.f("ifieldtwo", com.yy.base.utils.xml.a.c());
        r0.h("sfield", Build.MODEL);
        r0.h("sfieldtwo", com.yy.base.utils.u.e());
        r0.h("sfieldthree", Build.VERSION.RELEASE);
        com.yy.yylite.commonbase.hiido.i.M(r0);
        int r6 = r5.intValue();
        boolean r1 = false;
        if (r6 >= 0) goto L8;
    L10:
        if (r1 == false) goto L13;
        r4.b0();
        return;
    L13:
        return;
    L8:
        if (r6 >= 3) goto L10;
        r1 = true;
        goto L10
    }

    private final void Ef() {
        com.yy.base.logger.m.l("RadioLivePresenterV2", "startStreamingInner", new Object[0]);
        int r2 = 1;
        this.k = true;
        this.l = false;
        if (u0.i(this.j) == true) goto L8;
        com.yy.hiyo.channel.cbase.module.common.a r1 = com.yy.hiyo.channel.cbase.module.common.a.a;
        if (r1.a() == false) goto L8;
        int r3 = r1.h();
        this.j = r3;
        SharedPreferences.Editor r4 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
        Intrinsics.checkNotNullExpressionValue(r4, "editor");
        r4.putInt("anchor_last_quality", r3);
        r4.apply();
    L8:
        if (this.h == false) goto L10;
        c0 r5 = ServiceManagerProxy.d();
        Intrinsics.e(r5);
        ((d0) r5.U(d0.class)).JH(this.i);
    L10:
        com.yy.hiyo.channel.cbase.c r6 = bf();
        RadioPage r7 = null;
        if ((r6 instanceof RadioPage) == false) goto L13;
        RadioPage r8 = (RadioPage) r6;
    L15:
        if (r8 == null) goto L29;
        ViewGroup r9 = r8.getPreviewView();
        if (r9 == null) goto L29;
        int r10 = this.j;
        if (r10 != 3) goto L21;
        PreviewQuality r11 = PreviewQuality.NORMAL;
    L28:
        com.yy.mediaservice.rtc.bean.b r12 = new com.yy.mediaservice.rtc.bean.b.a(e()).i(this.h).e(PreviewMode.NORMAL).f(true).g(r11).c(2).b(true).a();
        c0 r13 = ServiceManagerProxy.d();
        Intrinsics.e(r13);
        ((d0) r13.U(d0.class)).TE(r9, r12);
        goto L29
    L21:
        if (r10 != 4) goto L23;
    L26:
        r11 = PreviewQuality.HIGH;
        goto L28
    L23:
        if (r10 != 5) goto L26;
        r11 = PreviewQuality.EXTRA_HIGH;
    L29:
        com.yy.hiyo.channel.cbase.c r0 = bf();
        if ((r0 instanceof RadioPage) == false) goto L32;
        r7 = (RadioPage) r0;
    L32:
        if (r7 == null) goto L34;
        this.o.a(r7.a0());
    L34:
        com.yy.hiyo.channel.cbase.channelhiido.f r14 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        if (u0.i(this.j) == true) goto L38;
        r2 = 2;
    L38:
        r14.m(r2);
        SharedPreferences.Editor r15 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
        Intrinsics.checkNotNullExpressionValue(r15, "editor");
        r15.putLong("radio_live_caton_tip", 0);
        r15.apply();
        Bf(this.j);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.cbase.module.radio.c.j));
        getPresenter(RadioAnchorJankPresenter.class);
        return;
    L13:
        r8 = null;
        goto L15
    }

    private static final void Gf(RadioLivePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        SharedPreferences.Editor r0 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("CAMERA_TYPE", r2.h);
        r0.apply();
    }

    private final void If(int r4) {
        com.yy.base.logger.m.l("RadioLivePresenterV2", "switchCodeRate,[codeRate:" + r4 + " mLiveQualityLevel:" + this.j + "] ", new Object[0]);
        if (r4 != this.j) goto L5;
        return;
    L5:
        if (u0.a(r4) == false) goto L24;
        this.j = r4;
        if (r4 != 3) goto L10;
        PreviewQuality r5 = PreviewQuality.NORMAL;
    L17:
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((d0) r0.U(d0.class)).NB(r5);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.cbase.module.radio.c.i));
        if (u0.i(this.j) == false) goto L20;
        Context r6 = com.yy.base.g.b;
        int r1 = R.string.short_tips_switch_to_hd;
    L21:
        ToastUtils.l(r6, r1);
        return;
    L20:
        r6 = com.yy.base.g.b;
        r1 = R.string.short_tips_switch_to_sd;
        goto L21
    L10:
        if (r4 != 4) goto L12;
    L15:
        r5 = PreviewQuality.HIGH;
        goto L17
    L12:
        if (r4 != 5) goto L15;
        r5 = PreviewQuality.EXTRA_HIGH;
        goto L17
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b0() {
        Object r0 = ((ChannelPageContext) getMvpContext()).getPresenter(RadioToolsHelper.class);
        if ((r0 instanceof com.yy.hiyo.channel.plugins.radio.base.a) == false) goto L5;
        com.yy.hiyo.channel.plugins.radio.base.a r1 = (com.yy.hiyo.channel.plugins.radio.base.a) r0;
    L6:
        if (r1 == null) goto L9;
        r1.p8(this.m);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void jf(RadioLivePresenter r0) {
        Af(r0);
    }

    public static /* synthetic */ void kf(RadioLivePresenter r0) {
        Gf(r0);
    }

    public static /* synthetic */ void lf(RadioLivePresenter r0, Integer r1) {
        Df(r0, r1);
    }

    public static /* synthetic */ void mf(RadioLivePresenter r0) {
        uf(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n1() {
        if (this.m >= 2) goto L11;
        com.yy.base.logger.m.l("RadioLivePresenterV2", "destroyOrangeFilter", new Object[0]);
        Object r0 = ((ChannelPageContext) getMvpContext()).getPresenter(RadioToolsHelper.class);
        if ((r0 instanceof com.yy.hiyo.channel.plugins.radio.base.a) == false) goto L7;
        com.yy.hiyo.channel.plugins.radio.base.a r1 = (com.yy.hiyo.channel.plugins.radio.base.a) r0;
    L8:
        if (r1 == null) goto L12;
        r1.n1();
        return;
    L12:
        return;
    L7:
        r1 = null;
        goto L8
    }

    public static final /* synthetic */ boolean nf(RadioLivePresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ Runnable pf(RadioLivePresenter r0) {
        return r0.p;
    }

    public static final /* synthetic */ boolean qf(RadioLivePresenter r0) {
        return r0.xf();
    }

    public static final /* synthetic */ void rf(RadioLivePresenter r0, boolean r1) {
        r0.n = r1;
    }

    private final RadioPage sf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        return (RadioPage) r0;
    }

    private static final void uf(RadioLivePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        ((ForeCastPresenter) r1.getPresenter(ForeCastPresenter.class)).pf();
    }

    private final boolean xf() {
        if (getChannel().t().baseInfo.isLoopMicRoom() == false) goto L5;
    L7:
        return false;
    L5:
        if (getChannel().R2().yf().isVideoMode() == false) goto L7;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Cf() {
        if (this.k == true) goto L5;
    L8:
        com.yy.mediaservice.room.a r0 = getChannel().D3().N8();
        if (r0 == null) goto L11;
        r0.S(this.q);
    L11:
        com.yy.base.taskexecutor.u.X(this.p, 3000);
        sf().N0(true);
        ((CaptureScreenPresenter) getPresenter(CaptureScreenPresenter.class)).Xf(new com.yy.hiyo.channel.plugins.radio.screenrecord.r(bf().r(), bf().o()));
        Ef();
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) ((ChannelPageContext) getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new n(this));
        return;
    L5:
        if (this.l == true) goto L8;
        com.yy.base.logger.m.w("RadioLivePresenterV2", "already been streaming", new Object[0]);
    }

    public final void Ff() {
        if (this.k == true) goto L5;
    L7:
        com.yy.base.logger.m.w("RadioLivePresenterV2", "you had never start streaming!", new Object[0]);
    L8:
        this.k = false;
        this.l = false;
        n1();
        sf().N0(false);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.cbase.module.radio.c.j));
        com.yy.hiyo.channel.cbase.c r0 = bf();
        if ((r0 instanceof RadioPage) == false) goto L11;
        RadioPage r1 = (RadioPage) r0;
    L12:
        if (r1 == null) goto L15;
        this.o.b(r1.a0());
        return;
    L15:
        return;
    L11:
        r1 = null;
        goto L12
    L5:
        if (this.l == true) goto L7;
        com.yy.base.logger.m.l("RadioLivePresenterV2", "stopStreaming", new Object[0]);
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        ((d0) r2.U(d0.class)).ON();
        goto L8
    }

    public final void Hf() {
        com.yy.base.logger.m.l("RadioLivePresenterV2", "switchCameraMirror", new Object[0]);
        if (this.h == false) goto L9;
        this.i = !this.i;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((d0) r0.U(d0.class)).JH(this.i);
        SharedPreferences.Editor r1 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
        Intrinsics.checkNotNullExpressionValue(r1, "editor");
        if (this.i == false) goto L7;
        int r2 = u;
    L8:
        r1.putInt("MIRROR_TYPE", r2);
        r1.apply();
        return;
    L7:
        r2 = t;
        goto L8
    L9:
        StringBuilder r3 = new StringBuilder();
        r3.append("sdk 仅支持在前置摄像头下，开启镜像 setCameraMirror");
        new Exception().printStackTrace();
        r3.append(Unit.a);
        com.yy.base.logger.m.d("RadioLivePresenterV2", r3.toString(), new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        yf((ChannelPageContext) r1);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L21;
        Object r6 = r5.b;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r6).booleanValue() == false) goto L17;
        com.yy.base.taskexecutor.u.Z(this.r);
        if (this.l == true) goto L14;
        return;
    L14:
        if (this.k == false) goto L32;
        com.yy.base.logger.m.l("RadioLivePresenterV2", "resume streaming", new Object[0]);
        Ef();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.channel.cbase.module.radio.c.a, 1));
        return;
    L32:
        return;
    L17:
        if (this.k == true) goto L19;
        return;
    L19:
        if (this.l == true) goto L35;
        com.yy.base.logger.m.l("RadioLivePresenterV2", "post pausing task", new Object[0]);
        com.yy.base.taskexecutor.u.Z(this.r);
        com.yy.base.taskexecutor.u.X(this.r, 60000);
        return;
    L35:
        return;
    L21:
        if (r5 != null) goto L23;
    L25:
        r0 = false;
    L26:
        if (r0 == false) goto L37;
        Object r7 = r5.b;
        if ((r7 instanceof Integer) == false) goto L38;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Int");
        If(((Integer) r7).intValue());
        return;
    L38:
        return;
    L37:
        return;
    L23:
        if (r5.a != v2.b) goto L25;
    L5:
        if (r5.a != com.yy.framework.core.e.e) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("RadioLivePresenterV2", "onDestroy", new Object[0]);
        com.yy.base.taskexecutor.u.Y(this.p);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().t(v2.b, this);
        com.yy.mediaservice.room.a r0 = getChannel().D3().N8();
        if (r0 == null) goto L5;
        r0.k0(this.q);
    L5:
        com.yy.hiyo.channel.cbase.c r1 = bf();
        if ((r1 instanceof RadioPage) == false) goto L8;
        RadioPage r2 = (RadioPage) r1;
    L9:
        if (r2 == null) goto L12;
        this.o.b(r2.a0());
        return;
    L12:
        return;
    L8:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        yf((ChannelPageContext) r1);
    }

    public final void switchCamera() {
        com.yy.base.logger.m.l("RadioLivePresenterV2", "switchCamera,current usingFrontCam:" + this.h, new Object[0]);
        this.h = this.h ^ true;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        d0 r1 = (d0) r0.U(d0.class);
        r1.Kn(this.h);
        if (this.h == false) goto L5;
        r1.JH(this.i);
    L5:
        com.yy.base.taskexecutor.u.q(new o(this));
    }

    public final int tf() {
        return this.j;
    }

    public final boolean vf() {
        if (this.k == true) goto L5;
    L7:
        return false;
    L5:
        if (this.l == true) goto L7;
        return true;
    }

    public final boolean wf() {
        return this.h;
    }

    public void yf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        com.yy.base.logger.m.l("RadioLivePresenterV2", "init", new Object[0]);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().p(v2.b, this);
    }

    public final void zf() {
        if (this.k == true) goto L5;
        return;
    L5:
        if (this.l == true) goto L14;
        com.yy.base.logger.m.l("RadioLivePresenterV2", "pauseStreaming", new Object[0]);
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((d0) r0.U(d0.class)).ON();
        this.l = true;
        com.yy.hiyo.channel.cbase.c r1 = bf();
        if ((r1 instanceof RadioPage) == false) goto L9;
        RadioPage r2 = (RadioPage) r1;
    L10:
        if (r2 == null) goto L15;
        this.o.b(r2.a0());
        return;
    L15:
        return;
    L9:
        r2 = null;
        goto L10
    }
}
