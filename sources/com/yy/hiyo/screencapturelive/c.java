package com.yy.hiyo.screencapturelive;

import android.view.View;
import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.AssistGameSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppanel.AssistGameTopPanelPresenter;
import com.yy.hiyo.screencapturelive.presenters.MovieScreenLivePresenter;
import com.yy.hiyo.screencapturelive.presenters.MovieScreenLiveTopPresenter;
import com.yy.hiyo.screenlive.base.ScreenLiveDataPresenter;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends com.yy.hiyo.channel.plugins.voiceroom.c {
    public c(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void S0(ChannelPageContext r0, View r1) {
        Z0(r0, r1);
    }

    private static final void Z0(ChannelPageContext r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$mvpContext");
        ((TopPresenter) r0.getPresenter(TopPresenter.class)).Ef();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        boolean r0 = ((MovieScreenLivePresenter) ((ChannelPageContext) r()).getPresenter(MovieScreenLivePresenter.class)).mf();
        com.yy.base.logger.m.l("ScreenCapturePlugin", "handle back:" + r0, new Object[0]);
        if (r0 == false) goto L7;
        return true;
    L7:
        return super.K();
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b T0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new a(r2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> U0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    protected void V0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.l0(r2, r3);
        ((AssistGameTopPanelPresenter) r3.getPresenter(AssistGameTopPanelPresenter.class)).nf(r2.o());
    }

    protected void X0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull final ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.m0(r4, r5);
        MovieScreenLivePresenter r0 = (MovieScreenLivePresenter) r5.getPresenter(MovieScreenLivePresenter.class);
        View r1 = r4.m(R.id.screenCaptureHolder);
        Intrinsics.e(r1);
        r0.ta(r1);
        r5.getPresenter(ScreenLiveDataPresenter.class);
        ((ThemePresenter) r5.getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_theme_movie));
        View r6 = r4.m(R.id.backIv);
        if (r6 == null) goto L5;
        r6.setOnClickListener(new b(r5));
    L5:
        ((SeatLocationPresenter) r5.getPresenter(SeatLocationPresenter.class)).lf(U0());
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return T0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, AssistGameSeatPresenter.class), o.a(TopPresenter.class, MovieScreenLiveTopPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        V0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        X0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }
}
