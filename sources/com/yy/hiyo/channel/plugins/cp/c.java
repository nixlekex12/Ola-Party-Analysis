package com.yy.hiyo.channel.plugins.cp;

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
import com.yy.hiyo.channel.cbase.i;
import com.yy.hiyo.channel.cbase.module.cp.ICpModulePresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.topact.PlayToolsTopPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.cp.room.CpContext;
import com.yy.hiyo.channel.plugins.cp.room.panel.CpPanelPresenter;
import com.yy.hiyo.channel.plugins.cp.room.seat.CpSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.yy.hiyo.channel.plugins.voiceroom.a<com.yy.hiyo.channel.plugins.voiceroom.b, CpContext> {
    private final int o;

    public static final class a extends com.yy.hiyo.channel.plugins.voiceroom.b {
        public a(@NotNull AbsChannelWindow r2, @NotNull i r3) {
            Intrinsics.checkNotNullParameter(r2, "window");
            Intrinsics.checkNotNullParameter(r3, "callBack");
            super(r2, r3);
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.b
        public int L() {
            return R.layout.layout_cp_plugin_page;
        }
    }

    public c(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
        this.o = r7;
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ void D(com.yy.hiyo.channel.cbase.c r1, com.yy.hiyo.channel.cbase.context.c r2) {
        a1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (CpContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return CpPluginPresenter.class;
    }

    @NotNull
    protected a S0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new a(r2, this);
    }

    @NotNull
    protected CpContext T0(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        return new CpContext(getChannel(), p(), r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> U0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((CpContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    public boolean V0() {
        return true;
    }

    protected void X0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull CpContext r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        View r0 = r3.m(R.id.cpPanelHolder);
        if (r0 == null) goto L5;
        ((CpPanelPresenter) r4.getPresenter(CpPanelPresenter.class)).ta(r0);
    L5:
        super.l0(r3, r4);
    }

    protected void Z0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull CpContext r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.m0(r2, r3);
        if (V0() == false) goto L6;
        ((SeatLocationPresenter) r3.getPresenter(SeatLocationPresenter.class)).lf(U0());
        return;
    }

    protected void a1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull CpContext r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.p0(r2, r3);
        View r4 = r2.m(R.id.playToolsHolder);
        if (r4 == null) goto L6;
        ((PlayToolsTopPresenter) r3.getPresenter(PlayToolsTopPresenter.class)).ta(r4);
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
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, CpSeatPresenter.class), o.a(ICpModulePresenter.class, CpModulePresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        X0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (CpContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        Z0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (CpContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void p0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        a1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (CpContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.g();
    }
}
