package com.yy.hiyo.tools.revenue.seat.waitqueue;

import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.cbase.model.data.WaitingSeatKvoData;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.tools.revenue.seat.waitqueue.ui.WaitingSeatDescPanel;
import com.yy.hiyo.tools.revenue.seat.waitqueue.ui.WaitingSeatJumpQueueTipsDialog;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.srv.micqueue.DelReason;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class WaitingSeatPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.tools.revenue.seat.waitqueue.b {

    @NotNull
    public static final a q = null;

    @NotNull
    private final j h;

    @Nullable
    private com.yy.appbase.widget.d i;

    @Nullable
    private com.yy.base.taskexecutor.g j;

    @NotNull
    private final Runnable k;

    @Nullable
    private u<List<SeatItem>> l;

    @NotNull
    private final j m;

    @NotNull
    private final j n;

    @Nullable
    private com.yy.hiyo.channel.service.seat.b o;

    @NotNull
    private final e p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ WaitingSeatPresenter a;
        final /* synthetic */ com.yy.hiyo.channel.cbase.model.bean.c b;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            a() {
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@Nullable Boolean r1, @NotNull Object... r2) {
                Intrinsics.checkNotNullParameter(r2, "ext");
            }
        }

        b(WaitingSeatPresenter r1, com.yy.hiyo.channel.cbase.model.bean.c r2) {
            this.a = r1;
            this.b = r2;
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
            com.yy.hiyo.channel.service.seat.b r0 = WaitingSeatPresenter.pf(this.a);
            if (r0 == null) goto L6;
            Long r1 = this.b.b().uid;
            Intrinsics.checkNotNullExpressionValue(r1, "data.userInfo.uid");
            r0.l4(r1.longValue(), DelReason.kReasonMasterDel.getValue(), new a());
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        c() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            ToastUtils.l(com.yy.base.g.b, R.string.short_tips_join_succ);
        }
    }

    public static final class d implements com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b {
        final /* synthetic */ WaitingSeatPresenter a;

        d(WaitingSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.ui.b
        public void a(boolean r1, long r2) {
            if (r1 == true) goto L4;
            return;
        L4:
            if (WaitingSeatPresenter.nf(this.a).isShown() == false) goto L6;
            WaitingSeatPresenter.nf(this.a).J3();
        L6:
            WaitingSeatPresenter.qf(this.a, r2);
        }
    }

    public static final class e implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ WaitingSeatPresenter a;

        e(WaitingSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@Nullable String r1, @Nullable ChannelPluginData r2, @Nullable ChannelPluginData r3) {
            ((com.yy.hiyo.channel.service.seat.b) this.a.getChannel().c3(com.yy.hiyo.channel.service.seat.b.class)).A1();
        }
    }

    public static final class f implements com.yy.appbase.widget.d.b {
        final /* synthetic */ TextView a;
        final /* synthetic */ WaitingSeatPresenter b;

        f(TextView r1, WaitingSeatPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.widget.d.b
        public void a() {
            WaitingSeatPresenter.mf(this.b).a();
            WaitingSeatPresenter.rf(this.b, DelReason.kReasonCancelMic.getValue());
        }

        @Override // com.yy.appbase.widget.d.b
        public void b(int r5) {
            TextView r0 = this.a;
            if (r0 == null) goto L6;
            r0.setText(x0.l(R.string.short_tips_invite_sit_down_no, new Object[]{Integer.valueOf(r5)}));
            return;
        }
    }

    public static final class g implements h0 {
        final /* synthetic */ WaitingSeatPresenter a;

        g(WaitingSeatPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(WaitingSeatPresenter r0, w1 r1) {
            b(r0, r1);
        }

        private static final void b(WaitingSeatPresenter r0, w1 r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            WaitingSeatPresenter.rf(r0, DelReason.kReasonOnMic.getValue());
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.appbase.widget.d r0 = WaitingSeatPresenter.lf(this.a);
            if (r0 == null) goto L5;
            r0.a();
        L5:
            WaitingSeatPresenter.rf(this.a, DelReason.kReasonCancelMic.getValue());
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
            m.l("PickMeSeatWaitingPresenter", "showSeatInviteDialog onOK", new Object[0]);
            com.yy.appbase.widget.d r1 = WaitingSeatPresenter.lf(this.a);
            if (r1 == null) goto L12;
            r1.a();
        L12:
            SeatPresenter r2 = (SeatPresenter) this.a.getPresenter(SeatPresenter.class);     // Catch: Exception -> L9
            final WaitingSeatPresenter r4 = this.a;     // Catch: Exception -> L9
            if (r2.a9(-1, new com.yy.hiyo.tools.revenue.seat.waitqueue.e(r4)) == true) goto L14;
            WaitingSeatPresenter.rf(this.a, DelReason.kReasonOnMicFailed.getValue());     // Catch: Exception -> L9
            return;
        L14:
            return;
        L9:
            e = move-exception;
            m.c("PickMeSeatWaitingPresenter", "showSeatInviteDialog error", e, new Object[0]);
        }
    }

    public static final class h implements com.yy.appbase.callback.b<Boolean> {
        h() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
        }
    }

    public static final class i implements h0 {
        final /* synthetic */ WaitingSeatPresenter a;

        i(WaitingSeatPresenter r1) {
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
            WaitingSeatPresenter.rf(this.a, DelReason.kReasonLeave.getValue());
        }
    }

    static {
        q = new a(null);
    }

    public WaitingSeatPresenter() {
        this.h = k.b(new WaitingSeatPresenter$binder$2(this));
        this.k = new com.yy.hiyo.tools.revenue.seat.waitqueue.d(this);
        this.m = k.b(new WaitingSeatPresenter$mPanel$2(this));
        this.n = k.b(new WaitingSeatPresenter$mDialogLinkManager$2(this));
        this.p = new e(this);
    }

    private final com.yy.framework.core.ui.dialog.frame.h Af() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.n.getValue();
    }

    private final WaitingSeatDescPanel Bf() {
        return (WaitingSeatDescPanel) this.m.getValue();
    }

    private final boolean Cf(com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.cbase.model.bean.c> r10) {
        int r1 = zf(false);
        m.l("PickMeSeatWaitingPresenter", "canSitDown emptySeatIndexList size %s", new Object[]{Integer.valueOf(r1)});
        if (r1 > 0) goto L5;
    L19:
        return false;
    L5:
        if (r10.isEmpty() == false) goto L7;
    L18:
        return true;
    L7:
        if (r10.size() <= r1) goto L18;
        int r3 = 0;
    L10:
        if (r3 >= r1) goto L19;
        Long r4 = r10.get(r3).b().uid;
        long r5 = com.yy.appbase.account.b.n();
        if (r4 == null) goto L17;
        if (r4.longValue() != r5) goto L17;
        return true;
    L17:
        r3 = r3 + 1;
        goto L10
    }

    private final void Df(com.yy.hiyo.channel.service.seat.b r2) {
        this.o = r2;
        Ff();
        WaitingSeatKvoData r3 = r2.t1();
        yf().d(r3);
        yf().d(r3.getWaitingList());
    }

    private final void Ef() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().T2().g6().isInSeat(com.yy.appbase.account.b.n()) == false) goto L6;
        m.l("PickMeSeatWaitingPresenter", "already in seat", new Object[0]);
        ToastUtils.l(com.yy.base.g.b, R.string.short_tips_join_fail);
        return;
    L6:
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L10;
        r0.y1(new c());
        return;
    }

    private final void Ff() {
        LiveData<List<SeatItem>> r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).U8();
        u<List<SeatItem>> r1 = this.l;
        if (r1 == null) goto L5;
        Intrinsics.e(r1);
        r0.o(r1);
    L5:
        u<List<SeatItem>> r2 = new com.yy.hiyo.tools.revenue.seat.waitqueue.c(this);
        this.l = r2;
        Intrinsics.e(r2);
        r0.k(r2);
    }

    private static final void Gf(WaitingSeatPresenter r7, List r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.channel.service.seat.b r0 = r7.o;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.t1().isOpenedWaitingSeat() == true) goto L9;
        m.l("PickMeSeatWaitingPresenter", "observeSeatData return is not white room", new Object[0]);
        return;
    L9:
        WaitingSeatKvoData r1 = r0.t1();
        if (r7.zf(true) <= 0) goto L12;
        boolean r4 = true;
    L13:
        r1.setHasEmptySeat(r4);
        r7.tf();
        SeatItem r2 = null;
        Object r3 = null;
        if (r8 == null) goto L23;
        Iterator r5 = r8.iterator();
    L17:
        if (r5.hasNext() == false) goto L21;
        Object r6 = r5.next();
        if (((SeatItem) r6).isMe() == false) goto L17;
    L22:
        SeatItem r9 = (SeatItem) r6;
    L24:
        if (r9 != null) goto L26;
        r7.Bf().P3(0);
    L29:
        if (r8 == null) goto L40;
        Iterator r10 = r8.iterator();
    L32:
        if (r10.hasNext() == false) goto L39;
        Object r11 = r10.next();
        if (((SeatItem) r11).index != 1) goto L36;
        boolean r12 = true;
    L37:
        if (r12 == false) goto L32;
        r3 = r11;
        goto L39
    L36:
        r12 = false;
    L39:
        r2 = (SeatItem) r3;
    L40:
        WaitingSeatDescPanel r13 = r7.Bf();
        if (r2 == null) goto L43;
        long r14 = r2.uid;
    L44:
        r13.setManagerUser(r14);
        return;
    L43:
        r14 = 0;
        goto L44
    L26:
        r7.Bf().P3(8);
        if (r0.t1().getJoined() == false) goto L29;
        r7.Nf(DelReason.kReasonOnMic.getValue());
        goto L29
    L21:
        r6 = null;
        goto L22
    L23:
        r9 = null;
        goto L24
    L12:
        r4 = false;
        goto L13
    }

    private final boolean Hf() {
        List<SeatItem> r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().f();
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        return false;
    L11:
        int r4 = r0.size();
        int r5 = 0;
        int r6 = 0;
        boolean r7 = false;
    L12:
        if (r5 >= r4) goto L23;
        SeatItem r8 = r0.get(r5);
        Intrinsics.e(r8);
        if (0 != r8.uid) goto L22;
        if (r8.isLocked() == true) goto L22;
        int r9 = r8.index;
        if (r9 == 10) goto L22;
        if (r9 != 1) goto L21;
        r7 = true;
    L21:
        r6 = r6 + 1;
    L22:
        r5 = r5 + 1;
        goto L12
    L23:
        if (r6 != 1) goto L32;
        if (r7 == false) goto L33;
        return true;
    L33:
        return false;
    L32:
        return false;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    private final void If() {
        com.yy.base.taskexecutor.g r0 = this.j;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.j = null;
    }

    private final void Kf(long r4) {
        m.d("PickMeSeatWaitingPresenter", "sendGiftToUser uid=" + r4, new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(LocationRequest.PRIORITY_NO_POWER);
        r0.setSelectedUid(r.e(Long.valueOf(r4)));
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).zf(r0);
    }

    private final void Mf() {
        if (Af().m() == false) goto L6;
        m.l("PickMeSeatWaitingPresenter", "showSeatInviteDialog return", new Object[0]);
        return;
    L6:
        Af().x(new f0.e().c(true).h(x0.l(R.string.short_tips_invite_sit_down_no, new Object[]{30})).f(x0.k(R.string.short_tips_invite_sit_down_ok)).e(x0.k(R.string.short_tips_invite_sit_down)).d(new g(this)).a());
        TextView r0 = null;
        if (Af().a != null) goto L9;
    L11:
        com.yy.appbase.widget.d r1 = new com.yy.appbase.widget.d(30);
        this.i = r1;
        r1.d(new f(r0, this));
        com.yy.appbase.widget.d r2 = this.i;
        if (r2 == null) goto L15;
        r2.e();
        return;
    L15:
        return;
    L9:
        if (Af().a.getWindow() == null) goto L11;
        Window r3 = Af().a.getWindow();
        Intrinsics.e(r3);
        View r4 = r3.findViewById(R.id.btn_cancel);
        Intrinsics.f(r4, "null cannot be cast to non-null type android.widget.TextView");
        r0 = (TextView) r4;
        goto L11
    }

    private final void Nf(int r3) {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L6;
        r0.S6(r3, new h());
        return;
    }

    private final void Of() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        Long r1 = r0.t1().getWaitingJumpQueueGiftInfo().get(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r1 == null) goto L8;
        long r3 = r1.longValue();
    L10:
        if (r3 <= 0) goto L12;
        int r2 = R.string.queue_tips_unjoin_gift_clear;
    L13:
        Af().x(new f0.e().c(true).h(x0.k(R.string.btn_refuse)).f(x0.k(R.string.btn_accept)).e(x0.k(r2)).d(new i(this)).a());
        return;
    L12:
        r2 = R.string.short_tips_unjoin_queue;
        goto L13
    L8:
        r3 = 0;
        goto L10
    }

    public static /* synthetic */ void jf(WaitingSeatPresenter r0, List r1) {
        Gf(r0, r1);
    }

    public static /* synthetic */ void kf(WaitingSeatPresenter r0) {
        wf(r0);
    }

    public static final /* synthetic */ com.yy.appbase.widget.d lf(WaitingSeatPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h mf(WaitingSeatPresenter r0) {
        return r0.Af();
    }

    public static final /* synthetic */ WaitingSeatDescPanel nf(WaitingSeatPresenter r0) {
        return r0.Bf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.service.seat.b pf(WaitingSeatPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ void qf(WaitingSeatPresenter r0, long r1) {
        r0.Kf(r1);
    }

    public static final /* synthetic */ void rf(WaitingSeatPresenter r0, int r1) {
        r0.Nf(r1);
    }

    private final boolean sf() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.t1().isAutoInviteSeatDown() == true) goto L9;
        return false;
    L9:
        if (df() == null) goto L30;
        RoomData r2 = df();
        Intrinsics.e(r2);
        if (r2.getSeatData() == null) goto L30;
        RoomData r3 = df();
        Intrinsics.e(r3);
        if (r3.getSeatData().isInSeat(com.yy.appbase.account.b.n()) == false) goto L15;
        return false;
    L15:
        com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.cbase.model.bean.c> r1 = r0.t1().getWaitingList().datas;
        Intrinsics.checkNotNullExpressionValue(r1, "waitingService.getPickMe…oData().waitingList.datas");
        if (Hf() == false) goto L29;
        if (r1.size() <= 0) goto L29;
        Long r4 = r1.get(0).b().uid;
        long r5 = com.yy.appbase.account.b.n();
        if (r4 != null) goto L23;
        return false;
    L23:
        if (r4.longValue() == r5) goto L25;
        return false;
    L25:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L32;
        return true;
    L32:
        return false;
    L29:
        return Cf(r1);
    L30:
        return false;
    }

    private final void tf() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        Boolean r1 = null;
        if (r0 == null) goto L7;
        WaitingSeatKvoData r2 = r0.t1();
        if (r2 == null) goto L7;
        Boolean r3 = Boolean.valueOf(r2.isOpenedWaitingSeat());
    L9:
        if (com.yy.appbase.extension.a.a(r3) == true) goto L12;
        m.l("PickMeSeatWaitingPresenter", "checkAutoInviteSitDown return is not white room", new Object[0]);
        return;
    L12:
        com.yy.hiyo.channel.service.seat.b r4 = this.o;
        if (r4 == null) goto L18;
        WaitingSeatKvoData r5 = r4.t1();
        if (r5 == null) goto L18;
        r1 = Boolean.valueOf(r5.isAutoInviteSeatDown());
    L18:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L22;
        m.l("PickMeSeatWaitingPresenter", "checkAutoInviteSitDown return is not open invite", new Object[0]);
        return;
    L22:
        if (this.j != null) goto L24;
        this.j = com.yy.base.taskexecutor.u.h(1000, true);
    L24:
        com.yy.base.taskexecutor.g r6 = this.j;
        if (r6 == null) goto L28;
        r6.execute(this.k);
        return;
    L28:
        return;
    L7:
        r3 = null;
        goto L9
    }

    private final void uf() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.Nh());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L9;
        return;
    L9:
        com.yy.hiyo.channel.cbase.e r2 = com.yy.hiyo.channel.cbase.e.b;
        if (r2.getBoolean("key_channel_tools_waiting_seat_intro", false) == false) goto L12;
        return;
    L12:
        r2.putBoolean("key_channel_tools_waiting_seat_intro", true);
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        new com.yy.hiyo.tools.revenue.seat.waitqueue.ui.g.a(r3).h(false).a().v();
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void vf() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L7;
        WaitingSeatKvoData r1 = r0.t1();
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.getJoined());
    L9:
        if (com.yy.appbase.extension.a.a(r2) == true) goto L13;
        xf();
        return;
    L13:
        if (sf() == false) goto L15;
        Mf();
        return;
    L15:
        xf();
        return;
    L7:
        r2 = null;
        goto L9
    }

    private static final void wf(WaitingSeatPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.vf();
    }

    private final void xf() {
        Af().a();
        com.yy.appbase.widget.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private final com.yy.base.event.kvo.helper.a yf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final int zf(boolean r12) {
        List<SeatItem> r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().f();
        int r1 = 0;
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        return 0;
    L11:
        int r4 = r0.size();
        int r5 = 0;
    L12:
        if (r1 >= r4) goto L23;
        SeatItem r6 = r0.get(r1);
        Intrinsics.e(r6);
        if (0 != r6.uid) goto L22;
        if (r6.isLocked() == true) goto L22;
        int r7 = r6.index;
        if (r7 == 10) goto L22;
        if (r7 != 1) goto L21;
        if (r12 == false) goto L22;
    L21:
        r5 = r5 + 1;
    L22:
        r1 = r1 + 1;
        goto L12
    L23:
        return r5;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.b
    public boolean A4() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L7;
        WaitingSeatKvoData r1 = r0.t1();
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.isAutoInviteSeatDown());
    L9:
        return !com.yy.appbase.extension.a.a(r2);
    L7:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.b
    public void D() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        boolean r2 = true;
        m1 r1 = getChannel().T2().g6().getSeatByIndex(1);
        long r3 = 0;
        if (r1 == null) goto L8;
        long r5 = r1.b;
    L10:
        if (r5 > 0) goto L12;
    L14:
        r2 = false;
    L15:
        Long r4 = r0.t1().getWaitingJumpQueueGiftInfo().get(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r4 == null) goto L18;
        r3 = r4.longValue();
    L18:
        long r12 = r3;
        FragmentActivity r6 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "mvpContext.context");
        Af().x(new WaitingSeatJumpQueueTipsDialog.a(r6).o(r5).q(r2).n(r0.t1().getWaitingJumpQueueMinValue(), r0.t1().getCurTopGiftValue(), r12).p(new d(this)).l());
        return;
    L12:
        if (getChannel().T2().g6().isInSeat(com.yy.appbase.account.b.n()) == true) goto L14;
    L8:
        r5 = 0;
        goto L10
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.a
    public void Db(@NotNull com.yy.hiyo.channel.cbase.model.bean.c r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L6;
        com.yy.hiyo.channel.service.seat.a.C1770a.b(r0, r4, null, 2, null);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        com.yy.hiyo.channel.base.service.pluginservice.a r4 = getChannel().c3(com.yy.hiyo.channel.service.seat.b.class);
        Intrinsics.checkNotNullExpressionValue(r4, "channel.getPluginService…gSeatService::class.java)");
        Df((com.yy.hiyo.channel.service.seat.b) r4);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.b
    public void I9() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L7;
        WaitingSeatKvoData r1 = r0.t1();
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.getJoined());
    L9:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L11;
        Of();
        return;
    L11:
        Ef();
        return;
    L7:
        r2 = null;
        goto L9
    }

    public void Jf(@Nullable com.yy.appbase.callback.b<Boolean> r2) {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L6;
        r0.Tf(r2);
        return;
    }

    public final void Lf() {
        Bf().M3();
        Jf(null);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mic_line_window_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", getChannel().e()).p("user_role", String.valueOf(getChannel().t3().d4())));
    }

    @Override // com.yy.framework.core.ui.l.e
    public void N8(@Nullable l r1, boolean r2) {
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.a
    public void Ra(@NotNull RecyclerView.a0 r2) {
        Intrinsics.checkNotNullParameter(r2, "vh");
        Bf().L3(r2);
    }

    @Override // com.yy.framework.core.ui.l.e
    public void Yd(@Nullable l r1, boolean r2) {
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.a
    public void h5(long r12, long r14, long r16) {
        com.yy.hiyo.channel.service.seat.b r1 = this.o;
        if (r1 == null) goto L6;
        com.yy.hiyo.channel.service.seat.a.C1770a.a(r1, r12, r14, r16, null, 8, null);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().R2().Y2(this.p);
    }

    public final void j() {
        Bf().J3();
    }

    @Override // com.yy.framework.core.ui.l.e
    public void o9(@Nullable l r1) {
    }

    @KvoMethodAnnotation(name = "key_auto_invite", sourceClass = WaitingSeatKvoData.class)
    public final void onAutoInviteSitDownConfigChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.booleanValue() == false) goto L7;
        tf();
        return;
    L7:
        If();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().R2().k1(this.p);
        j();
        Af().a();
        yf().a();
        com.yy.appbase.widget.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        if (this.l == null) goto L8;
        LiveData<List<SeatItem>> r1 = ((SeatPresenter) getPresenter(SeatPresenter.class)).U8();
        u<List<SeatItem>> r2 = this.l;
        Intrinsics.e(r2);
        r1.o(r2);
    L8:
        com.yy.hiyo.channel.service.seat.b r3 = this.o;
        if (r3 == null) goto L13;
        WaitingSeatKvoData r4 = r3.t1();
        if (r4 == null) goto L13;
        r4.clear();
    L13:
        this.o = null;
        If();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "kvo_is_joined", sourceClass = WaitingSeatKvoData.class)
    public final void onJoinedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L6;
        tf();
        Bf().O3(r3.booleanValue());
        return;
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    public final void onListChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Bf().setData(r2);
        com.yy.hiyo.channel.service.seat.b r3 = this.o;
        if (r3 == null) goto L7;
        WaitingSeatKvoData r4 = r3.t1();
        if (r4 == null) goto L7;
        Boolean r5 = Boolean.valueOf(r4.getJoined());
    L9:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L12;
        tf();
        return;
    L12:
        return;
    L7:
        r5 = null;
        goto L9
    }

    @KvoMethodAnnotation(name = "kvo_waiting_queue", sourceClass = WaitingSeatKvoData.class)
    public final void onTotalChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Integer r3 = (Integer) r2.o();
        if (r3 == null) goto L6;
        Bf().Q3(r3.intValue());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_opened_queue_white", sourceClass = WaitingSeatKvoData.class)
    public final void onWhiteRoomChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.hiyo.channel.cbase.model.data.a r3 = (com.yy.hiyo.channel.cbase.model.data.a) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a() == false) goto L9;
        Jf(null);
        uf();
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.b
    public void p1(@Nullable com.yy.appbase.callback.b<Boolean> r2) {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L6;
        r0.p1(r2);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.b
    public void s6() {
        m1 r0 = getChannel().T2().g6().getSeatByIndex(1);
        if (r0 == null) goto L7;
        long r1 = r0.b;
        if (r1 <= 0) goto L7;
        Kf(r1);
        return;
    L7:
        m.l("PickMeSeatWaitingPresenter", "managerUser = null, onSendGiftClick return", new Object[0]);
        ToastUtils.n(com.yy.base.g.b, x0.k(R.string.queue_tips_jump_button_send_gift_fail));
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.b
    public boolean t1() {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.Jc();
    }

    @Override // com.yy.framework.core.ui.l.e
    public void t3(@Nullable l r1) {
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.a
    public void u9(@NotNull UserInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "userInfo");
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Bf().setNoMoreData(!((Boolean) r3.n(Boolean.FALSE)).booleanValue());
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.b
    public void w4(boolean r3) {
        com.yy.hiyo.channel.service.seat.b r0 = this.o;
        if (r0 == null) goto L10;
        WaitingSeatKvoData r1 = r0.t1();
        if (r1 == null) goto L11;
        r1.setAutoInviteSeatDown(!r3);
        com.yy.hiyo.channel.service.seat.b r2 = this.o;
        if (r2 == null) goto L12;
        r2.re(r3, WaitingSeatPresenter$changeForbidAutomaticSeat$1$1.INSTANCE);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.framework.core.ui.l.e
    public /* synthetic */ void w5() {
        com.yy.framework.core.ui.m.a(this);
    }

    @Override // com.yy.hiyo.tools.revenue.seat.waitqueue.a
    public void wc(@NotNull com.yy.hiyo.channel.cbase.model.bean.c r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        f0 r4 = new f0.e().c(true).h(x0.k(R.string.btn_refuse)).f(x0.k(R.string.btn_accept)).e(x0.k(R.string.short_tips_unjoin_queue)).d(new b(this, r3)).a();
        Af().x(r4);
    }
}
