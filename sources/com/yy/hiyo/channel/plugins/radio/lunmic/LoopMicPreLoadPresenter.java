package com.yy.hiyo.channel.plugins.radio.lunmic;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.module.main.enter.p;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.forecast.ForeCastPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.preview.AnchorPreviewPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.seat.LoopMicSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.topcard.LoopMicTopCardPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.topcard.LoopMicTopCardView;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerStatus;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LoopMicPreLoadPresenter extends RadioNewPresenter {

    @NotNull
    public static final a q = null;

    @Nullable
    private String p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ Function1<UserInfoKS, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super UserInfoKS, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
            this.a.invoke(null);
            m.l("LoopMicPreLoadPresenter", "getUserInfo is Empty!", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            if (r3 != null) goto L5;
        L7:
            this.a.invoke(null);
            m.l("LoopMicPreLoadPresenter", "getUserInfo is Empty!", new Object[0]);
            return;
        L5:
            if ((!r3.isEmpty()) == false) goto L7;
            this.a.invoke(r3.get(0));
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ LoopMicPreLoadPresenter a;
        final /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c b;

        public c(LoopMicPreLoadPresenter r1, com.yy.hiyo.voice.base.mediav1.bean.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isDestroyed() == true) goto L7;
            m.l("LoopMicPreLoadPresenter", "videoStreamClose, stream:" + this.b, new Object[0]);
            com.yy.hiyo.channel.cbase.c r0 = LoopMicPreLoadPresenter.Uf(this.a);
            Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
            RadioPage r1 = (RadioPage) r0;
            RadioPage.S0(r1, false, false, 2, null);
            r1.N0(false);
            LoopMicPreLoadPresenter.Vf(this.a);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ LoopMicPreLoadPresenter a;
        final /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c b;

        public d(LoopMicPreLoadPresenter r1, com.yy.hiyo.voice.base.mediav1.bean.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isDestroyed() == true) goto L10;
            ((LoopMicSeatPresenter) this.a.getPresenter(LoopMicSeatPresenter.class)).rh();
            LoopMicPreLoadPresenter.Wf(this.a, Long.parseLong(this.b.e()));
            m.l("LoopMicPreLoadPresenter", "onStartPlayStream, stream:" + this.b, new Object[0]);
            if (((AnchorPreviewPresenter) this.a.getPresenter(AnchorPreviewPresenter.class)).Bf() == false) goto L9;
            ((AnchorPreviewPresenter) this.a.getPresenter(AnchorPreviewPresenter.class)).Jf();
            ToastUtils.l(com.yy.base.g.b, R.string.short_tips_anchor_had_started_live);
            return;
        L9:
            return;
        }
    }

    static {
        q = new a(null);
    }

    public LoopMicPreLoadPresenter() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.c Uf(LoopMicPreLoadPresenter r0) {
        return r0.bf();
    }

    public static final /* synthetic */ void Vf(LoopMicPreLoadPresenter r0) {
        r0.Yf();
    }

    public static final /* synthetic */ void Wf(LoopMicPreLoadPresenter r0, long r1) {
        r0.cg(r1);
    }

    private final void Xf(long r4, Function1<? super UserInfoKS, Unit> r6) {
        m.l("LoopMicPreLoadPresenter", "getUserInfo uid=" + r4, new Object[0]);
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r4, new b(r6));
    }

    private final void Yf() {
        if (this.o == false) goto L5;
        return;
    L5:
        if (this.p == null) goto L10;
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        RadioPage r1 = (RadioPage) r0;
        r1.z0();
        r1.S1(false);
        this.p = null;
        return;
    }

    private final boolean Zf() {
        if (((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Qf() != PlayerStatus.PLAYED) goto L5;
        return true;
    L5:
        return false;
    }

    private final void ag() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        RadioPage r2 = (RadioPage) r0;
        if (r2.A0() == false) goto L5;
        return;
    L5:
        if (Zf() == true) goto L10;
        this.p = "";
        com.yy.hiyo.channel.cbase.module.radio.a.C1232a.a(r2, x0.e(p.c()), true, false, 4, null);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void cg(long r5) {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        if (((RadioPage) r0).A0() == false) goto L5;
        return;
    L5:
        if (Zf() == true) goto L23;
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        UserInfo r2 = ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()).getNextAnchor();
        if (r2 == null) goto L10;
        T r3 = r2.avatar;
    L11:
        r1.element = r3;
        if (TextUtils.isEmpty((CharSequence) r3) == true) goto L14;
    L16:
        String r6 = (String) r1.element;
        if (r6 != null) goto L19;
        r6 = "";
    L19:
        bg(r6);
        return;
    L14:
        if (r5 <= 0) goto L16;
        Xf(r5, new LoopMicPreLoadPresenter$showLoadingViewsByUid$1(this, r1));
        return;
    L10:
        r3 = 0;
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioNewPresenter
    protected void Af(boolean r3) {
        super.Af(r3);
        if (r3 == false) goto L6;
        Object r4 = getChannel().v().getExtra("live_cover_url", "");
        Intrinsics.checkNotNullExpressionValue(r4, "channel.enterParam.getEx…y.KEY_LIVE_COVER_URL, \"\")");
        bg((String) r4);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioNewPresenter, com.yy.mediaservice.b0
    public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlaybackStatus r4) {
        Intrinsics.checkNotNullParameter(r3, "stream");
        Intrinsics.checkNotNullParameter(r4, "status");
        super.Ie(r3, r4);
        if (r4 != PlaybackStatus.END) goto L6;
        u.X(new c(this, r3), 0);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioNewPresenter, com.yy.mediaservice.b0
    public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        super.J3(r2, r3, r4);
        ((ForeCastPresenter) getPresenter(ForeCastPresenter.class)).pf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioNewPresenter
    protected void Mf(@Nullable Long r4) {
        super.Mf(r4);
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r4 == null) goto L5;
        long r1 = r4.longValue();
    L6:
        UserInfoKS r5 = r0.u3(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IUserInfoServ…a).getUserInfo(uid ?: 0L)");
        if (TextUtils.isEmpty(r5.avatar) == true) goto L12;
        String r6 = r5.avatar;
        if (r6 != null) goto L11;
        r6 = "";
    L11:
        bg(r6);
        return;
    L12:
        ag();
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioNewPresenter
    protected void Nf(@Nullable Long r8) {
        View r9 = bf().m(R.id.seatViewHolder);
        if ((r9 instanceof LoopMicTopCardView) == false) goto L9;
        ChannelDetailInfo r0 = getChannel().x().a1();
        if (r0 == null) goto L11;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L12;
        int r3 = r1.carouselType;
        String r4 = r1.roomAvatar;
        Intrinsics.checkNotNullExpressionValue(r4, "it.roomAvatar");
        String r5 = r1.name;
        Intrinsics.checkNotNullExpressionValue(r5, "it.name");
        String r2 = r1.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r2, "it.channelId");
        ((LoopMicTopCardView) r9).C3(new com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c(r3, r4, r5, r2));
        k.Y(r9);
        return;
    L12:
        return;
    L11:
        return;
    L9:
        ((LoopMicTopCardPresenter) getPresenter(LoopMicTopCardPresenter.class)).tf(false);
    }

    public final void bg(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "coverUrl");
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        RadioPage r1 = (RadioPage) r0;
        if (r1.A0() == false) goto L7;
        if (p1.k(this.p, r4) == false) goto L7;
        return;
    L7:
        if (Zf() == true) goto L17;
        this.p = r4;
        Drawable r2 = null;
        if (TextUtils.isEmpty(r4) == true) goto L12;
        r2 = p.b(r4);
    L12:
        if (r2 != null) goto L14;
        r2 = x0.e(p.c());
    L14:
        if (r2 == null) goto L18;
        r1.d(r2, true, true);
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioNewPresenter, com.yy.mediaservice.b0
    public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r4) {
        Intrinsics.checkNotNullParameter(r4, "stream");
        super.fe(r4);
        u.X(new d(this, r4), 0);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioNewPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.p = null;
    }
}
