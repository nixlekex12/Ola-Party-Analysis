package com.yy.hiyo.channel.plugins.innerpk.room;

import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.hat.HatPresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.holder.SeatMenuPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimViewModel;
import com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.AudioPKGiftPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultViewModel;
import com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.PkSeatBottomPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.timer.PkTimerPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.audiopk.room.bottombar.AudioPkBottomPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatMenuPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.innerpk.pk.contribution.InnerPkContributionPresenter;
import com.yy.hiyo.channel.plugins.innerpk.pk.join.InnerPkJoinAnimPresenter;
import com.yy.hiyo.channel.plugins.innerpk.pk.pkgift.InnerPkGiftPresenter;
import com.yy.hiyo.channel.plugins.innerpk.pk.result.InnerPkResultPresenter;
import com.yy.hiyo.channel.plugins.innerpk.pk.seatbottom.InnerPkSeatBottomPresenter;
import com.yy.hiyo.channel.plugins.innerpk.pk.start.InnerPkStartAnimPresenter;
import com.yy.hiyo.channel.plugins.innerpk.pk.timer.InnerPkTimerPresenter;
import com.yy.hiyo.channel.plugins.innerpk.pk.top.InnerPkTopPresenter;
import com.yy.hiyo.channel.plugins.innerpk.room.seat.InnerPkSeatPresenter;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.channel.plugins.voiceroom.a;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.pk.base.audio.bean.n;
import com.yy.hiyo.pk.base.audio.d;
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
public final class AudioInnerPkPlugin extends a<b, AudioPkContext> {
    private final int o;

    @Nullable
    private b p;
    private boolean q;

    @Nullable
    private d r;

    public AudioInnerPkPlugin(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
        this.o = r7;
    }

    public static final /* synthetic */ void S0(AudioInnerPkPlugin r0) {
        r0.f1();
    }

    private final Class<? extends d0> V0() {
        return AudioPkBottomPresenter.class;
    }

    private final void d1(b r3, AudioPkContext r4) {
        r4.getPresenter(HatPresenter.class);
        YYPlaceHolderView r0 = r3.l(R.id.pkStartHolder);
        if (r0 == null) goto L5;
        ((InnerPkStartAnimPresenter) r4.getPresenter(InnerPkStartAnimPresenter.class)).ta(r0);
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
        ((InnerPkResultPresenter) r4.getPresenter(InnerPkResultPresenter.class)).ta(r8);
    L23:
        YYPlaceHolderView r9 = r3.l(R.id.pkJoinAnimHolder);
        if (r9 == null) goto L26;
        ((InnerPkJoinAnimPresenter) r4.getPresenter(InnerPkJoinAnimPresenter.class)).ta(r9);
    L26:
        IAudioInnerPkModulePresenter r10 = (IAudioInnerPkModulePresenter) r4.getPresenter(IAudioInnerPkModulePresenter.class);
    }

    private final void f1() {
        if (Intrinsics.c(E().f(), Boolean.TRUE) == false) goto L5;
        return;
    L5:
        if (this.q == true) goto L12;
        b r0 = this.p;
        if (r0 == null) goto L13;
        this.q = true;
        Intrinsics.e(r0);
        super.p0(r0, r());
        return;
    L13:
        return;
    }

    private final void h1(b r5, ChannelPageContext<b> r6) {
        if (Intrinsics.c(E().f(), Boolean.TRUE) == false) goto L5;
        return;
    L5:
        n r1 = new n(TeamTheme.TEAM_THEME_ICE.getValue(), TeamTheme.TEAM_THEME_FIRE.getValue());
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a.M().n(r1);
        YYPlaceHolderView r7 = r5.l(R.id.themeHolder);
        if (r7 == null) goto L8;
        ((ThemePresenter) r6.getPresenter(ThemePresenter.class)).ta(r7);
    L8:
        com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.pk.base.a.a;
        ((ThemePresenter) r6.getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.audio_pk_blue_vs_red_bg_min, r8, true));
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ void D(c r1, com.yy.hiyo.channel.cbase.context.c r2) {
        e1((b) r1, (AudioPkContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return AudioInnerPkPresenter.class;
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.audiopk.room.b T0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new com.yy.hiyo.channel.plugins.audiopk.room.b(r2, this);
    }

    @NotNull
    protected AudioPkContext U0(@NotNull ChannelPluginData r10) {
        Intrinsics.checkNotNullParameter(r10, "pluginData");
        AudioInnerPkDataImpl r6 = ((com.yy.hiyo.channel.plugins.innerpk.services.b) getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).Nh(e());
        this.r = new com.yy.hiyo.channel.plugins.innerpk.services.data.c(getChannel(), r6);
        e0 r3 = getChannel();
        EnterParam r4 = p();
        d r7 = this.r;
        Intrinsics.e(r7);
        return new AudioPkContext(r3, r4, r10, r6, r7, this.o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> X0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((AudioPkContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    public boolean Z0() {
        return true;
    }

    protected void a1(@NotNull b r2, @NotNull AudioPkContext r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.l0(r2, r3);
        d1(r2, r3);
    }

    protected void b1(@NotNull b r2, @NotNull AudioPkContext r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.m0(r2, r3);
        if (Z0() == false) goto L6;
        ((SeatLocationPresenter) r3.getPresenter(SeatLocationPresenter.class)).lf(X0());
        return;
    }

    protected void e1(@NotNull b r4, @NotNull AudioPkContext r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        com.yy.base.logger.m.l("AudioInnerPkPlugin", "initPresenter", new Object[0]);
        this.p = r4;
        h1(r4, r5);
        ((com.yy.hiyo.channel.plugins.innerpk.services.b) getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).n7(e(), new AudioInnerPkPlugin$initPresenter$1(this));
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public long g0() {
        return 500;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ c h(AbsChannelWindow r1) {
        return T0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return U0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, InnerPkSeatPresenter.class), o.a(AudioPkSeatPresenter.class, InnerPkSeatPresenter.class), o.a(SeatMenuPresenter.class, AudioPkSeatMenuPresenter.class), o.a(BottomPresenter.class, V0()), o.a(AudioPKGiftPresenter.class, InnerPkGiftPresenter.class), o.a(PkContributionPresenter.class, InnerPkContributionPresenter.class), o.a(PkTopPresenter.class, InnerPkTopPresenter.class), o.a(PkTimerPresenter.class, InnerPkTimerPresenter.class), o.a(PkSeatBottomPresenter.class, InnerPkSeatBottomPresenter.class), o.a(JoinAnimViewModel.class, InnerPkJoinAnimPresenter.class), o.a(PkResultViewModel.class, InnerPkResultPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void l() {
        super.l();
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a.a();
        d r0 = this.r;
        if (r0 == null) goto L5;
        r0.g1(e());
    L5:
        this.r = null;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        a1((b) r1, (AudioPkContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        b1((b) r1, (AudioPkContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void p0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        e1((b) r1, (AudioPkContext) r2);
    }
}
