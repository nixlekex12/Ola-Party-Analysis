package com.yy.hiyo.channel.plugins.party3d.camp;

import androidx.lifecycle.d0;
import com.live.party.R;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.i;
import com.yy.hiyo.channel.component.camp.ICampGamePresenter;
import com.yy.hiyo.channel.component.guide.Channel3dPartyGuidePresenter;
import com.yy.hiyo.channel.component.guide.ChannelCamp3dPartyGuidePresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.party3d.j;
import com.yy.hiyo.channel.plugins.party3d.n;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends n {

    public static final class a extends j {
        public a(@NotNull AbsChannelWindow r2, @NotNull i r3) {
            Intrinsics.checkNotNullParameter(r2, "window");
            Intrinsics.checkNotNullParameter(r3, "callBack");
            super(r2, r3);
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.j, com.yy.hiyo.channel.plugins.voiceroom.b
        public int L() {
            return R.layout.camp_3d_plugin;
        }
    }

    public b(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.b V0(AbsChannelWindow r1) {
        return i1(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n
    protected void e1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.e1(r3, r4);
        YYPlaceHolderView r0 = r3.l(R.id.scoreboardHolder);
        if (r0 == null) goto L5;
        ((ScoreboardPresenter) r4.getPresenter(ScoreboardPresenter.class)).ta(r0);
    L5:
        r4.getPresenter(FootballPresenter.class);
        r4.getPresenter(ICampGamePresenter.class);
        YYPlaceHolderView r5 = r3.l(R.id.goalAnimHolder);
        if (r5 == null) goto L9;
        ((GoalAnimPresenter) r4.getPresenter(GoalAnimPresenter.class)).ta(r5);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return i1(r1);
    }

    @NotNull
    protected a i1(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new a(r2, this);
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(ICampGamePresenter.class, CampGamePresenter.class), o.a(Channel3dPartyGuidePresenter.class, ChannelCamp3dPartyGuidePresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        e1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }
}
