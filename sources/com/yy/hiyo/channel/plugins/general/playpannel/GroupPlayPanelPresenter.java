package com.yy.hiyo.channel.plugins.general.playpannel;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.u;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.base.bean.g2;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.familyparty.FamilyPartyPresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.general.playpannel.game.BasicRoomGamePlayPresenter;
import com.yy.hiyo.channel.plugins.general.seat.gamevoiceseat.ChannelGameVoiceSeatPresenter;
import com.yy.hiyo.channel.plugins.general.seat.voiceseat.ChannelGroupVoiceSeatPresenter;
import com.yy.hiyo.channel.plugins.general.task.TaskEntrancePresenter;
import com.yy.hiyo.channel.plugins.general.vault.VaultEntrancePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GroupPlayPanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a t = null;

    @Nullable
    private r h;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.d i;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.c j;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b k;
    private BottomSheetBehavior<ConstraintLayout> l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;
    private boolean q;
    private boolean r;

    @NotNull
    private final u<List<SeatItem>> s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BottomSheetBehavior.BottomSheetCallback {
        final /* synthetic */ GroupPlayPanelPresenter a;
        final /* synthetic */ Ref$BooleanRef b;

        b(GroupPlayPanelPresenter r1, Ref$BooleanRef r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(@NotNull View r9, float r10) {
            Intrinsics.checkNotNullParameter(r9, "p0");
            if (this.a.isDestroyed() == false) goto L6;
            return;
        L6:
            if (r10 > 0.8f) goto L8;
            IPublicScreenModulePresenter r11 = (IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class);
            View r4 = null;
            if (r11 == null) goto L18;
            View r12 = r11.kf();
        L20:
            if (r12 == null) goto L24;
            r12.setAlpha(1 - (r10 * 1.25f));
        L24:
            if (this.a.getChannel().s3().c4() == false) goto L37;
            GroupPlayMiniWaitPresenter r13 = (GroupPlayMiniWaitPresenter) this.a.getPresenter(GroupPlayMiniWaitPresenter.class);
            if (r13 == null) goto L28;
            c r14 = r13.uf();
        L29:
            if (r14 == null) goto L32;
            r14.setVisibility(0);
        L32:
            GroupPlayMiniWaitPresenter r15 = (GroupPlayMiniWaitPresenter) this.a.getPresenter(GroupPlayMiniWaitPresenter.class);
            if (r15 == null) goto L35;
            r4 = r15.uf();
        L35:
            if (r4 == null) goto L50;
        L49:
            r4.setAlpha(1 - (r10 * 1.25f));
        L50:
            this.a.tf(1 - (r10 * 1.25f));
            return;
        L28:
            r14 = null;
            goto L29
        L37:
            GroupPlayMiniPanelPresenter r16 = (GroupPlayMiniPanelPresenter) this.a.getPresenter(GroupPlayMiniPanelPresenter.class);
            if (r16 == null) goto L40;
            h r17 = r16.sf();
        L41:
            if (r17 == null) goto L44;
            r17.setVisibility(0);
        L44:
            GroupPlayMiniPanelPresenter r18 = (GroupPlayMiniPanelPresenter) this.a.getPresenter(GroupPlayMiniPanelPresenter.class);
            if (r18 == null) goto L47;
            r4 = r18.sf();
        L47:
            if (r4 != null) goto L49;
        L40:
            r17 = null;
            goto L41
        L18:
            r12 = null;
            goto L20
        L8:
            if (r10 <= 0.9f) goto L11;
            this.b.element = true;
        L14:
            this.a.sf();
            this.a.tf(0.0f);
            return;
        L11:
            if (this.b.element == false) goto L13;
            com.yy.hiyo.channel.base.hiido.a.a.g();
        L13:
            this.b.element = false;
            goto L14
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(@NotNull View r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            if (r3 != 3) goto L5;
            this.a.sf();
            this.a.tf(0.0f);
            this.a.Hf();
            return;
        L5:
            if (r3 != 4) goto L11;
            GroupPlayPanelPresenter.nf(this.a).Z(false);
            this.a.tf(100.0f);
            return;
        }
    }

    static {
        t = new a(null);
    }

    public GroupPlayPanelPresenter() {
        this.m = kotlin.k.b(new GroupPlayPanelPresenter$mBinder$2(this));
        this.n = kotlin.k.b(new GroupPlayPanelPresenter$groupPlayService$2(this));
        this.o = kotlin.k.b(new GroupPlayPanelPresenter$seatService$2(this));
        this.p = kotlin.k.b(new GroupPlayPanelPresenter$gamePlayService$2(this));
        this.s = new n(this);
    }

    private static final void Af(GroupPlayPanelPresenter r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "mSeatObs change", new Object[0]);
        r2.qf();
        r2.Kf();
    }

    private final void Bf() {
        Boolean r0 = (Boolean) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7().getExtra("openVoiceCallPanel", Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r0, "needOpenPanel");
        if (r0.booleanValue() == true) goto L5;
        return;
    L5:
        if (wf().A2() == true) goto L9;
        wf().Z(true);
        return;
    }

    private static final void Cf(GroupPlayPanelPresenter r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((InvitePresenter) r1.getPresenter(InvitePresenter.class)).Wf(new com.yy.hiyo.channel.component.invite.channel.d(r1.getChannel()));
    }

    private static final void Df(GroupPlayPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        o0 r2 = r0.wf();
        if (r2 == null) goto L5;
        r2.Z(false);
    L5:
        com.yy.hiyo.channel.base.hiido.a.a.f();
    }

    private final void Ff() {
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "setFirstStatus", new Object[0]);
        BaseRoomGameContext r0 = vf().B6();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.getGamePlaying());
    L7:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L9;
        Ef();
        wf().Z(true);
        return;
    L9:
        Kf();
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void Gf() {
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "showGuideAni", new Object[0]);
        r r1 = this.h;
        if (r1 == null) goto L7;
        YYConstraintLayout r2 = r1.getDragLayout();
        if (r2 == null) goto L7;
        float r3 = r2.getTranslationY();
    L8:
        r r4 = this.h;
        if (r4 == null) goto L11;
        YYConstraintLayout r5 = r4.getDragLayout();
    L12:
        ObjectAnimator r0 = com.yy.base.ani.g.b(r5, "translationY", new float[]{r3, 300.0f, r3});
        r0.setDuration(800);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this.h, "");
        r6.play(r0);
        r6.start();
        return;
    L11:
        r5 = null;
    L7:
        r3 = 0.0f;
        goto L8
    }

    private final void If() {
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "unBindObserver", new Object[0]);
        xf().a();
    }

    private final void Jf() {
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r0 = this.k;
        if (r0 == null) goto L20;
        BaseRoomGameContext r1 = getChannel().W2().B6();
        String r2 = null;
        if (r1 == null) goto L7;
        String r3 = r1.getGameId();
    L9:
        if (Intrinsics.c(r3, "ludoyuyinfang") == true) goto L17;
        BaseRoomGameContext r4 = getChannel().W2().B6();
        if (r4 == null) goto L14;
        r2 = r4.getGameId();
    L14:
        if (Intrinsics.c(r2, "nihuawocai_yn") == true) goto L17;
        boolean r5 = false;
    L18:
        r0.setInviteViewStatus(r5);
        return;
    L17:
        r5 = true;
        goto L18
    L7:
        r3 = null;
        goto L9
    }

    private final void Kf() {
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "updatePanelStatus", new Object[0]);
        List<m1> r1 = yf().Af();
        BaseRoomGameContext r2 = vf().B6();
        BottomSheetBehavior<ConstraintLayout> r3 = null;
        if (r2 == null) goto L5;
        Boolean r4 = Boolean.valueOf(r2.getGamePlaying());
    L6:
        List<g2> r5 = wf().e9();
        if (wf().A2() == false) goto L19;
        sf();
        ef().setSoftInputMode(48);
        BottomSheetBehavior<ConstraintLayout> r6 = this.l;
        if (r6 != null) goto L11;
        Intrinsics.x("bottomSheetBehavior");
    L12:
        r3.setState(3);
        com.yy.hiyo.channel.base.hiido.a.a.u();
        if (yf().W8() == false) goto L25;
        if (this.q == false) goto L25;
        if (getChannel().t3().S1() == true) goto L25;
        this.q = false;
        uf().edit().putBoolean("first_up_mic", false).apply();
        com.yy.base.taskexecutor.u.X(new q(this), 500);
    L25:
        if ((!r1.isEmpty()) == true) goto L31;
        if ((!r5.isEmpty()) == false) goto L48;
        if (getChannel().s3().c4() == true) goto L31;
    L48:
        if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L61;
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.d r7 = this.i;
        if (r7 == null) goto L53;
        r7.setVisibility(8);
    L53:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.c r8 = this.j;
        if (r8 == null) goto L57;
        r8.setVisibility(0);
    L57:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r9 = this.k;
        if (r9 == null) goto L61;
        r9.setVisibility(0);
    L61:
        rf(r1);
        return;
    L31:
        if (Intrinsics.c(r4, Boolean.FALSE) == false) goto L48;
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.d r10 = this.i;
        if (r10 == null) goto L36;
        r10.setVisibility(0);
    L36:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.c r0 = this.j;
        if (r0 == null) goto L40;
        r0.setVisibility(8);
    L40:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r11 = this.k;
        if (r11 == null) goto L44;
        r11.setVisibility(8);
    L44:
        ChannelGroupVoiceSeatPresenter r12 = (ChannelGroupVoiceSeatPresenter) getPresenter(ChannelGroupVoiceSeatPresenter.class);
        if (r12 == null) goto L61;
        r12.kh(r1);
        goto L61
    L11:
        r3 = r6;
        goto L12
    L19:
        ef().setSoftInputMode(32);
        BottomSheetBehavior<ConstraintLayout> r13 = this.l;
        if (r13 != null) goto L22;
        Intrinsics.x("bottomSheetBehavior");
    L23:
        r3.setState(4);
        goto L25
    L22:
        r3 = r13;
        goto L23
    L5:
        r4 = null;
        goto L6
    }

    private static final void Lf(GroupPlayPanelPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Gf();
    }

    public static /* synthetic */ void jf(GroupPlayPanelPresenter r0) {
        Lf(r0);
    }

    public static /* synthetic */ void kf(GroupPlayPanelPresenter r0, List r1) {
        Af(r0, r1);
    }

    public static /* synthetic */ void lf(GroupPlayPanelPresenter r0, View r1) {
        Cf(r0, r1);
    }

    public static /* synthetic */ void mf(GroupPlayPanelPresenter r0, View r1) {
        Df(r0, r1);
    }

    public static final /* synthetic */ o0 nf(GroupPlayPanelPresenter r0) {
        return r0.wf();
    }

    private final void pf() {
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "bindObserver", new Object[0]);
        xf().d(wf().a());
        xf().d(vf().B6());
    }

    private final void qf() {
        boolean r0 = yf().W8();
        boolean r1 = wf().v2();
        if (r0 == true) goto L7;
        if (r1 == true) goto L7;
        boolean r2 = false;
    L9:
        if (this.r == true) goto L12;
        if (r2 == false) goto L12;
        wf().Z(true);
    L12:
        this.r = r2;
        return;
    L7:
        r2 = true;
        goto L9
    }

    private final void rf(List<? extends m1> r11) {
        com.yy.base.env.l.c r0 = com.yy.base.env.l.o();
        Object r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.u();
    L6:
        if (r2 != null) goto L8;
        r2 = "";
    L8:
        Iterator<T> r12 = r11.iterator();
    L10:
        if (r12.hasNext() == false) goto L17;
        Object r3 = r12.next();
        if (((m1) r3).b != com.yy.appbase.account.b.n()) goto L14;
        boolean r5 = true;
    L15:
        if (r5 == false) goto L10;
        r1 = r3;
        goto L17
    L14:
        r5 = false;
    L17:
        m1 r4 = (m1) r1;
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "checkLeaveLastRoomSeat inSeat:" + r4 + ", coexistenceChannel:" + r2 + ", cur:" + e() + ", isDestroy:" + isDestroyed(), new Object[0]);
        if (r4 != null) goto L20;
        return;
    L20:
        if (isDestroyed() == false) goto L22;
        return;
    L22:
        if (Intrinsics.c(e(), r2) == false) goto L24;
        return;
    L24:
        if (p1.E(r2) == true) goto L39;
        boolean r13 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r2).T2().g6().isInSeat(com.yy.appbase.account.b.n());
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "checkLeaveLastRoomSeat in last room seat:" + r13, new Object[0]);
        if (r13 == false) goto L38;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_force_leave_party_channel, 1);
        v.r().a(com.yy.framework.core.d.REAL_EXIT_CHANNEL);
        return;
    L38:
        return;
    L39:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final SharedPreferences uf() {
        long r0 = com.yy.appbase.account.b.n();
        g1 r2 = g1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r2.e(r3, "CHANNEL_DRAG_GUIDE" + r0, 0);
    }

    private final com.yy.hiyo.channel.base.service.c vf() {
        return (com.yy.hiyo.channel.base.service.c) this.p.getValue();
    }

    private final o0 wf() {
        return (o0) this.n.getValue();
    }

    private final com.yy.base.event.kvo.helper.a xf() {
        return (com.yy.base.event.kvo.helper.a) this.m.getValue();
    }

    private final h1 yf() {
        return (h1) this.o.getValue();
    }

    private final void zf() {
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "initBottomSheet", new Object[0]);
        Ref$BooleanRef r0 = new Ref$BooleanRef();
        r r1 = this.h;
        if (r1 == null) goto L16;
        YYConstraintLayout r2 = r1.getDragLayout();
        if (r2 == null) goto L17;
        BottomSheetBehavior<ConstraintLayout> r3 = BottomSheetBehavior.from(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "from(dragLayout)");
        this.l = r3;
        BottomSheetBehavior<ConstraintLayout> r4 = null;
        if (r3 != null) goto L10;
        Intrinsics.x("bottomSheetBehavior");
        r3 = null;
    L10:
        r3.setState(4);
        BottomSheetBehavior<ConstraintLayout> r5 = this.l;
        if (r5 != null) goto L13;
        Intrinsics.x("bottomSheetBehavior");
    L14:
        r4.setBottomSheetCallback(new b(this, r0));
        return;
    L13:
        r4 = r5;
        goto L14
    L17:
        return;
    }

    public final void Ef() {
        BottomSheetBehavior<ConstraintLayout> r0 = this.l;
        if (r0 != null) goto L5;
        Intrinsics.x("bottomSheetBehavior");
        r0 = null;
    L5:
        r0.setState(3);
    }

    public final void Hf() {
        if (getChannel().s3().c4() == false) goto L6;
        List<m1> r0 = yf().Af();
        List<g2> r1 = wf().e9();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.J5(e(), r0.size(), r1.size());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "onDestroy", new Object[0]);
        super.onDestroy();
        If();
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(this.s);
        wf().a().getMWaitSeatList().clear();
        this.r = false;
    }

    public final void sf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        IPublicScreenModulePresenter r2 = (IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class);
        View r3 = null;
        if (r2 == null) goto L8;
        View r4 = r2.kf();
    L10:
        if (r4 == null) goto L14;
        r4.setAlpha(0.0f);
    L14:
        if (getChannel().s3().c4() == false) goto L27;
        GroupPlayMiniWaitPresenter r1 = (GroupPlayMiniWaitPresenter) getPresenter(GroupPlayMiniWaitPresenter.class);
        if (r1 == null) goto L18;
        c r5 = r1.uf();
    L19:
        if (r5 == null) goto L22;
        r5.setAlpha(0.0f);
    L22:
        GroupPlayMiniWaitPresenter r0 = (GroupPlayMiniWaitPresenter) getPresenter(GroupPlayMiniWaitPresenter.class);
        if (r0 == null) goto L25;
        r3 = r0.uf();
    L25:
        if (r3 == null) goto L41;
    L39:
        r3.setVisibility(8);
        return;
    L41:
        return;
    L18:
        r5 = null;
        goto L19
    L27:
        GroupPlayMiniPanelPresenter r6 = (GroupPlayMiniPanelPresenter) getPresenter(GroupPlayMiniPanelPresenter.class);
        if (r6 == null) goto L30;
        h r7 = r6.sf();
    L31:
        if (r7 == null) goto L34;
        r7.setAlpha(0.0f);
    L34:
        GroupPlayMiniPanelPresenter r8 = (GroupPlayMiniPanelPresenter) getPresenter(GroupPlayMiniPanelPresenter.class);
        if (r8 == null) goto L37;
        r3 = r8.sf();
    L37:
        if (r3 != null) goto L39;
        return;
    L30:
        r7 = null;
        goto L31
    L8:
        r4 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "container");
        if ((r6 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "setContainer", new Object[0]);
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        r r1 = new r(r2);
        this.h = r1;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.playpannel.GroupPlayPanelView");
        ((YYPlaceHolderView) r6).c(r1);
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        this.i = new com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.d(r3);
        r r7 = this.h;
        if (r7 == null) goto L10;
        YYPlaceHolderView r8 = r7.getVoiceSeatHolderView();
        if (r8 == null) goto L10;
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.d r4 = this.i;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.GroupPlayPanelVoiceSeatView");
        r8.c(r4);
    L10:
        ChannelGroupVoiceSeatPresenter r9 = (ChannelGroupVoiceSeatPresenter) getPresenter(ChannelGroupVoiceSeatPresenter.class);
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.d r5 = this.i;
        YYPlaceHolderView r10 = null;
        if (r5 == null) goto L13;
        YYPlaceHolderView r11 = r5.getVoiceSeatHolderView();
    L14:
        Intrinsics.e(r11);
        r9.ta(r11);
        FragmentActivity r12 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "mvpContext.context");
        this.j = new com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.c(r12);
        r r13 = this.h;
        if (r13 == null) goto L19;
        YYPlaceHolderView r14 = r13.getGameVoiceSeatHolderView();
        if (r14 == null) goto L19;
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.c r15 = this.j;
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.GroupPlayPanelVoiceGameSeatView");
        r14.c(r15);
    L19:
        ChannelGameVoiceSeatPresenter r16 = (ChannelGameVoiceSeatPresenter) getPresenter(ChannelGameVoiceSeatPresenter.class);
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.c r17 = this.j;
        if (r17 == null) goto L22;
        r10 = r17.getVoiceSeatHolderView();
    L22:
        Intrinsics.e(r10);
        r16.ta(r10);
        FragmentActivity r18 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r18, "mvpContext.context");
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r19 = new com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b(r18);
        this.k = r19;
        r19.setClickListener(new o(this));
        BasicRoomGamePlayPresenter r20 = (BasicRoomGamePlayPresenter) getPresenter(BasicRoomGamePlayPresenter.class);
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r21 = this.k;
        Intrinsics.e(r21);
        r20.If(r21);
        r r22 = this.h;
        if (r22 == null) goto L27;
        YYPlaceHolderView r23 = r22.getGameHolderView();
        if (r23 == null) goto L27;
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r24 = this.k;
        Intrinsics.f(r24, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.GroupPlayPanelGameView");
        r23.c(r24);
    L27:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.d r25 = this.i;
        if (r25 == null) goto L31;
        r25.setVisibility(8);
    L31:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.c r26 = this.j;
        if (r26 == null) goto L35;
        r26.setVisibility(8);
    L35:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r27 = this.k;
        if (r27 == null) goto L39;
        r27.setVisibility(8);
    L39:
        this.q = uf().getBoolean("first_up_mic", true);
        zf();
        pf();
        Ff();
        ((ChannelGroupVoiceSeatPresenter) getPresenter(ChannelGroupVoiceSeatPresenter.class)).U8().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), this.s);
        r r28 = this.h;
        if (r28 == null) goto L44;
        YYView r29 = r28.getDragCloseBt();
        if (r29 == null) goto L44;
        r29.setOnClickListener(new p(this));
    L44:
        Bf();
        return;
    L13:
        r11 = null;
        goto L14
    }

    public final void tf(float r4) {
        ChannelInfo r1 = Ze().baseInfo;
        View r2 = null;
        if (r1 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r1.isFamily());
    L7:
        if (com.yy.appbase.extension.a.a(r3) == true) goto L9;
        return;
    L9:
        if (isDestroyed() == false) goto L11;
        return;
    L11:
        VaultEntrancePresenter r5 = (VaultEntrancePresenter) getPresenter(VaultEntrancePresenter.class);
        if (r5 == null) goto L14;
        View r6 = r5.Lf();
    L15:
        if (r6 == null) goto L18;
        r6.setAlpha(r4);
    L18:
        TaskEntrancePresenter r7 = (TaskEntrancePresenter) getPresenter(TaskEntrancePresenter.class);
        if (r7 == null) goto L21;
        View r8 = r7.xf();
    L22:
        if (r8 == null) goto L25;
        r8.setAlpha(r4);
    L25:
        FamilyPartyPresenter r9 = (FamilyPartyPresenter) getPresenter(FamilyPartyPresenter.class);
        if (r9 == null) goto L28;
        View r10 = r9.xf();
    L29:
        if (r10 == null) goto L32;
        r10.setAlpha(r4);
    L32:
        FamilyPartyPresenter r0 = (FamilyPartyPresenter) getPresenter(FamilyPartyPresenter.class);
        if (r0 == null) goto L35;
        r2 = r0.vf();
    L35:
        if (r2 == null) goto L40;
        r2.setAlpha(r4);
        return;
    L40:
        return;
    L28:
        r10 = null;
        goto L29
    L21:
        r8 = null;
        goto L22
    L14:
        r6 = null;
        goto L15
    L5:
        r3 = null;
        goto L7
    }

    @KvoMethodAnnotation(name = "kvo_first_create_channel_group", sourceClass = GroupPlayData.class)
    public final void updateFirstCreatePanel(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "first_create_channel_group:" + r4.booleanValue(), new Object[0]);
        Kf();
        return;
    }

    @KvoMethodAnnotation(name = "game_playing", sourceClass = BaseRoomGameContext.class)
    public final void updateGamePanelMode(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "GAME_PLAYING:" + r4.booleanValue(), new Object[0]);
        Jf();
        Kf();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_panel_spread_status", sourceClass = GroupPlayData.class)
    public final void updatePlayPannel(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        com.yy.base.logger.m.l("GroupPlayPanelPresenter", "spread_status change:" + r4.booleanValue(), new Object[0]);
        Kf();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_wait_seat_list", sourceClass = GroupPlayData.class)
    public final void updateWaitSeatPanel(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        qf();
        Kf();
    }
}
