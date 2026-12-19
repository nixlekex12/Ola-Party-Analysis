package com.yy.hiyo.wallet.redpacket.room.presenter.send;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.l;
import com.yy.appbase.ui.dialog.l0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import java.util.List;
import net.ihago.money.api.redpacket.Code;
import net.ihago.money.api.redpacket.GetSendConfigReq;
import net.ihago.money.api.redpacket.GetSendConfigRes;
import net.ihago.money.api.redpacket.SendGear;
import net.ihago.money.api.redpacket.SendPacketReq;
import net.ihago.money.api.redpacket.SendPacketRes;

/* JADX INFO: loaded from: classes9.dex */
public class c implements com.yy.hiyo.wallet.redpacket.room.presenter.c, com.yy.hiyo.wallet.redpacket.room.presenter.send.a {
    private d a;
    private com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.d b;
    private SendGear c;
    private h d;
    private Context e;

    class a extends k<GetSendConfigRes> {
        final /* synthetic */ c g;

        a(c r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetSendConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.d("FTRedPacketSendPresenter", "reqPacketGear code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            ToastUtils.q(g.b, x0.k(R.string.tips_gift_service_error), 0);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetSendConfigRes) r1, r2, r4);
        }

        public void x(@NonNull GetSendConfigRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            m.l("FTRedPacketSendPresenter", "reqPacketGear code: %d, reason: %s, gear size: %d", new Object[]{Long.valueOf(r5), r7, Integer.valueOf(r.t(r4.gears))});
            if (com.yy.hiyo.proto.r.u(r5) == true) goto L5;
        L7:
            ToastUtils.q(g.b, x0.k(R.string.tips_gift_service_error), 0);
            return;
        L5:
            if (r.f(r4.gears) == true) goto L7;
            c.f(this.g, r4.gears);
        }
    }

    class b extends k<SendPacketRes> {
        final /* synthetic */ c g;

