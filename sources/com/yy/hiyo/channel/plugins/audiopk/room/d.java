package com.yy.hiyo.channel.plugins.audiopk.room;

import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.hat.HatPresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.holder.SeatMenuPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel;
import com.yy.hiyo.channel.plugins.audiopk.pk.media.LinkMicMediaPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.AudioPKGiftPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.point.PkPointProxyPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultViewModel;
import com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.start.PkStartAnimPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.surrender.PkSurrenderPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.timer.PkTimerPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.warning.PkWarningViewModel;
import com.yy.hiyo.channel.plugins.audiopk.room.bottombar.AudioPkBottomPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatMenuPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.yy.hiyo.channel.plugins.voiceroom.a<com.yy.hiyo.channel.plugins.voiceroom.b, AudioPkContext> {
    private final int o;

    @Nullable
    private AudioPkPreparePresenter p;

    @Nullable
    private com.yy.hiyo.channel.plugins.voiceroom.b q;
    private boolean r;

    @Nullable
    private com.yy.hiyo.pk.base.audio.a s;

    @Nullable
    private com.yy.hiyo.pk.base.audio.d t;

    public static final class a implements f {
        final /* synthetic */ d a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.b b;
        final /* synthetic */ AudioPkContext c;

        a(d r1, com.yy.hiyo.channel.plugins.voiceroom.b r2, AudioPkContext r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void c(d r0) {
            d(r0);
        }

        private static final void d(d r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            d.S0(r1);
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.room.f
        public void a() {
            m.l("AudioPkPlugin", "onWindowShown", new Object[0]);
            final d r0 = this.a;
            u.X(new c(r0), 1000);
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.room.f
        public void b(boolean r4, int r5, int r6) {
            d r7 = this.a;
            com.yy.hiyo.channel.plugins.voiceroom.b r0 = this.b;
            AudioPkContext r1 = this.c;
            boolean r2 = true;
            if (r4 == true) goto L5;
        L8:
            d.T0(r7, r0, r1, r2);
            d.S0(this.a);
            return;
        L5:
            if (r5 == TeamTheme.TEAM_THEME_ICE.getValue()) goto L8;
            r2 = false;
            goto L8
        }
    }

    public d(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull com.yy.hiyo.channel.cbase.j r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
        this.o = r7;
    }

    public static final /* synthetic */ void S0(d r0) {
        r0.h1();
    }

    public static final /* synthetic */ void T0(d r0, com.yy.hiyo.channel.plugins.voiceroom.b r1, ChannelPageContext r2, boolean r3) {
        r0.i1(r1, r2, r3);
    }

    private final Class<? extends d0> X0() {
        return AudioPkBottomPresenter.class;
    }

    private final void e1(com.yy.hiyo.channel.plugins.voiceroom.b r3, AudioPkContext r4) {
        r4.getPresenter(LinkMicMediaPresenter.class);
        r4.getPresenter(PkSurrenderPresenter.class);
        r4.getPresenter(PkPointProxyPresenter.class);
        r4.getPresenter(HatPresenter.class);
        YYPlaceHolderView r0 = r3.l(R.id.pkStartHolder);
        if (r0 == null) goto L5;
        ((PkStartAnimPresenter) r4.getPresenter(PkStartAnimPresenter.class)).ta(r0);
    L5:
        YYPlaceHolderView r1 = r3.l(R.id.pkTopHolder);
        if (r1 == null) goto L8;
        ((PkTopPresenter) r4.getPresenter(PkTopPresenter.class)).ta(r1);
    L8:
        YYPlaceHolderView r2 = r3.l(R.id.bgPkSvgaHolder);
        if (r2 == null) goto L11;
        ((AudioPKGiftPresenter) r4.getPresenter(AudioPKGiftPresenter.class)).ta(r2);
    L11:
        YYPlaceHolderView r5 = r3.l(R.id.pkContributionHolder);
        if (r5 == null) goto L14;
        ((PkContributionPresenter) r4.getPresenter(PkContributionPresenter.class)).ta(r5);
    L14:
        YYPlaceHolderView r6 = r3.l(R.id.pkBottomHolder);
        if (r6 == null) goto L17;
        ((PkSeatBottomPresenter) r4.getPresenter(PkSeatBottomPresenter.class)).ta(r6);
    L17:
        YYPlaceHolderView r7 = r3.l(R.id.pkTimerHolder);
        if (r7 == null) goto L20;
        ((PkTimerPresenter) r4.getPresenter(PkTimerPresenter.class)).ta(r7);
    L20:
        YYPlaceHolderView r8 = r3.l(R.id.pkResultHolder);
        if (r8 == null) goto L23;
        ((PkResultViewModel) r4.getPresenter(PkResultViewModel.class)).ta(r8);
    L23:
        YYPlaceHolderView r9 = r3.l(R.id.pkJoinAnimHolder);
        if (r9 == null) goto L26;
        ((JoinAnimViewModel) r4.getPresenter(JoinAnimViewModel.class)).ta(r9);
    L26:
        YYPlaceHolderView r10 = r3.l(R.id.pkFullWarningHolder);
        if (r10 == null) goto L29;
        ((PkWarningViewModel) r4.getPresenter(PkWarningViewModel.class)).ta(r10);
    L29:
        IAudioPkModulePresenter r11 = (IAudioPkModulePresenter) r4.getPresenter(IAudioPkModulePresenter.class);
    }

    private final void h1() {
        AudioPkPreparePresenter r0 = this.p;
        Intrinsics.e(r0);
        if (r0.isDestroyed() == false) goto L5;
        return;
    L5:
        if (this.r == true) goto L12;
        com.yy.hiyo.channel.plugins.voiceroom.b r1 = this.q;
        if (r1 == null) goto L13;
        this.r = true;
        Intrinsics.e(r1);
        super.p0(r1, r());
        return;
    L13:
        return;
    }

    private final void i1(com.yy.hiyo.channel.plugins.voiceroom.b r3, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4, boolean r5) {
        AudioPkPreparePresenter r1 = this.p;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.isDestroyed());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L9;
        return;
    L9:
        YYPlaceHolderView r6 = r3.l(R.id.themeHolder);
        if (r6 == null) goto L12;
        ((ThemePresenter) r4.getPresenter(ThemePresenter.class)).ta(r6);
    L12:
        if (r5 == false) goto L14;
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.pk.base.a.a;
    L15:
        if (r5 == false) goto L17;
        int r8 = R.drawable.audio_pk_blue_vs_red_bg_min;
    L18:
        ((ThemePresenter) r4.getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(r8, r7, true));
        return;
    L17:
        r8 = R.drawable.audio_pk_red_vs_blue_bg_min;
        goto L18
    L14:
        r7 = com.yy.hiyo.pk.base.a.c;
        goto L15
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ void D(com.yy.hiyo.channel.cbase.c r1, com.yy.hiyo.channel.cbase.context.c r2) {
        f1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (AudioPkContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return AudioPkPresenter.class;
    }

    @NotNull
    protected b U0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new b(r2, this);
    }

    @NotNull
    protected AudioPkContext V0(@NotNull ChannelPluginData r10) {
        Intrinsics.checkNotNullParameter(r10, "pluginData");
        com.yy.hiyo.channel.plugins.audiopk.pk.data.b r0 = new com.yy.hiyo.channel.plugins.audiopk.pk.data.b();
        this.s = r0;
        Intrinsics.e(r0);
        this.t = new com.yy.hiyo.channel.plugins.audiopk.pk.data.c(r0);
        e0 r3 = getChannel();
        EnterParam r4 = p();
        com.yy.hiyo.pk.base.audio.a r6 = this.s;
        Intrinsics.e(r6);
        com.yy.hiyo.pk.base.audio.d r7 = this.t;
        Intrinsics.e(r7);
        return new AudioPkContext(r3, r4, r10, r6, r7, this.o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> Z0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((AudioPkContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    public boolean a1() {
        return true;
    }

    protected void b1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull AudioPkContext r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.l0(r2, r3);
        e1(r2, r3);
    }

    protected void d1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull AudioPkContext r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.m0(r2, r3);
        if (a1() == false) goto L6;
        ((SeatLocationPresenter) r3.getPresenter(SeatLocationPresenter.class)).lf(Z0());
        return;
    }

    protected void f1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull AudioPkContext r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        m.l("AudioPkPlugin", "initPresenter", new Object[0]);
        this.q = r4;
        this.p = (AudioPkPreparePresenter) r5.getPresenter(AudioPkPreparePresenter.class);
        i1(r4, r5, true);
        if (this.t == null) goto L5;
        AudioPkPreparePresenter r0 = this.p;
        Intrinsics.e(r0);
        com.yy.hiyo.pk.base.audio.d r1 = this.t;
        Intrinsics.e(r1);
        r0.tf(r1, new a(this, r4, r5));
        return;
    L5:
        h1();
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public long g0() {
        return 500;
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
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, AudioPkSeatPresenter.class), o.a(SeatMenuPresenter.class, AudioPkSeatMenuPresenter.class), o.a(BottomPresenter.class, X0())}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void l() {
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a.a();
        this.s = null;
        com.yy.hiyo.pk.base.audio.d r1 = this.t;
        if (r1 == null) goto L5;
        r1.g1(e());
    L5:
        this.t = null;
        super.l();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        b1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (AudioPkContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        d1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (AudioPkContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void p0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        f1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (AudioPkContext) r2);
    }
}
