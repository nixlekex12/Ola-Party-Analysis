package com.yy.hiyo.festival;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.common.FacePoint;
import com.yy.base.utils.w0;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.festival.notice.FestivalNoticePresenter;
import com.yy.hiyo.festival.screen.room.ScreenEditPresenter;
import com.yy.hiyo.festival.screen.room.ScreenViewPresenter;
import com.yy.hiyo.festival.seat.FestivalSeatPresenter;
import com.yy.hiyo.festival.theme.FestivalThemePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.yy.hiyo.channel.plugins.voiceroom.a<com.yy.hiyo.channel.plugins.voiceroom.b, FestivalContext> {
    private final int o;

    public e(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
        this.o = r7;
    }

    private final void a1(View r3) {
        ABConfig<i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchB() == false) goto L5;
    L6:
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if ((r4 instanceof ConstraintLayout.LayoutParams) == false) goto L11;
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
        r5.q = 0;
        r5.setMarginStart(w0.d(13.0f));
        r5.s = -1;
        return;
    L11:
        return;
    L5:
        if (r0.matchC() == true) goto L6;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return FestivalPluginPresenter.class;
    }

    @NotNull
    protected d S0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new d(r2, this);
    }

    @NotNull
    protected FestivalContext T0(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        return new FestivalContext(getChannel(), p(), r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> U0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((FestivalContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    public boolean V0() {
        return true;
    }

    protected void X0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull FestivalContext r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.l0(r4, r5);
        IRevenueToolsModulePresenter r0 = (IRevenueToolsModulePresenter) r5.getPresenter(IRevenueToolsModulePresenter.class);
        View r1 = r4.o().findViewById(R.id.quickGiftMenuHolder);
        Intrinsics.checkNotNullExpressionValue(r1, "page.pageView.findViewBy…R.id.quickGiftMenuHolder)");
        r0.Gf((YYPlaceHolderView) r1);
        YYPlaceHolderView r2 = ((TopPresenter) r5.getPresenter(TopPresenter.class)).zf();
        if (r2 == null) goto L5;
        ((NoticePresenter) r5.getPresenter(NoticePresenter.class)).ta(r2);
    L5:
        View r6 = r4.m(R.id.screenEditHolder);
        if (r6 == null) goto L9;
        a1(r6);
        ((ScreenEditPresenter) r5.getPresenter(ScreenEditPresenter.class)).ta(r6);
        return;
    }

    protected void Z0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull FestivalContext r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.m0(r2, r3);
        View r4 = r2.m(R.id.screenHolder);
        if (r4 == null) goto L6;
        ((ScreenViewPresenter) r3.getPresenter(ScreenViewPresenter.class)).ta(r4);
    L6:
        if (V0() == false) goto L9;
        ((SeatLocationPresenter) r3.getPresenter(SeatLocationPresenter.class)).lf(U0());
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public long g0() {
        return 500;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return S0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return T0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, FestivalSeatPresenter.class), o.a(NoticePresenter.class, FestivalNoticePresenter.class), o.a(ThemePresenter.class, FestivalThemePresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        X0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (FestivalContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        Z0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (FestivalContext) r2);
    }
}
