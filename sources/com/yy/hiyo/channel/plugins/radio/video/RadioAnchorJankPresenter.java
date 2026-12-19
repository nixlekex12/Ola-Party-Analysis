package com.yy.hiyo.channel.plugins.radio.video;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.t1;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.u0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.video.live.CatonType;
import com.yy.hiyo.channel.plugins.radio.video.live.RadioLivePresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import com.yy.mediaservice.d0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioAnchorJankPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements t, com.yy.hiyo.voice.base.channelvoice.e {

    @NotNull
    public static final a p = null;
    private boolean h;
    private long i;
    private long j;
    private long k;
    private boolean l;

    @NotNull
    private final kotlin.j m;
    private final Runnable n;

    @NotNull
    private final Runnable o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.voice.base.channelvoice.f {
        final /* synthetic */ boolean a;
        final /* synthetic */ RadioAnchorJankPresenter b;

        b(boolean r1, RadioAnchorJankPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.voice.base.channelvoice.f
        public void a() {
        }

        @Override // com.yy.hiyo.voice.base.channelvoice.f
        public void b() {
            if (this.a == false) goto L5;
            ((ChannelToolsPresenter) this.b.getPresenter(ChannelToolsPresenter.class)).Uf();
            com.yy.hiyo.channel.cbase.channelhiido.f.a.L();
            return;
        L5:
            u.W(RadioAnchorJankPresenter.mf(this.b));
        }
    }

    static {
        p = new a(null);
    }

    public RadioAnchorJankPresenter() {
        this.m = kotlin.k.b(RadioAnchorJankPresenter$mCanShowCartonTips$2.INSTANCE);
        this.n = com.yy.hiyo.mvp.base.callback.n.f(this, new com.yy.hiyo.channel.plugins.radio.video.b(this));
        this.o = new c(this);
    }

    private final void Af() {
        if (this.l == false) goto L5;
        return;
    L5:
        this.l = true;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        d0 r1 = (d0) r0.U(d0.class);
        if (r1 == null) goto L12;
        r1.oF(this);
        return;
    L12:
        return;
    }

    private static final void Bf(RadioAnchorJankPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isDestroyed() == false) goto L5;
        return;
    L5:
        if (r4.hf() == false) goto L17;
        boolean r0 = u0.i(r4.vf());
        RadioPage r1 = r4.uf();
        if (r1 == null) goto L10;
        r1.O1(true, r0, new b(r0, r4));
    L10:
        r4.h = true;
        com.yy.hiyo.channel.cbase.channelhiido.f r5 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        if (r0 == false) goto L13;
        r5.M();
        return;
    L13:
        r5.r();
        return;
    }

    private final void Cf() {
        if (this.l == true) goto L5;
        return;
    L5:
        this.l = false;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        d0 r1 = (d0) r0.U(d0.class);
        if (r1 == null) goto L12;
        r1.Nv(this);
        return;
    L12:
        return;
    }

    public static /* synthetic */ void jf(RadioAnchorJankPresenter r0) {
        Bf(r0);
    }

    public static /* synthetic */ void kf(RadioAnchorJankPresenter r0) {
        xf(r0);
    }

    public static /* synthetic */ void lf(RadioAnchorJankPresenter r0, boolean r1) {
        yf(r0, r1);
    }

    public static final /* synthetic */ Runnable mf(RadioAnchorJankPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ RadioPage nf(RadioAnchorJankPresenter r0) {
        return r0.uf();
    }

    public static final /* synthetic */ boolean pf(RadioAnchorJankPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void qf(RadioAnchorJankPresenter r0, long r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void rf(RadioAnchorJankPresenter r0, boolean r1) {
        r0.h = r1;
    }

    private final boolean sf() {
        if (this.h == false) goto L6;
        return false;
    L6:
        if (((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).vf() == true) goto L9;
        return false;
    L9:
        if (u0.i(vf()) == false) goto L11;
        long r2 = 0;
    L13:
        if ((SystemClock.elapsedRealtime() - this.i) <= r2) goto L16;
        return true;
    L16:
        return false;
    L11:
        r2 = 300000;
        goto L13
    }

    private final boolean tf() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    private final RadioPage uf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        if ((r0 instanceof RadioPage) == true) goto L7;
        return null;
    L7:
        return (RadioPage) r0;
    }

    private final int vf() {
        return ((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).tf();
    }

    private final void wf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (hf() == false) goto L10;
        com.yy.weight.extensions.k.w(this, new RadioAnchorJankPresenter$hideJankTips$1(this));
        u.Y(this.o);
        return;
    }

    private static final void xf(RadioAnchorJankPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wf();
    }

    private static final void yf(RadioAnchorJankPresenter r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == true) goto L9;
        if (r2 == false) goto L6;
        CatonType r3 = CatonType.ROBOT;
    L7:
        ((RadioTopBarPresenter) r1.getPresenter(RadioTopBarPresenter.class)).Yg(r3);
        return;
    L6:
        r3 = CatonType.NETWORK;
        goto L7
    }

    @Override // com.yy.hiyo.voice.base.channelvoice.e
    public void B4(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "uid");
        if (tf() == true) goto L6;
        return;
    L6:
        if (isDestroyed() == false) goto L8;
        return;
    L8:
        if (hf() == false) goto L29;
        com.yy.base.logger.m.l("RadioAnchorJankPresenter", "onAnchorLag uid[" + r3 + "] lagLevel[" + r4 + ']', new Object[0]);
        if (r4 != 2) goto L16;
        if (sf() == false) goto L16;
        u.W(this.n);
        return;
    L16:
        if (r4 == 1) goto L18;
        return;
    L18:
        if (this.h == false) goto L28;
        boolean r5 = u0.i(vf());
        Runnable r6 = this.o;
        if (r5 == false) goto L22;
        long r0 = 0;
    L23:
        u.X(r6, r0);
        return;
    L22:
        r0 = 3000;
        goto L23
    L28:
        return;
    }

    @Override // com.yy.hiyo.voice.base.channelvoice.e
    public void F4(final boolean r9, int r10, float r11) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (hf() == false) goto L25;
        com.yy.hiyo.voice.base.channelvoice.c r0 = com.yy.hiyo.voice.base.channelvoice.c.a;
        if ((System.currentTimeMillis() - r0.b().getLong("radio_live_caton_tip", 0)) >= 1800000) goto L11;
        return;
    L11:
        if ((SystemClock.elapsedRealtime() - this.j) >= this.k) goto L13;
        return;
    L13:
        StringBuilder r1 = new StringBuilder();
        r1.append("onAnchorLagV2 config networkQuality:");
        t1.a r2 = t1.b;
        r1.append(r2.b());
        r1.append(" rate:");
        r1.append(r2.a());
        com.yy.base.logger.m.l("RadioAnchorJankPresenter", r1.toString(), new Object[0]);
        if (r10 < r2.b()) goto L16;
        boolean r12 = true;
    L17:
        if (r9 == true) goto L21;
        if (r12 == true) goto L21;
        if (r11 <= r2.a()) goto L21;
        return;
    L21:
        com.yy.base.logger.m.l("RadioAnchorJankPresenter", "onAnchorLagV2 robotCaton:" + r9 + " networkCaton:" + r12 + " rate:" + r11, new Object[0]);
        u.W(new d(this, r9));
        SharedPreferences.Editor r13 = r0.b().edit();
        Intrinsics.checkNotNullExpressionValue(r13, "editor");
        r13.putLong("radio_live_caton_tip", System.currentTimeMillis());
        r13.apply();
        return;
    L16:
        r12 = false;
        goto L17
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        zf((ChannelPageContext) r1);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r7) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r7 == null) goto L7;
        Integer r0 = Integer.valueOf(r7.a);
    L8:
        int r1 = com.yy.hiyo.channel.cbase.module.radio.c.i;
        if (r0 != null) goto L12;
    L14:
        int r2 = com.yy.hiyo.channel.cbase.module.radio.c.j;
        boolean r4 = true;
        if (r0 != null) goto L18;
    L20:
        int r3 = com.yy.hiyo.channel.cbase.module.radio.c.a;
        if (r0 != null) goto L24;
    L26:
        r4 = false;
    L27:
        if (r4 == true) goto L29;
        int r5 = com.yy.appbase.notify.a.l;
        if (r0 != null) goto L36;
        return;
    L36:
        if (r0.intValue() != r5) goto L42;
        this.j = SystemClock.elapsedRealtime();
        Object r8 = r7.b;
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.appbase.ui.toast.ToastMessage");
        this.k = ((com.yy.appbase.ui.toast.g) r8).b;
        ((RadioTopBarPresenter) getPresenter(RadioTopBarPresenter.class)).Og();
        return;
    L42:
        return;
    L29:
        if (((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).vf() == true) goto L31;
        wf();
        u.Z(this.o);
        u.Z(this.n);
        this.i = 0;
        Cf();
        return;
    L31:
        Af();
        return;
    L24:
        if (r0.intValue() != r3) goto L26;
    L18:
        if (r0.intValue() != r2) goto L20;
    L12:
        if (r0.intValue() != r1) goto L14;
        wf();
        u.Z(this.o);
        u.Z(this.n);
        this.i = 0;
        return;
    L7:
        r0 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.i, this);
        z.i().t(com.yy.appbase.notify.a.l, this);
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.a, this);
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.j, this);
        Cf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        zf((ChannelPageContext) r1);
    }

    public void zf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.i, this);
        z.i().p(com.yy.appbase.notify.a.l, this);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.a, this);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.j, this);
        Af();
    }
}