        b(c r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((SendPacketRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.d("FTRedPacketSendPresenter", "reqSendPacket code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            ToastUtils.q(g.b, x0.k(R.string.tips_gift_service_error), 0);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((SendPacketRes) r1, r2, r4);
        }

        public void x(@NonNull SendPacketRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            m.l("FTRedPacketSendPresenter", "reqPacketGear code: %d, reason: %s", new Object[]{Long.valueOf(r5), r7});
            if (com.yy.hiyo.proto.r.u(r5) == true) goto L6;
            c.g(this.g, r4, r5);
            return;
        }
    }

    public c() {
    }

    public static /* synthetic */ void e(c r0) {
        r0.p();
    }

    static /* synthetic */ void f(c r0, List r1) {
        r0.o(r1);
    }

    static /* synthetic */ void g(c r0, SendPacketRes r1, long r2) {
        r0.i(r1, r2);
    }

    private h h() {
        if (this.d != null) goto L6;
        this.d = new h(this.e);
    L6:
        return this.d;
    }

    private void i(SendPacketRes r7, long r8) {
        String r2 = "";
        if (r8 != Code.CodeNotEnoughDiamonds.getValue()) goto L10;
        l(R.string.short_summary_send_packet_no_balance, R.string.btn_send_packet_no_balance_buy, new com.yy.hiyo.wallet.redpacket.room.presenter.send.b(this));
        d r9 = this.a;
        if (r9 == null) goto L8;
        r2 = r9.c();
    L8:
        com.yy.hiyo.wallet.prop.gift.statis.a.l0(r2);
        return;
    L10:
        if (r8 != Code.CodeInQueue.getValue()) goto L17;
        l(R.string.short_summary_send_packet_queue, R.string.dialog_ok, null);
        d r10 = this.a;
        if (r10 == null) goto L15;
        r2 = r10.c();
    L15:
        com.yy.hiyo.wallet.prop.gift.statis.a.p0(r2);
        return;
    L17:
        if (r8 != Code.CodeRoomLocked.getValue()) goto L21;
        int r11 = R.string.short_summary_send_packet_lock_tips;
    L19:
        l(r11, R.string.dialog_ok, null);
        return;
    L21:
        if (r8 != Code.CodeIsPrivate.getValue()) goto L24;
        r11 = R.string.tips_send_packet_private_channel;
        goto L19
    L24:
        if (r8 != Code.CodeAccountIsFreezed.getValue()) goto L27;
        r11 = R.string.tips_send_packet_fronze;
        goto L19
    L27:
        if (r8 != Code.CodeDailyLimit.getValue()) goto L30;
        ToastUtils.q(g.b, x0.l(R.string.short_tips_packet_diamond_limit, new Object[]{r7.daily_limit_diamonds}), 0);
        return;
    L30:
        if (r8 != Code.CodeQueueLimit.getValue()) goto L37;
        ToastUtils.q(g.b, x0.k(R.string.short_tips_too_many_wait), 0);
        d r12 = this.a;
        if (r12 == null) goto L35;
        r2 = r12.c();
    L35:
        com.yy.hiyo.wallet.prop.gift.statis.a.o0(r2);
        return;
    L37:
        if (r8 != Code.CodeBlackUser.getValue()) goto L39;
        Context r13 = g.b;
        int r14 = R.string.tips_red_pack_risk;
    L40:
        ToastUtils.q(r13, x0.k(r14), 0);
        return;
    L39:
        r13 = g.b;
        r14 = R.string.tips_gift_service_error;
        goto L40
    }

    private void j() {
        if (this.a != null) goto L6;
        m.d("FTRedPacketSendPresenter", "reqPacketGear null", new Object[0]);
        return;
    L6:
        m.l("FTRedPacketSendPresenter", "reqPacketGear", new Object[0]);
        GetSendConfigReq r0 = new GetSendConfigReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).build();
        com.yy.hiyo.proto.r.o().N(this.a.c(), r0, new a(this));
    }

    private void k(int r7) {
        long r0 = System.currentTimeMillis();
        com.yy.hiyo.wallet.base.revenue.redpacket.room.a r2 = this.a.b();
        UserInfoKS r3 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        SendPacketReq r1 = new SendPacketReq.Builder().sequence(Long.valueOf(r0)).diamonds(Integer.valueOf(r7)).sender_nick(r3.nick).sender_avatar(r3.avatar).owner_uid(Long.valueOf(r2.W4())).room_nick(r2.h4()).room_locked(Boolean.valueOf(r2.Ea())).build();
        com.yy.hiyo.proto.r.o().N(this.a.c(), r1, new b(this));
        d r4 = this.a;
        if (r4 != null) goto L5;
        String r5 = "";
    L6:
        com.yy.hiyo.wallet.prop.gift.statis.a.a0(r5, r7);
        return;
    L5:
        r5 = r4.c();
        goto L6
    }

    private void l(int r3, int r4, l0 r5) {
        l r6 = l.c().l(false).r(true).m(x0.k(r4)).p(x0.k(r3)).n(r5).j();
        h().x(r6);
    }

    private void m() {
        d r0 = this.a;
        if (r0 == null) goto L5;
        com.yy.hiyo.wallet.prop.gift.statis.a.F0(r0.c());
    L5:
        com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.a r1 = new com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.a();
        h().x(r1);
    }

    private void o(List<SendGear> r6) {
        m.l("FTRedPacketSendPresenter", "showSendPanel list.size: %d", new Object[]{Integer.valueOf(r.t(r6))});
        d r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        e0 r2 = r1.b().a();
        com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.d r3 = new com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.d(r2.getContext(), this);
        this.b = r3;
        r3.showBlackMask(true);
        this.b.setGearList(r6);
        r2.xc(this.b, false);
        com.yy.hiyo.wallet.prop.gift.statis.a.A0(this.a.c());
    }

    private void p() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("gid", this.a.b().o7());
        r1.putString("gameId", this.a.b().o7());
        String r2 = this.a.c();
        r1.putString("roomId", r2);
        if (TextUtils.isEmpty(r2) == true) goto L7;
        j r3 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r2);
        if (r3 == null) goto L7;
        r1.putInt("plugin_type", r3.R2().yf().mode);
        r1.putBoolean("is_on_seat", r3.T2().W8());
    L7:
        r1.putInt("fromType", 6);
        r1.putInt("recharge_dialog_act_type", 1);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        v.r().v(r0);
        d r4 = this.a;
        if (r4 != null) goto L10;
        String r5 = "";
    L11:
        com.yy.hiyo.wallet.prop.gift.statis.a.k0(r5);
        return;
    L10:
        r5 = r4.c();
        goto L11
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.send.a
    public void a() {
        m();
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void b(Object r1) {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.c(this, r1);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(d r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.send.a
    public void d(SendGear r4) {
        Object[] r0 = new Object[1];
        if (r4 != null) goto L5;
        int r1 = -1;
    L6:
        r0[0] = Integer.valueOf(r1);
        m.l("FTRedPacketSendPresenter", "onSelectedGear diamond: %d", r0);
        this.c = r4;
        return;
    L5:
        r1 = r4.diamonds.intValue();
        goto L6
    }

    public void n() {
        j();
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.a
    public void onClick() {
        m.l("FTRedPacketSendPresenter", "send red packet", new Object[0]);
        this.b = null;
        SendGear r0 = this.c;
        if (r0 == null) goto L6;
        k(r0.diamonds.intValue());
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.a
    public void onClose() {
        m.l("FTRedPacketSendPresenter", "onClose", new Object[0]);
        this.b = null;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void onDestroy() {
        if (this.b != null) goto L5;
    L7:
        h r0 = this.d;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.m() == false) goto L14;
        this.d.a();
        return;
    L14:
        return;
    L5:
        if (this.a.b().a() == null) goto L7;
        this.a.b().a().jc(this.b, false);
        goto L7
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onPause() {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.b(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void t(ViewGroup r1) {
        this.e = r1.getContext();
    }
}
