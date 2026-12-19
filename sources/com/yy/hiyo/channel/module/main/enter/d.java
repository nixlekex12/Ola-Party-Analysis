package com.yy.hiyo.channel.module.main.enter;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.l0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.lock.LockPresenter;
import com.yy.hiyo.channel.module.recommend.base.bean.c1;
import com.yy.hiyo.channel.x2;
import kotlin.Unit;
import net.ihago.base.srv.internalinvite.SceneType;
import net.ihago.channel.srv.mgr.ECode;

/* JADX INFO: loaded from: classes7.dex */
public class d implements com.yy.hiyo.channel.base.service.j.c {
    private final Context a;
    private LockPresenter b;
    private com.yy.framework.core.ui.dialog.frame.h c;

    class a implements LockPresenter.d {
        final /* synthetic */ EnterParam a;
        final /* synthetic */ d b;

        a(d r1, EnterParam r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public /* synthetic */ void a(String r1) {
            com.yy.hiyo.channel.creator.lock.d.a(this, r1);
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void b(String r3) {
            d.H(this.b).ef();
            EnterParam r0 = this.a;
            r0.pwdToken = "";
            r0.password = r3;
            Message r4 = Message.obtain();
            r4.what = com.yy.appbase.a.d.f;
            r4.obj = this.a;
            v.r().v(r4);
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void c(com.yy.hiyo.channel.cbase.model.bean.a r1) {
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void onCancel() {
            EnterParam r0 = this.a;
            if (r0 == null) goto L8;
            EnterParam.d r1 = r0.callBack;
            if (r1 == null) goto L9;
            r1.onError(1000002, "");
            this.a.callBack = null;
            return;
        L9:
            return;
        }
    }

    class b implements h0 {
        final /* synthetic */ EnterParam a;
        final /* synthetic */ d b;

        b(d r1, EnterParam r2) {
            this.b = r1;
            this.a = r2;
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
            r0.what = com.yy.appbase.a.d.y0;
            r0.obj = this.a.gameInfo.a;
            v.r().v(r0);
        }
    }

    class c implements l0 {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.l0
        public void onOk() {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.enter.d$d, reason: collision with other inner class name */
    class C1412d implements x {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ d c;

        C1412d(d r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            String r0 = UriProvider.z0();
            ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r0);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.j(this.a, this.b);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            com.yy.base.logger.m.l("ChannelJoinErrorHandler", "showConfirmDialog cancel", new Object[0]);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.g(this.a, this.b);
        }
    }

    public d(com.yy.framework.core.m r1) {
        this.a = r1.getContext();
    }

    public static /* synthetic */ Unit F(d r0, Runnable r1, Boolean r2) {
        return r0.M(r1, r2);
    }

    public static /* synthetic */ void G(EnterParam r0) {
        L(r0);
    }

    static /* synthetic */ LockPresenter H(d r0) {
        return r0.b;
    }

    private com.yy.framework.core.ui.dialog.frame.h I() {
        if (this.c != null) goto L6;
        this.c = new com.yy.framework.core.ui.dialog.frame.h(this.a);
    L6:
        return this.c;
    }

    private void J(EnterParam r5) {
        if (this.b != null) goto L6;
        this.b = new LockPresenter(this.a);
    L6:
        if (r5.entry == 24) goto L8;
    L10:
        boolean r0 = false;
    L11:
        if (r0 == true) goto L13;
        this.b.setChannelId(r5.roomId);
        this.b.Ed(1, x0.k(R.string.tips_room_lock_incorrect_pwd), new a(this, r5));
        RoomTrack.INSTANCE.showUserLock(r5.roomId);
        return;
    L13:
        if (r5.callBack == null) goto L18;
        r5.callBack = null;
        return;
    L18:
        return;
    L8:
        if ((((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).oj().s() instanceof com.yy.hiyo.channel.component.channelswipe.g) == false) goto L10;
        r0 = true;
        goto L11
    }

    private void K(String r4, String r5) {
        String r6 = d1.o("key_last_entry_room" + com.yy.appbase.account.b.n());
        if (com.yy.base.utils.r.e(r4) == false) goto L5;
        return;
    L5:
        if (r4.equals(r6) == false) goto L9;
        d1.t("key_last_entry_room" + com.yy.appbase.account.b.n());
        return;
    }

    private static /* synthetic */ void L(EnterParam r2) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r2;
        v.r().v(r0);
    }

    private /* synthetic */ Unit M(Runnable r1, Boolean r2) {
        if (r2.booleanValue() == false) goto L6;
        r1.run();
        I().a();
    L6:
        return Unit.a;
    }

    private void N(String r3, long r4, String r6) {
        e0 r0 = new e0();
        r0.w(x0.k(R.string.bocai_tips_refuse_dialog_title));
        r0.q(r6);
        r0.s(x0.k(R.string.bocai_tips_refuse_dialog_btn));
        r0.o(x0.k(R.string.dialog_ok));
        r0.n(new C1412d(this, r4, r3));
        I().x(r0);
        com.yy.hiyo.channel.cbase.channelhiido.b.a.q(r4, r3);
    }

    private void O(final Runnable r4) {
        com.yy.hiyo.invitation.code.base.inputdialog.c r0 = new com.yy.hiyo.invitation.code.base.inputdialog.c(SceneType.ThreeDParty.getValue(), new com.yy.hiyo.channel.module.main.enter.c(this, r4));
        I().x(r0);
        ToastUtils.n(this.a, x0.k(R.string.non_beta_users_tips));
    }

    private void P() {
        e0 r0 = new e0();
        r0.r(new com.yy.appbase.ui.dialog.p(0, x2.L.f(), w0.d(180.0f), w0.d(70.0f)));
        r0.q(x0.k(R.string.paid_live_full_tips));
        r0.x(false);
        r0.s(x0.k(R.string.btn_ok));
        r0.f();
        I().x(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void A(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L6:
        if (r1.isRoom == true) goto L8;
        int r4 = R.string.tips_channel_members_reach_limit;
    L9:
        com.yy.appbase.ui.toast.h.c(x0.k(r4), 0);
        return;
    L8:
        r4 = R.string.tips_room_members_reach_limit;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void B(EnterParam r1, long r2, String r4) {
        com.yy.base.logger.m.l("ChannelJoinErrorHandler", "join channel not match channel and show dialog", new Object[0]);
        com.yy.appbase.ui.dialog.i0 r3 = new com.yy.appbase.ui.dialog.i0.d().f(x0.k(R.string.dialog_ok)).g(x0.k(R.string.contact_dialog_cancel)).e(x0.k(R.string.tip_create_game_room)).d(new b(this, r1)).a();
        new com.yy.framework.core.ui.dialog.frame.h(this.a).x(r3);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void C(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_channel_invitation_click_reach_limit), 0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void D(long r1, String r3) {
        com.yy.base.logger.m.d("ChannelJoinErrorHandler", "onModifyChannelLimit ", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void E(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_multi_video_error), 0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void a(EnterParam r1, String r2, long r3, String r5) {
        String r4 = x0.l(R.string.tips_enter_channel_fail_by_black, new Object[]{""});
        if (TextUtils.isEmpty(r2) == false) goto L6;
        r2 = r4;
    L6:
        new com.yy.framework.core.ui.dialog.frame.h(this.a).x(com.yy.appbase.ui.dialog.l.c().l(true).r(true).m(x0.k(R.string.tips_black_enter_ok)).p(r2).j());
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void b(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void c(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L6:
        if (r1.isRoom == true) goto L8;
        int r4 = R.string.tips_private_channel_can_not_enter;
    L9:
        com.yy.appbase.ui.toast.h.c(x0.k(r4), 0);
        return;
    L8:
        r4 = R.string.tips_private_room_can_not_enter;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void d(String r1, EnterParam r2, String r3, long r4, String r6) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r3, 0);
    L5:
        EnterParam r5 = EnterParam.of(r1).V();
        if (r2 == null) goto L8;
        r5.entryInfo = r2.entryInfo;
    L8:
        Message r7 = Message.obtain();
        r7.what = com.yy.appbase.a.d.f;
        r7.obj = r5;
        v.r().v(r7);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void e(EnterParam r4, ChannelDetailInfo r5, com.yy.hiyo.channel.base.bean.x r6) {
        LockPresenter r0 = this.b;
        if (r0 == null) goto L5;
        r0.t9();
    L5:
        if (r6 == null) goto L25;
        ChannelPluginData r7 = r6.b;
        if (r7 != null) goto L9;
        return;
    L9:
        if (r7.mode != 1) goto L16;
        if (r5 == null) goto L16;
        ChannelInfo r8 = r5.baseInfo;
        if (r8 == null) goto L16;
        if (r8.isFamily() == false) goto L16;
        v r9 = v.r();
        int r10 = com.yy.appbase.a.d.N;
    L23:
        r9.a(r10);
        return;
    L16:
        if (r4 != null) goto L18;
    L22:
        r9 = v.r();
        r10 = com.yy.appbase.a.d.d0;
        goto L23
    L18:
        if (r5.baseInfo == null) goto L22;
        if (com.yy.appbase.account.b.n() != r5.baseInfo.ownerUid) goto L22;
        d1.y("key_last_entry_room" + com.yy.appbase.account.b.n(), r4.roomId);
        goto L22
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void f(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_join_number_no_arrow), 0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void g(EnterParam r1, com.yy.hiyo.channel.base.bean.j r2, String r3, long r4, String r6) {
        if (r1 == null) goto L5;
        K(r1.roomId, r3);
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L8;
        com.yy.appbase.ui.toast.h.c(r3, 0);
        return;
    L8:
        if (r1.isRoom == true) goto L10;
        int r5 = R.string.tips_channel_has_been_ban;
    L11:
        com.yy.appbase.ui.toast.h.c(x0.k(r5), 0);
        return;
    L10:
        r5 = R.string.tips_room_has_been_ban;
        goto L11
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void h(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L6:
        if (r1.isRoom == true) goto L8;
        int r4 = R.string.tips_channel_kickoff_can_not_enter;
    L9:
        com.yy.appbase.ui.toast.h.c(x0.k(r4), 0);
        return;
    L8:
        r4 = R.string.tips_room_kickoff_can_not_enter;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void i(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_channel_enter_invalid_invitation), 0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void j(EnterParam r3, String r4, long r5, String r7) {
        LockPresenter r6 = this.b;
        if (r6 == null) goto L6;
        r6.t9();
    L6:
        if (ServiceManagerProxy.d() == null) goto L10;
        c1 r8 = ((com.yy.hiyo.channel.module.recommend.base.i) ServiceManagerProxy.d().U(com.yy.hiyo.channel.module.recommend.base.i.class)).sG().f();
        if (r8 == null) goto L10;
        boolean r9 = r8.b();
    L11:
        if (r9 == false) goto L13;
        int r10 = 1;
    L14:
        Message r11 = Message.obtain();
        r11.what = com.yy.appbase.a.d.E0;
        Bundle r12 = new Bundle();
        r12.putInt(RemoteMessageConst.FROM, com.yy.hiyo.channel.base.bean.create.a.b.c);
        r12.putInt("roomType", r10);
        v.r().v(r11);
        com.yy.hiyo.channel.base.hiido.a.a.q(3);
        if (TextUtils.isEmpty(r4) == true) goto L17;
        com.yy.appbase.ui.toast.h.c(r4, 0);
        return;
    L17:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_channel_all_disband), 0);
        return;
    L13:
        r10 = -1;
    L10:
        r9 = false;
        goto L11
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void k(EnterParam r1, String r2, long r3, String r5) {
        J(r1);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void l(final EnterParam r1, String r2, long r3, String r5) {
        O(new com.yy.hiyo.channel.module.main.enter.b(r1));
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void m(EnterParam r8, String r9, long r10, String r12) {
        if (TextUtils.isEmpty(r9) == false) goto L6;
        com.yy.base.logger.m.d("ChannelJoinErrorHandler", "The tip of onAgeLimit is empty", new Object[0]);
        return;
    L6:
        com.yy.appbase.ui.toast.h.j(r9, x0.b(R.color.error_toast_bg), 4000, 20, 0.0f, false);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void n(EnterParam r1, long r2, String r4, long r5, String r7) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        r4 = x0.k(R.string.short_tips_not_scene_permit);
    L5:
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.c r6 = r1.gameInfo;
        if (r6 == null) goto L11;
        if (TextUtils.isEmpty(r6.a) == true) goto L11;
        String r3 = r1.gameInfo.a;
    L12:
        N(r3, r2, r4);
        return;
    L11:
        r3 = "";
        goto L12
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void o(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_join_number_no_arrow), 0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void p(EnterParam r3, int r4, String r5, Exception r6) {
        com.yy.base.logger.m.l("ChannelJoinErrorHandler", "error code: " + r4, new Object[0]);
        if (r4 != 1016) goto L6;
        return;
    L6:
        if (r3.entry != 41) goto L13;
        if (r3.isRoom == true) goto L10;
        Context r7 = com.yy.base.g.b;
        int r8 = R.string.tips_user_not_in_channel;
    L11:
        ToastUtils.q(r7, x0.k(r8), 0);
        return;
    L10:
        r7 = com.yy.base.g.b;
        r8 = R.string.tips_user_not_in_room;
        goto L11
    L13:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L17;
        int r9 = R.string.str_network_not_capable;
    L15:
        com.yy.appbase.ui.toast.h.c(x0.k(r9), 0);
        return;
    L17:
        if (com.yy.hiyo.proto.r.o().v() == true) goto L20;
        r9 = R.string.check_network_and_retry;
        goto L15
    L20:
        if (r4 != ECode.SEAT_FULL.getValue()) goto L23;
        r9 = R.string.short_tips_seat_full;
        goto L15
    L23:
        if (r4 != ECode.LIVE_FULL.getValue()) goto L25;
        P();
        return;
    L25:
        r9 = R.string.tips_unknown_error;
        goto L15
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void q(EnterParam r1, String r2, long r3, String r5) {
        if (r1 == null) goto L5;
        K(r1.roomId, r2);
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L8;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L8:
        if (r1.isRoom == true) goto L10;
        int r4 = R.string.tips_channel_not_exist;
    L11:
        com.yy.appbase.ui.toast.h.c(x0.k(r4), 0);
        return;
    L10:
        r4 = R.string.tips_room_not_exist;
        goto L11
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void r(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
    L5:
        J(r1);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void s(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
    L5:
        com.yy.appbase.ui.dialog.l r4 = com.yy.appbase.ui.dialog.l.c().l(true).r(true).m(x0.k(R.string.tips_black_enter_ok)).p(x0.k(R.string.tips_black_enter)).j();
        new com.yy.framework.core.ui.dialog.frame.h(this.a).x(r4);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void t(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_channel_contain_sensitive_word), 0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void u(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        Context r4 = this.a;
        r2 = x0.k(R.string.short_tips_scene_expired);
    L6:
        ToastUtils.n(r4, r2);
        return;
    L5:
        r4 = this.a;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void v(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_password_try_too_many), 0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void w(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        Context r4 = this.a;
        r2 = x0.k(R.string.short_tips_not_scene_permit);
    L6:
        ToastUtils.n(r4, r2);
        return;
    L5:
        r4 = this.a;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void x(EnterParam r2, String r3, long r4, String r6) {
        com.yy.base.logger.m.l("ChannelJoinErrorHandler", "join channel not match channel and show tip", new Object[0]);
        if (TextUtils.isEmpty(r3) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(r3, 0);
        return;
    L6:
        if (r2.isRoom == true) goto L8;
        int r5 = R.string.tips_channel_no_match;
    L9:
        com.yy.appbase.ui.toast.h.c(x0.k(r5), 0);
        return;
    L8:
        r5 = R.string.tips_room_no_match;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void y(EnterParam r1, String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(r2, 0);
        return;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.short_tips_gloabal_force_leave), 0);
    }

    @Override // com.yy.hiyo.channel.base.service.j.c
    public void z(EnterParam r1, String r2, long r3, String r5) {
        com.yy.base.logger.m.d("ChannelJoinErrorHandler", "onEnterLimitPopWindow param:%s, msgh:%s", new Object[]{r1, r2});
        new com.yy.framework.core.ui.dialog.frame.h(this.a).x(com.yy.appbase.ui.dialog.l.c().m(x0.k(R.string.dialog_ok)).p(r2).n(new c(this)).j());
    }
}
