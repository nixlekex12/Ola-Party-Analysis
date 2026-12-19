package com.yy.hiyo.channel.plugins.micup;

import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.r;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.micup.impl.MicUpPresenter;
import com.yy.hiyo.channel.plugins.micup.seat.MicupFollowBubblePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.plugin.MicUpBottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.MicUpBottomPresenterV2;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePreparePresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends com.yy.hiyo.channel.plugins.voiceroom.c {

    @NotNull
    private u<Boolean> p;

    public h(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
        this.p = new f(this);
    }

    public static /* synthetic */ void S0(GameInfo r0) {
        b1(r0);
    }

    public static /* synthetic */ void T0(h r0, Boolean r1) {
        d1(r0, r1);
    }

    private static final void b1(GameInfo r1) {
        v.r().a(com.yy.hiyo.channel.plugins.micup.common.a.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void d1(h r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((SeatLocationPresenter) ((ChannelPageContext) r1.r()).getPresenter(SeatLocationPresenter.class)).lf(r1.V0());
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return MicUpPresenter.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean J() {
        if (((ChannelPageContext) r()).Eb(MicUpPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((MicUpPresenter) ((ChannelPageContext) r()).getPresenter(MicUpPresenter.class)).Tf() == false) goto L7;
        return true;
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b U0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new e(r2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> V0() {
        Boolean r1 = ((MicUpPresenter) ((ChannelPageContext) r()).getPresenter(MicUpPresenter.class)).nf().f();
        Intrinsics.e(r1);
        if (r1.booleanValue() == false) goto L7;
        t<Map<Long, FacePoint>> r0 = ((MicUpPresenter) ((ChannelPageContext) r()).getPresenter(MicUpPresenter.class)).Nf();
        String r2 = "mvpContext.getPresenter(…:class.java).faceLocation";
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, r2);
        return r0;
    L7:
        r0 = ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
        r2 = "mvpContext.getPresenter(…a).realRelSeatMapLocation";
        goto L5
    }

    public boolean X0() {
        return true;
    }

    protected void Z0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.l0(r2, r3);
        SeatFollowPresenter r4 = (SeatFollowPresenter) r3.getPresenter(SeatFollowPresenter.class);
    }

    protected void a1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.m0(r4, r5);
        YYPlaceHolderView r6 = r4.l(R.id.gameContainerHolder);
        if (r6 == null) goto L6;
        ((AbsPluginPresenter) r5.getPresenter(AbsPluginPresenter.class)).ta(r6);
    L6:
        if (X0() == false) goto L8;
        ((SeatLocationPresenter) r5.getPresenter(SeatLocationPresenter.class)).lf(V0());
        ((MicUpPresenter) r5.getPresenter(MicUpPresenter.class)).nf().j(r5.G2(), this.p);
    L8:
        ((ProfileCardPresenter) r5.getPresenter(ProfileCardPresenter.class)).yf((r) r5.getPresenter(MicUpPresenter.class));
        ((GamePreparePresenter) r5.getPresenter(GamePreparePresenter.class)).Of(new g());
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return U0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(BottomPresenter.class, MicUpBottomPresenterV2.class), o.a(BottomMorePresenter.class, MicUpBottomMorePresenter.class), o.a(SeatFollowPresenter.class, MicupFollowBubblePresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        Z0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        a1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected boolean q0() {
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((MicUpPresenter) ((ChannelPageContext) r()).getPresenter(MicUpPresenter.class)).nf().f(), Boolean.TRUE) == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.e();
    }
}
