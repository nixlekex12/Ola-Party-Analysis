package com.yy.hiyo.channel.plugins.multivideo;

import android.annotation.SuppressLint;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.r;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.wish.VideoWishPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.multivideo.business.bottom.MultiVideoBottomPresenter;
import com.yy.hiyo.channel.plugins.multivideo.business.seat.MultiVideoSeatPresenter;
import com.yy.hiyo.channel.plugins.multivideo.business.top.MultiVideoTopPresenter;
import com.yy.hiyo.channel.plugins.multivideo.profile.MultiProfileCardPresenter;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends com.yy.hiyo.channel.plugins.voiceroom.c {

    @NotNull
    public static final a p = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements z {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.multivideo.z
        public void q(boolean r2) {
            this.a.j0().q(r2);
        }
    }

    public static final class c implements r {
        c() {
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean Tc() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean k9() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
        public boolean r9() {
            return true;
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ i a;

        d(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.framework.core.v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.getChannel().e());
            i.S0(this.a);
            com.yy.hiyo.channel.ad.b.b(this.a.e());
        }
    }

    static {
        p = new a(null);
    }

    public i(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void S0(i r0) {
        r0.u0();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        com.yy.hiyo.channel.base.service.y r0 = getChannel().x();
        boolean r1 = false;
        if (r0 == null) goto L11;
        ChannelDetailInfo r2 = r0.a1();
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        if (r3.isGroupParty() != true) goto L11;
        r1 = true;
    L11:
        if (r1 == false) goto L13;
    L14:
        if (r1 == false) goto L18;
        if (getChannel().t3().N() == false) goto L18;
    L22:
        if (getChannel().getOwnerUid() != com.yy.appbase.account.b.n()) goto L24;
        int r4 = R.string.tips_multivideo_owner_leave_room;
    L25:
        String r5 = x0.k(r4);
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(new f0(r5, x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, new d(this)));
        return true;
    L24:
        r4 = R.string.tips_multivideo_on_video_leave_room;
    L18:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L28;
        if (e0.i(getChannel().T2().H(com.yy.appbase.account.b.n())) == true) goto L22;
    L28:
        return super.K();
    L13:
        if (getChannel().t3().S1() == true) goto L22;
        goto L14
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b T0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.a(r2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public androidx.lifecycle.t<Map<Long, FacePoint>> U0() {
        androidx.lifecycle.t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    protected void V0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.l0(r4, r5);
        com.yy.base.logger.m.l("MultiVideoPlugin", "initFinalPresenter", new Object[0]);
        ((SeatLocationPresenter) r5.getPresenter(SeatLocationPresenter.class)).lf(U0());
        View r6 = r4.m(R.id.giftWishHolder);
        if (r6 == null) goto L6;
        ((VideoWishPresenter) r5.getPresenter(VideoWishPresenter.class)).ta(r6);
        return;
    }

    protected void X0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.m0(r3, r4);
        ((MultiVideoPresenter) r4.getPresenter(MultiVideoPresenter.class)).ig(new b(this));
        r4.getPresenter(MultiVideoKtvPresenter.class);
        ((ProfileCardPresenter) r4.getPresenter(ProfileCardPresenter.class)).yf(new c());
        if (r3.o() == null) goto L8;
        View r5 = r3.o().findViewById(R.id.publicScreenHolder);
        if (r5 == null) goto L9;
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r7 = (ConstraintLayout.LayoutParams) r6;
        r7.i = -1;
        r5.setLayoutParams(r7);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return T0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @SuppressLint({"MissingSuperCall"})
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{kotlin.o.a(BottomPresenter.class, MultiVideoBottomPresenter.class), kotlin.o.a(SeatPresenter.class, MultiVideoSeatPresenter.class), kotlin.o.a(TopPresenter.class, MultiVideoTopPresenter.class), kotlin.o.a(com.yy.hiyo.channel.cbase.module.radio.config.c.class, com.yy.hiyo.channel.cbase.module.radio.config.c.class), kotlin.o.a(VoiceRoomProfileCardPresenter.class, MultiProfileCardPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        V0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        X0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    @Nullable
    public Object z(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        int r1 = r4.what;
        if (r1 != com.yy.hiyo.channel.b.e) goto L7;
        MultiVideoWatchPresenter r5 = (MultiVideoWatchPresenter) ((ChannelPageContext) r()).getPresenter(MultiVideoWatchPresenter.class);
        return new com.yy.hiyo.multivideo.c(r5.Cf(), r5.Df());
    L7:
        if (r1 != com.yy.hiyo.channel.b.f) goto L11;
        return Integer.valueOf(((MultiVideoWatchPresenter) ((ChannelPageContext) r()).getPresenter(MultiVideoWatchPresenter.class)).Ff());
    L11:
        return super.z(r4);
    }
}
