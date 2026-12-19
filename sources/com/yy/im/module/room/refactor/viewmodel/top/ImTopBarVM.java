package com.yy.im.module.room.refactor.viewmodel.top;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.j1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.base.ImRecommendGameInfoManager;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.r;
import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import com.yy.im.module.room.SingleUserIMTitleLayout;
import com.yy.im.module.room.refactor.viewmodel.HiidoReportVM;
import com.yy.mediaservice.x;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ImTopBarVM extends BaseImTopBarView implements t {

    @Nullable
    private com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> h;
    private long i;
    private int j;
    private int k;
    private int l;
    private int m;

    @NotNull
    private final Function0<Unit> n;

    public static final class a implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ ImTopBarVM a;

        a(ImTopBarVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            if (ImTopBarVM.Jf(this.a) == null) goto L9;
            com.yy.hiyo.voice.base.roomvoice.e r3 = ImTopBarVM.Jf(this.a);
            Intrinsics.e(r3);
            if (r3.a == 0) goto L9;
            if (com.yy.appbase.extensions.f.b(this.a.getMvpContext().I().pf()) == true) goto L9;
            com.yy.hiyo.voice.base.roomvoice.e r4 = ImTopBarVM.Jf(this.a);
            Intrinsics.e(r4);
            r4.a.changeMicStatus(true);
        L9:
            this.a.Rf();
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ ImTopBarVM a;

        b(ImTopBarVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            if (ImTopBarVM.Jf(this.a) == null) goto L10;
            com.yy.hiyo.voice.base.roomvoice.e r3 = ImTopBarVM.Jf(this.a);
            Intrinsics.e(r3);
            if (r3.a == 0) goto L11;
            com.yy.hiyo.voice.base.roomvoice.e r4 = ImTopBarVM.Jf(this.a);
            Intrinsics.e(r4);
            if (r4.a.mMyStatus.isMicOpen() == true) goto L12;
            com.yy.hiyo.voice.base.roomvoice.e r5 = ImTopBarVM.Jf(this.a);
            Intrinsics.e(r5);
            T r6 = r5.a;
            com.yy.hiyo.voice.base.roomvoice.e r0 = ImTopBarVM.Jf(this.a);
            Intrinsics.e(r0);
            r6.changeMicStatus(!r0.a.mMyStatus.isMicOpen());
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class c implements SingleUserIMTitleLayout.a {
        final /* synthetic */ ImTopBarVM a;

        c(ImTopBarVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.SingleUserIMTitleLayout.a
        public void a(@NotNull View r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r4, "view");
            if (r5 == false) goto L17;
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L7;
            com.yy.hiyo.channel.secretcall.a r1 = (com.yy.hiyo.channel.secretcall.a) r0.U(com.yy.hiyo.channel.secretcall.a.class);
        L8:
            boolean r2 = true;
            if (r1 != null) goto L11;
        L13:
            r2 = false;
        L14:
            if (r2 == false) goto L17;
            ImTopBarVM.Kf(this.a, r4);
            return;
        L11:
            if (r1.XK() != true) goto L13;
        L7:
            r1 = null;
        L17:
            this.a.Vf(r4, r5);
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ Function0<Unit> a;

        d(Function0<Unit> r1) {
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
            this.a.invoke();
        }
    }

    public static final class e implements h0 {
        final /* synthetic */ ImTopBarVM a;

        e(ImTopBarVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.framework.core.ui.dialog.frame.h r0 = this.a.getMvpContext().M();
            if (r0 == null) goto L5;
            r0.a();
        L5:
            this.a.qf();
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
            com.yy.framework.core.ui.dialog.frame.h r0 = this.a.getMvpContext().M();
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    public static final class f implements h0 {
        final /* synthetic */ ImTopBarVM a;
        final /* synthetic */ View b;

        f(ImTopBarVM r1, View r2) {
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
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.p.f;
            v.r().v(r0);
            this.a.Vf(this.b, true);
        }
    }

    public ImTopBarVM() {
        this.j = 1;
        this.n = new ImTopBarVM$bindMicStatusRunnable$1(this);
        z r0 = z.i();
        r0.p(com.yy.framework.core.e.r, this);
        r0.p(com.yy.appbase.notify.a.C, this);
        r0.p(q.s, this);
    }

    public static /* synthetic */ void Af(Function0 r0) {
        Yf(r0);
    }

    public static /* synthetic */ void Bf(ImTopBarVM r0, DialogInterface r1) {
        eg(r0, r1);
    }

    public static /* synthetic */ void Cf(ImTopBarVM r0, long r1, int r3) {
        hg(r0, r1, r3);
    }

    public static /* synthetic */ void Df(ImTopBarVM r0) {
        Uf(r0);
    }

    public static /* synthetic */ void Ef(Function0 r0) {
        Xf(r0);
    }

    public static /* synthetic */ void Ff(ImTopBarVM r0, boolean r1) {
        Pf(r0, r1);
    }

    public static /* synthetic */ void Gf(Function0 r0) {
        kg(r0);
    }

    public static final /* synthetic */ void Hf(ImTopBarVM r0) {
        r0.Mf();
    }

    public static final /* synthetic */ void If(ImTopBarVM r0) {
        r0.Of();
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.roomvoice.e Jf(ImTopBarVM r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Kf(ImTopBarVM r0, View r1) {
        r0.fg(r1);
    }

    private final void Lf(long r3, String r5) {
        if (((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Mm().get(Long.valueOf(r3)) != null) goto L6;
        UserSpeakStatus r0 = new UserSpeakStatus(r3, 0);
        ConcurrentHashMap<Long, UserSpeakStatus> r6 = ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Mm();
        Intrinsics.checkNotNullExpressionValue(r6, "getServiceManager()\n    …)\n                .speaks");
        r6.put(Long.valueOf(r3), r0);
        return;
    }

    private final void Mf() {
        c0 r0 = ServiceManagerProxy.d();
        com.yy.hiyo.voice.base.roomvoice.e r1 = null;
        RoomUserMicStatus r2 = null;
        r2 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.secretcall.a r3 = (com.yy.hiyo.channel.secretcall.a) r0.U(com.yy.hiyo.channel.secretcall.a.class);
    L6:
        boolean r4 = true;
        if (r3 != null) goto L9;
    L11:
        r4 = false;
    L12:
        if (r4 == false) goto L23;
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r5 = this.h;
        if (r5 == null) goto L18;
        T r6 = r5.a;
        if (r6 == 0) goto L18;
        r2 = r6.mMyStatus;
    L18:
        if (r2 == null) goto L32;
        r2.setMicOpen(false);
        return;
    L32:
        return;
    L23:
        if (getMvpContext().Q().A() == false) goto L26;
        return;
    L26:
        if (((x) getServiceManager().U(x.class)).Ji() != null) goto L33;
        com.yy.hiyo.voice.base.roomvoice.b r7 = (com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class);
        if (r7 == null) goto L30;
        r1 = r7.Ia(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), Ye()), 3, null);
    L30:
        this.h = r1;
        Nf(r1);
        return;
    L33:
        return;
    L9:
        if (r3.XK() != true) goto L11;
    L5:
        r3 = null;
        goto L6
    }

    private final void Nf(com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r4) {
        if (r4 == null) goto L4;
        Object r0 = r4.a;
    L5:
        if (r0 == null) goto L19;
        com.yy.base.logger.m.o();
        T r1 = r4.a;
        if (r1 == 0) goto L13;
        RoomUserMicStatus r2 = r1.mMyStatus;
        if (r2 == null) goto L13;
        if (r2.isMicOpen() != true) goto L13;
        boolean r3 = true;
    L14:
        if (r3 == false) goto L16;
        this.j = 1;
    L17:
        com.yy.base.event.kvo.a.a(r4.a.mMyStatus, this, "onMyMicStatusChange");
        com.yy.base.event.kvo.a.a(r4.a.mOtherStatus, this, "onOtherMicStatusChange");
        Lf(com.yy.appbase.account.b.n(), "onMySpeakStatusChange");
        Lf(Ye(), "onOtherSpeakStatusChange");
        Rf();
        return;
    L16:
        this.j = 0;
    L13:
        r3 = false;
        goto L14
    L19:
        return;
    L4:
        r0 = null;
        goto L5
    }

    private final void Of() {
        Message r0 = Message.obtain();
        if (com.yy.base.env.l.v0() == false) goto L5;
        int r1 = com.yy.framework.core.d.EXIT_ROOM;
    L6:
        r0.what = r1;
        r0.obj = new l(this);
        v.r().v(r0);
        return;
    L5:
        r1 = com.yy.appbase.a.d.g;
        goto L6
    }

    private static final void Pf(ImTopBarVM r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == false) goto L6;
        r1.Qf(true);
        return;
    }

    private final void Qf(boolean r6) {
        if (getMvpContext().Q().A() == false) goto L6;
        return;
    L6:
        if (r6 == true) goto L17;
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r7 = this.h;
        if (r7 == null) goto L17;
        Intrinsics.e(r7);
        if (r7.a == 0) goto L17;
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r8 = this.h;
        Intrinsics.e(r8);
        if (r8.a.mMyStatus.isMicOpen() == true) goto L15;
        Context r9 = Xe();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.J((Activity) r9, new b(this));
        return;
    L15:
        getMvpContext().r().hg(this.i);
        this.i = 0;
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r10 = this.h;
        Intrinsics.e(r10);
        T r11 = r10.a;
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.h;
        Intrinsics.e(r0);
        r11.changeMicStatus(!r0.a.mMyStatus.isMicOpen());
        return;
    L17:
        com.yy.hiyo.voice.base.roomvoice.e r12 = ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Ia(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), Ye()), 3, null);
        this.h = r12;
        Nf(r12);
        Context r13 = Xe();
        Intrinsics.f(r13, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.J((Activity) r13, new a(this));
    }

    private final boolean Sf() {
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.h;
        if (r0 == null) goto L14;
        T r1 = r0.a;
        if (r1 != 0) goto L7;
        return false;
    L7:
        if (r1.getOtherStatus().getUid() != 0) goto L9;
        return false;
    L9:
        if (r1.getMyStatus().isMicOpen() == true) goto L11;
        return false;
    L11:
        if (r1.getOtherStatus().isMicOpen() == false) goto L19;
        return true;
    L19:
        return false;
    L14:
        return false;
    }

    private final void Tf(long r1, int r3) {
        if (r3 != 0) goto L4;
        int r4 = 3;
    L5:
        Zf(r1, r4);
        return;
    L4:
        r4 = 2;
        goto L5
    }

    private static final void Uf(ImTopBarVM r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.im.base.m r0 = n.a.u(r4.Ye(), true);
        ((r) r4.getServiceManager().U(r.class)).wx().a(r0, null);
    }

    private static final void Xf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void Yf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void ag(long r9, int r11) {
        if (com.yy.base.g.f == false) goto L9;
        StringBuilder r0 = new StringBuilder();
        r0.append("onUpdateVoiceStatusInner:is_me=");
        if (com.yy.appbase.account.b.n() != r9) goto L7;
        boolean r3 = true;
    L8:
        r0.append(r3);
        r0.append(" status:");
        r0.append(r11);
        com.yy.base.logger.m.l("BaseImTopBarView", r0.toString(), new Object[0]);
        goto L9
    L7:
        r3 = false;
    L9:
        long r4 = com.yy.appbase.account.b.n();
        if (com.yy.base.g.f == false) goto L13;
        com.yy.base.featurelog.d.b("FTVoice", "onUpdateVoiceStatusInner status = " + r11 + "  uid = " + r9 + "  AccountUtil.getUid() = " + r4 + "  mTargetUid = " + Ye(), new Object[0]);
    L13:
        if (r4 != r9) goto L26;
        if (r11 == 0) goto L17;
        if (r11 == 1) goto L17;
    L19:
        if (com.yy.base.g.f == false) goto L21;
        com.yy.base.featurelog.d.b("FTVoice", "onUpdateVoiceStatusInner updateMyVoiceStatus status = " + r11, new Object[0]);
    L21:
        SingleUserIMTitleLayout r10 = hf();
        if (r10 == null) goto L24;
        r10.e4(r11);
    L24:
        getMvpContext().y().xf(r11);
        return;
    L17:
        this.k = r11;
        goto L19
    L26:
        if (Ye() == r9) goto L28;
        return;
    L28:
        if (com.yy.base.g.f == false) goto L30;
        com.yy.base.featurelog.d.b("FTVoice", "onUpdateVoiceStatusInner updateTargetVoiceStatus status = " + r11, new Object[0]);
    L30:
        SingleUserIMTitleLayout r12 = hf();
        Intrinsics.e(r12);
        r12.i4(r11);
        if (r11 == 0) goto L34;
        if (r11 == 1) goto L34;
        return;
    L34:
        this.l = r11;
    }

    private final void bg() {
        if (this.i == 0) goto L6;
        getMvpContext().r().hg(this.i);
        this.i = 0;
        return;
    }

    private final void cg(Function0<Unit> r9) {
        f0 r0 = new f0(x0.k(R.string.tips_current_in_party_room), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new d(r9));
        new com.yy.framework.core.ui.dialog.frame.h(Xe()).x(r0);
    }

    private final void dg() {
        f0 r7 = new f0(x0.k(R.string.leave_im_room_tips), x0.k(R.string.stay_im_room), x0.k(R.string.leave_im_room), true, false, new e(this));
        r7.c(new k(this));
        new com.yy.framework.core.ui.dialog.frame.h(Xe()).x(r7);
    }

    private static final void eg(ImTopBarVM r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.framework.core.ui.dialog.frame.h r2 = r0.getMvpContext().M();
        if (r2 == null) goto L5;
        r2.a();
    L5:
        r0.qf();
    }

    private final void fg(View r9) {
        f0 r0 = new f0(x0.k(R.string.tips_in_secret_call_close), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new f(this, r9));
        new com.yy.framework.core.ui.dialog.frame.h(Xe()).x(r0);
    }

    private static final void hg(ImTopBarVM r5, long r6, int r8) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.hf() != null) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() != r6) goto L11;
        if (r5.l != 1) goto L28;
        if (r8 != 1) goto L29;
        j1.e(r5.Xe(), x0.k(R.string.im_mic_target_open_tip));
        return;
    L29:
        return;
    L28:
        return;
    L11:
        if (r5.Ye() != r6) goto L31;
        Intrinsics.checkNotNullExpressionValue(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r5.Ye()), "getService(IUserInfoServ… .getUserInfo(mTargetUid)");
        int r7 = r5.k;
        if (r7 == 1) goto L15;
    L18:
        if (r7 != 1) goto L22;
        if (r8 != 1) goto L22;
        Context r9 = r5.Xe();
        String r10 = x0.k(R.string.im_mic_target_open_tip);
    L21:
        j1.e(r9, r10);
    L22:
        if (r8 == 0) goto L25;
        if (r8 == 1) goto L25;
        return;
    L25:
        r5.m = r8;
        return;
    L15:
        if (r5.m != 1) goto L18;
        if (r8 != 0) goto L18;
        r9 = r5.Xe();
        r10 = x0.k(R.string.im_mic_target_close_tip);
        goto L21
    }

    private final void ig(long r3) {
        UserSpeakStatus r4 = ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Mm().get(Long.valueOf(r3));
    }

    private final void jg(com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r5) {
        final Function0<Unit> r0 = this.n;
        u.Z(new m(r0));
        Intrinsics.e(r5);
        if (r5.a == 0) goto L14;
        com.yy.base.logger.m.o();
        RoomUserMicStatus r1 = r5.a.mMyStatus;
        if (r1 == null) goto L7;
        com.yy.base.event.kvo.a.h(r1, this, "onMyMicStatusChange");
    L8:
        RoomUserMicStatus r6 = r5.a.mOtherStatus;
        if (r6 == null) goto L11;
        com.yy.base.event.kvo.a.h(r6, this, "onOtherMicStatusChange");
    L12:
        ig(com.yy.appbase.account.b.n());
        ig(Ye());
        return;
    L11:
        com.yy.base.logger.m.l("BaseImTopBarView", "获取别人的状态为空", new Object[0]);
        goto L12
    L7:
        com.yy.base.logger.m.l("BaseImTopBarView", "获取我自己的状态为空", new Object[0]);
        goto L8
    }

    private static final void kg(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public final void Rf() {
        if (com.yy.appbase.extensions.f.b(getMvpContext().I().pf()) == false) goto L21;
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.h;
        boolean r1 = true;
        if (r0 == null) goto L13;
        T r2 = r0.a;
        if (r2 == 0) goto L13;
        RoomUserMicStatus r3 = r2.mMyStatus;
        if (r3 == null) goto L13;
        if (r3.isMicOpen() != true) goto L13;
    L14:
        if (r1 == false) goto L22;
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r4 = this.h;
        if (r4 == null) goto L23;
        T r5 = r4.a;
        if (r5 == 0) goto L24;
        r5.changeMicStatus(false);
        return;
    L24:
        return;
    L23:
        return;
    L22:
        return;
    L13:
        r1 = false;
        goto L14
    }

    public final void Vf(@Nullable View r3, boolean r4) {
        com.yy.base.logger.m.l("BaseImTopBarView", "onMicButtonClick turnOn:%b", new Object[]{Boolean.valueOf(r4)});
        if (((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0() == null) goto L5;
        cg(new ImTopBarVM$onMicButtonClick$1(this));
        return;
    L5:
        Qf(false);
    }

    public void Wf() {
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.h;
        boolean r1 = true;
        if (r0 == null) goto L11;
        T r2 = r0.a;
        if (r2 == 0) goto L11;
        RoomUserMicStatus r3 = r2.mMyStatus;
        if (r3 == null) goto L11;
        if (r3.isMicOpen() != true) goto L11;
    L12:
        if (r1 == false) goto L19;
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r4 = this.h;
        if (r4 == null) goto L19;
        T r5 = r4.a;
        if (r5 == 0) goto L19;
        r5.changeMicStatus(false);
    L19:
        if (0 == Ye()) goto L22;
        getMvpContext().p().Aa();
        getMvpContext().p().Xf();
        return;
    L22:
        return;
    L11:
        r1 = false;
        goto L12
    }

    public final void Zf(long r4, int r6) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.featurelog.d.b("FTVoice", "onUpdateVoiceStatus  status = " + r6 + "  uid = " + r4, new Object[0]);
    L5:
        ag(r4, r6);
    }

    public final void gg(final long r2, final int r4) {
        u.W(new j(this, r2, r4));
    }

    @Override // com.yy.im.module.room.refactor.viewmodel.top.BaseImTopBarView
    public void kf(@Nullable SingleUserIMTitleLayout r2) {
        super.kf(r2);
        if (r2 == null) goto L6;
        r2.setMicButtonClickListener(new c(this));
        r2.setOnFollowClick(new ImTopBarVM$initTitle$1$2(this));
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.a != com.yy.appbase.notify.a.C) goto L10;
        Object r0 = r4.b;
        if ((r0 instanceof UserSpeakStatus) == false) goto L10;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.voice.base.bean.UserSpeakStatus");
        UserSpeakStatus r1 = (UserSpeakStatus) r0;
        Tf(r1.getUid(), r1.getStatus());
    L10:
        if (r4.a != q.s) goto L15;
        SingleUserIMTitleLayout r5 = hf();
        if (r5 == null) goto L16;
        r5.j4(getMvpContext().I().pf());
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.h;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.a == 0) goto L7;
        HiidoReportVM r1 = getMvpContext().r();
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r2 = this.h;
        Intrinsics.e(r2);
        r1.gg(r2, this.j);
        jg(this.h);
        ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).m6(this.h, 7);
    L7:
        u.q(new g(this));
        z r3 = z.i();
        r3.t(com.yy.framework.core.e.r, this);
        r3.t(com.yy.appbase.notify.a.C, this);
        SingleUserIMTitleLayout r4 = hf();
        if (r4 == null) goto L11;
        r4.setOnBackButtonClickListener(null);
        r4.setOnTargetUserAvatarClickListener(null);
        r4.setOnTargetUserNameClickListener(null);
        r4.setMicButtonClickListener(null);
        r4.setSettingClickListener(null);
        return;
    }

    @KvoMethodAnnotation(name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public final void onMyMicStatusChange(@Nullable com.yy.base.event.kvo.b r4) {
        if (r4 == null) goto L11;
        Boolean r5 = (Boolean) r4.o();
        if (r5 == null) goto L12;
        r5.booleanValue();
        if (r5.booleanValue() == false) goto L8;
        long r0 = System.currentTimeMillis();
    L9:
        this.i = r0;
        Zf(com.yy.appbase.account.b.n(), r5.booleanValue() ? 1 : 0);
        getMvpContext().t().Af(r5.booleanValue());
        return;
    L8:
        getMvpContext().r().hg(this.i);
        r0 = 0;
        goto L9
    L12:
        return;
    }

    @KvoMethodAnnotation(name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public final void onOtherMicStatusChange(@Nullable com.yy.base.event.kvo.b r4) {
        if (r4 == null) goto L7;
        Boolean r5 = (Boolean) r4.o();
        if (r5 == null) goto L8;
        r5.booleanValue();
        Zf(Ye(), r5.booleanValue() ? 1 : 0);
        gg(Ye(), r5.booleanValue() ? 1 : 0);
        return;
    L8:
        return;
    }

    @Override // com.yy.im.module.room.refactor.viewmodel.top.BaseImTopBarView
    public void onPause() {
        super.onPause();
        bg();
    }

    @Override // com.yy.im.module.room.refactor.viewmodel.top.BaseImTopBarView
    public void onResume() {
        super.onResume();
        final Function0<Unit> r0 = this.n;
        u.Z(new h(r0));
        final Function0<Unit> r1 = this.n;
        u.X(new i(r1), 500);
    }

    @Override // com.yy.im.module.room.refactor.viewmodel.top.BaseImTopBarView
    public void rf() {
        if (Sf() == false) goto L5;
        dg();
        return;
    L5:
        qf();
    }

    @Override // com.yy.im.module.room.refactor.viewmodel.top.BaseImTopBarView
    public void sf() {
        super.sf();
        getMvpContext().r().hg(this.i);
        this.i = 0;
        ImRecommendGameInfoManager.INSTANCE.clearImTargetUidRecommendGameData();
    }
}
