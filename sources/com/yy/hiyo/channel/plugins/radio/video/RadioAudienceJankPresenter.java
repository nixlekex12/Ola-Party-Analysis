package com.yy.hiyo.channel.plugins.radio.video;

import android.os.SystemClock;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.mediaservice.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioAudienceJankPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements t {

    @NotNull
    public static final a q = null;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;
    private boolean j;
    private boolean k;
    private long l;
    private long m;
    private boolean n;

    @NotNull
    private final Runnable o;

    @NotNull
    private final w0 p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.voice.base.channelvoice.f {
        final /* synthetic */ RadioAudienceJankPresenter a;

        b(RadioAudienceJankPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.voice.base.channelvoice.f
        public void a() {
        }

        @Override // com.yy.hiyo.voice.base.channelvoice.f
        public void b() {
            ((ChannelToolsPresenter) this.a.getPresenter(ChannelToolsPresenter.class)).Uf();
            com.yy.hiyo.channel.cbase.channelhiido.f.a.L();
        }
    }

    static {
        q = new a(null);
    }

    public RadioAudienceJankPresenter() {
        this.h = kotlin.k.b(RadioAudienceJankPresenter$cartonCheckDelay$2.INSTANCE);
        this.i = kotlin.k.b(RadioAudienceJankPresenter$mCanShowCartonTips$2.INSTANCE);
        this.o = new e(this);
        this.p = new RadioAudienceJankPresenter$playerListener$1(this);
    }

    private final void Af() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (this.j == true) goto L8;
        return;
    L8:
        if (this.k == true) goto L10;
        return;
    L10:
        if (yf() == true) goto L32;
        com.yy.base.logger.m.l("RadioAudienceJankPresenter", "onJank", new Object[0]);
        if (((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Nf() != 2) goto L25;
        Object r0 = v.r().i(com.yy.hiyo.channel.b.t);
        if ((r0 instanceof Boolean) == false) goto L16;
        Boolean r1 = (Boolean) r0;
    L18:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L20;
    L26:
        RadioPage r2 = xf();
        if (r2 == null) goto L33;
        r2.V0(true);
        return;
    L33:
        return;
    L20:
        if ((SystemClock.elapsedRealtime() - this.m) <= 300000) goto L25;
        RadioPage r3 = xf();
        if (r3 == null) goto L24;
        r3.l3(true, new b(this));
    L24:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.M();
        this.m = SystemClock.elapsedRealtime();
        goto L26
    L16:
        r1 = null;
    L25:
        Bf();
        goto L26
    }

    private final void Bf() {
        long r0 = SystemClock.elapsedRealtime();
        if ((r0 - this.l) <= 300000) goto L6;
        com.yy.base.logger.m.l("RadioAudienceJankPresenter", "toastJankTips", new Object[0]);
        ToastUtils.l(com.yy.base.g.b, R.string.short_tips_anchor_bad_net);
        this.l = r0;
        return;
    }

    public static /* synthetic */ void jf(RadioAudienceJankPresenter r0) {
        uf(r0);
    }

    public static final /* synthetic */ int kf(RadioAudienceJankPresenter r0) {
        return r0.vf();
    }

    public static final /* synthetic */ Runnable lf(RadioAudienceJankPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ boolean mf(RadioAudienceJankPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ RadioPage nf(RadioAudienceJankPresenter r0) {
        return r0.xf();
    }

    public static final /* synthetic */ boolean pf(RadioAudienceJankPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ void qf(RadioAudienceJankPresenter r0, boolean r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void rf(RadioAudienceJankPresenter r0, long r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void sf(RadioAudienceJankPresenter r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void tf(RadioAudienceJankPresenter r0, boolean r1) {
        r0.k = r1;
    }

    private static final void uf(RadioAudienceJankPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Af();
    }

    private final int vf() {
        return ((Number) this.h.getValue()).intValue();
    }

    private final boolean wf() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    private final RadioPage xf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        if ((r0 instanceof RadioPage) == true) goto L7;
        return null;
    L7:
        return (RadioPage) r0;
    }

    private final boolean yf() {
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L5;
    L8:
        return true;
    L5:
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).mf() == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        zf((ChannelPageContext) r1);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        String r0 = null;
        if (r5 == null) goto L8;
        Integer r1 = Integer.valueOf(r5.a);
    L9:
        int r2 = com.yy.hiyo.channel.cbase.module.radio.c.g;
        if (r1 != null) goto L13;
    L22:
        int r6 = com.yy.hiyo.channel.cbase.module.radio.c.h;
        if (r1 != null) goto L26;
        return;
    L26:
        if (r1.intValue() != r6) goto L30;
        this.n = true;
        Function0<Unit> r7 = new AnonymousClass2(this);
    L28:
        com.yy.weight.extensions.k.w(this, r7);
        return;
    L30:
        return;
    L13:
        if (r1.intValue() != r2) goto L22;
        Object r8 = r5.b;
        if ((r8 instanceof String) == false) goto L17;
        r0 = (String) r8;
    L17:
        if (r0 != null) goto L19;
    L21:
        this.m = 0;
        this.l = 0;
        this.j = false;
        this.n = false;
        r7 = new AnonymousClass1(this);
        goto L28
    L19:
        if (Intrinsics.c(r0, e()) == true) goto L21;
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.g, this);
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.h, this);
        RadioPage r0 = xf();
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.cbase.module.radio.live.a.C1234a.a(r0, false, null, 2, null);
    L5:
        RadioPage r1 = xf();
        if (r1 == null) goto L9;
        r1.V0(false);
    L9:
        if (wf() == false) goto L12;
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).hg(this.p);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        zf((ChannelPageContext) r1);
    }

    public void zf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.g, this);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.h, this);
        if (wf() == false) goto L8;
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Kf(this.p);
        if (((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Rf() == null) goto L9;
        this.j = true;
        return;
    L9:
        return;
    }
}
