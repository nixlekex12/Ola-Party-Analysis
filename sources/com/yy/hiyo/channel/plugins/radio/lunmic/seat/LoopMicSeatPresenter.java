package com.yy.hiyo.channel.plugins.radio.lunmic.seat;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import biz.ChannelCarouselType;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.module.main.enter.p;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.bottom.LinkMicBottomPresenter;
import com.yy.hiyo.channel.plugins.radio.fansclub.FansClubPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.LoopMicModuleData;
import com.yy.hiyo.channel.plugins.radio.lunmic.topcard.LoopMicTopCardPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.video.LoopMicVideoPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LoopMicSeatPresenter extends RadioSeatPresenter {

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.seat.b Q;

    @Nullable
    private LoopMicWaitingSeatView R;

    @NotNull
    private final j S;
    private boolean T;
    private long U;
    private boolean V;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ LoopMicSeatPresenter a;
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;

        public a(LoopMicSeatPresenter r1, long r2, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LoopMicVideoPresenter r0 = (LoopMicVideoPresenter) this.a.getPresenter(LoopMicVideoPresenter.class);
            r0.xf(this.b);
            r0.wf(this.b);
            if (this.c == true) goto L5;
        L7:
            ((LinkMicBottomPresenter) this.a.getPresenter(LinkMicBottomPresenter.class)).zf();
            return;
        L5:
            if (this.b > 0) goto L7;
            c r1 = LoopMicSeatPresenter.mh(this.a);
            Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
            RadioPage r2 = (RadioPage) r1;
            r2.z0();
            r2.O0(false);
            RadioPage.S0(r2, false, false, 2, null);
            u.X(new b(r2), 0);
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ RadioPage a;

        public b(RadioPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.N0(false);
        }
    }

    public LoopMicSeatPresenter() {
        this.S = k.b(new LoopMicSeatPresenter$mBinder$2(this));
        this.U = -1;
    }

    public static final /* synthetic */ c mh(LoopMicSeatPresenter r0) {
        return r0.bf();
    }

    public static final /* synthetic */ void nh(LoopMicSeatPresenter r0) {
        r0.sh();
    }

    private final void oh(long r6, long r8) {
        if (r6 == 0) goto L5;
    L7:
        m.l("LoopMicModule_LoopMicSeatPresenter", "checkNextAnchor else, waitingCount=" + r6 + ", firstSeatUid=" + r8, new Object[0]);
        return;
    L5:
        if (r8 > 0) goto L7;
        m.l("LoopMicModule_LoopMicSeatPresenter", "无人开播，且无人排麦", new Object[0]);
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).J6(e(), null);
    }

    private final void ph() {
        m.l("LoopMicModule_LoopMicSeatPresenter", "checkWaitingUser", new Object[0]);
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).pN(e(), new LoopMicSeatPresenter$checkWaitingUser$1(this));
    }

    private final com.yy.base.event.kvo.helper.a qh() {
        return (com.yy.base.event.kvo.helper.a) this.S.getValue();
    }

    private final void sh() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ILoopMicService::class.java)");
        com.yy.hiyo.channel.plugins.radio.lunmic.service.c.a.b((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) r0, e(), false, new LoopMicSeatPresenter$reqWaitingList$1(this), 2, null);
    }

    private final void uh() {
        this.V = true;
        LoopMicWaitingSeatView r0 = this.R;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        c r1 = bf();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        ((RadioPage) r1).F0();
    }

    private final void vh(long r4) {
        if (this.U != r4) goto L5;
        return;
    L5:
        if (this.Q != null) goto L7;
        return;
    L7:
        if (isDestroyed() == false) goto L10;
        return;
    L10:
        if (r4 > 0) goto L12;
        oh(((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()).getWaitingAnchorCount(), r4);
        uh();
        com.yy.hiyo.channel.plugins.radio.lunmic.seat.b r0 = this.Q;
        Intrinsics.e(r0);
        boolean r1 = false;
    L13:
        r0.B(r1);
        this.U = r4;
        return;
    L12:
        ((FansClubPresenter) getPresenter(FansClubPresenter.class)).zf();
        rh();
        r0 = this.Q;
        Intrinsics.e(r0);
        r1 = true;
        goto L13
    }

    private final void wh(UserInfo r10) {
        View r0 = bf().o().findViewById(R.id.loopMicWaitingPage);
        ChannelDetailInfo r1 = getChannel().x().a1();
        boolean r2 = false;
        if (r1 == null) goto L9;
        ChannelInfo r3 = r1.baseInfo;
        if (r3 == null) goto L9;
        if (r3.carouselType != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L9;
        r2 = true;
    L9:
        if (r0 == null) goto L16;
        if ((r0 instanceof YYPlaceHolderView) == false) goto L16;
        FragmentActivity r4 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext.context");
        LoopMicWaitingSeatView r5 = new LoopMicWaitingSeatView(r4, null, 0, 6, null);
        this.R = r5;
        Intrinsics.e(r5);
        r5.r(r10, r2);
        LoopMicWaitingSeatView r11 = this.R;
        Intrinsics.e(r11);
        ((YYPlaceHolderView) r0).c(r11);
        if (this.V == false) goto L24;
        uh();
        return;
    L24:
        return;
    L16:
        if ((r0 instanceof LoopMicWaitingSeatView) == true) goto L18;
        return;
    L18:
        if (this.R != null) goto L22;
        com.yy.hiyo.channel.cbase.utils.a.a(r0.getClass());
        this.R = (LoopMicWaitingSeatView) r0;
        if (this.V == false) goto L22;
        uh();
    L22:
        ((LoopMicWaitingSeatView) r0).r(r10, r2);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter, com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@Nullable c r2, boolean r3) {
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        qh().d(((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()));
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter
    public void Ug(boolean r4) {
        super.Ug(r4);
        BasePresenter r5 = getPresenter(LoopMicTopCardPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getPresenter(LoopMicTopCardPresenter::class.java)");
        LoopMicTopCardPresenter.uf((LoopMicTopCardPresenter) r5, false, 1, null);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter
    @NotNull
    protected com.yy.hiyo.channel.plugins.radio.seat.warpper.a Zg() {
        if (this.Q != null) goto L5;
        RadioSeatPresenter.f r2 = gh();
        Intrinsics.checkNotNullExpressionValue(r2, "newOnClickChannelOwnerListener()");
        e0 r3 = getChannel();
        RadioSeatPresenter.e r5 = this.P;
        Intrinsics.checkNotNullExpressionValue(r5, "mOnAnchorSeatChangedListener");
        c r1 = bf();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        this.Q = new com.yy.hiyo.channel.plugins.radio.lunmic.seat.b(r2, r3, this, r5, (RadioPage) r1);
    L5:
        com.yy.hiyo.channel.plugins.radio.lunmic.seat.b r0 = this.Q;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter
    protected void bh(@Nullable List<SeatItem> r7) {
        super.bh(r7);
        if (isDestroyed() == true) goto L18;
        if (r7 == null) goto L19;
        SeatItem r8 = (SeatItem) r.j0(r7);
        if (r8 == null) goto L9;
        long r2 = r8.uid;
    L10:
        boolean r9 = !this.T;
        if (r9 == true) goto L13;
    L16:
        u.X(n.f(this, new a(this, r2, r9)), 0);
        vh(r2);
        return;
    L13:
        if (r2 > 0) goto L15;
        ph();
    L15:
        this.T = true;
        goto L16
    L9:
        r2 = 0;
        goto L10
    L19:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter
    public /* bridge */ /* synthetic */ void ih(Long r3) {
        th(r3.longValue());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter
    protected void kh(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter
    protected void lh(@Nullable UserInfoKS r1) {
        this.N = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter, com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        if (ff() == false) goto L7;
        LoopMicWaitingSeatView r0 = this.R;
        if (r0 == null) goto L7;
        r0.ec();
    L7:
        super.onDestroy();
        qh().a();
        this.R = null;
    }

    public final void rh() {
        this.V = false;
        LoopMicWaitingSeatView r0 = this.R;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        super.ta(r4);
        BasePresenter r5 = getPresenter(LoopMicTopCardPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getPresenter(LoopMicTopCardPresenter::class.java)");
        LoopMicTopCardPresenter.uf((LoopMicTopCardPresenter) r5, false, 1, null);
    }

    protected void th(long r1) {
    }

    @KvoMethodAnnotation(name = "kvo_nextAnchor", sourceClass = LoopMicModuleData.class)
    public final void updateNextAnchor(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        UserInfo r4 = (UserInfo) r3.o();
        wh(r4);
        if (r4 != null) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r4.avatar) == true) goto L12;
        p.d(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r4.avatar, null);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_waitingCount", sourceClass = LoopMicModuleData.class)
    public final void updateWaitListCount(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        Long r7 = (Long) r6.o();
        if (r7 != null) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        m1 r0 = getChannel().T2().g6().getSeatByIndex(1);
        long r1 = r7.longValue();
        if (r0 == null) goto L10;
        long r3 = r0.b;
    L11:
        oh(r1, r3);
        return;
    L10:
        r3 = 0;
        goto L11
    }
}
