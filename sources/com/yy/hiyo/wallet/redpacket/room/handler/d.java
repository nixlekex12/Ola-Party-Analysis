package com.yy.hiyo.wallet.redpacket.room.handler;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.ra;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.prop.handler.HandlerState;
import com.yy.hiyo.wallet.redpacket.room.presenter.grab.GrabPacketState;
import net.ihago.money.api.redpacket.GrabOrigin;
import net.ihago.money.api.redpacket.PacketInfo;
import net.ihago.money.api.redpacket.RainNotify;

/* JADX INFO: loaded from: classes9.dex */
public class d implements com.yy.hiyo.wallet.base.revenue.redpacket.room.b, com.yy.hiyo.wallet.redpacket.room.handler.b, com.yy.hiyo.wallet.base.revenue.redpacket.room.c.InterfaceC2468c, com.yy.hiyo.wallet.redpacket.room.presenter.flow.b {
    private HandlerState a;
    private com.yy.hiyo.wallet.redpacket.room.presenter.d b;
    private final com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d c;
    private com.yy.hiyo.wallet.redpacket.room.handler.a d;
    private g e;
    private com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b.InterfaceC2550b f;

    class a implements com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b.InterfaceC2550b {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b.InterfaceC2550b
        public void a(PacketInfo r3) {
            if (d.i(this.a) != HandlerState.finish) goto L6;
            m.l("FTRedPacketHandler", "onOvertime had destroy", new Object[0]);
            return;
        L6:
            this.a.m(r3, 3);
        }

        @Override // com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b.InterfaceC2550b
        public void b(RainNotify r3) {
            if (d.i(this.a) != HandlerState.finish) goto L6;
            m.l("FTRedPacketHandler", "onCountdownFinish had destroy", new Object[0]);
            return;
        L6:
            com.yy.hiyo.wallet.redpacket.room.presenter.flow.a r0 = (com.yy.hiyo.wallet.redpacket.room.presenter.flow.a) d.j(this.a).a(com.yy.hiyo.wallet.redpacket.room.presenter.flow.a.class);
            if (r0 == null) goto L11;
            if (r3 == null) goto L12;
            r0.i(r3.packet_info);
            return;
        L12:
            return;
        }
    }

    class b implements com.yy.hiyo.wallet.redpacket.room.presenter.a {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.redpacket.room.presenter.a
        public void onClick() {
            m.l("FTRedPacketHandler", "new guide onSend", new Object[0]);
            com.yy.hiyo.wallet.prop.gift.statis.a.Y(this.a.a());
            d.k(this.a);
        }

        @Override // com.yy.hiyo.wallet.redpacket.room.presenter.a
        public void onClose() {
            m.l("FTRedPacketHandler", "new guide onClose", new Object[0]);
        }
    }

    class c implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.redpacket.room.presenter.e> {
        final /* synthetic */ int a;
        final /* synthetic */ d b;

        c(d r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.redpacket.room.presenter.e r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            if (d.i(this.b) != HandlerState.finish) goto L6;
            m.l("FTRedPacketHandler", "Gra had destroy", new Object[0]);
            return;
        L6:
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_gift_service_error), 0);
        }

        public void a(com.yy.hiyo.wallet.redpacket.room.presenter.e r2, Object... r3) {
            if (d.i(this.b) != HandlerState.finish) goto L6;
            m.l("FTRedPacketHandler", "Gra had destroy", new Object[0]);
            return;
        L6:
            ((com.yy.hiyo.wallet.redpacket.room.presenter.result.a) d.j(this.b).a(com.yy.hiyo.wallet.redpacket.room.presenter.result.a.class)).e(r2);
            if (this.a == 3) goto L9;
            return;
        L9:
            if (r2.e() == false) goto L13;
            ((com.yy.hiyo.wallet.redpacket.room.presenter.chat.a) d.j(this.b).a(com.yy.hiyo.wallet.redpacket.room.presenter.chat.a.class)).h(r2.b());
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.handler.d$d, reason: collision with other inner class name */
    class C2545d implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.redpacket.room.presenter.e> {
        final /* synthetic */ com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.e a;
        final /* synthetic */ d b;

        C2545d(d r1, com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.redpacket.room.presenter.e r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            if (d.i(this.b) != HandlerState.finish) goto L6;
            m.l("FTRedPacketHandler", "grabPacket had destroy", new Object[0]);
            return;
        L6:
            ((com.yy.hiyo.wallet.redpacket.room.presenter.flow.a) d.j(this.b).a(com.yy.hiyo.wallet.redpacket.room.presenter.flow.a.class)).e(this.a, r2, r3);
        }

        public void a(com.yy.hiyo.wallet.redpacket.room.presenter.e r2, Object... r3) {
            if (d.i(this.b) != HandlerState.finish) goto L6;
            m.l("FTRedPacketHandler", "grabPacket had destroy", new Object[0]);
            return;
        L6:
            ((com.yy.hiyo.wallet.redpacket.room.presenter.flow.a) d.j(this.b).a(com.yy.hiyo.wallet.redpacket.room.presenter.flow.a.class)).f(r2);
            ((com.yy.hiyo.wallet.redpacket.room.presenter.result.a) d.j(this.b).a(com.yy.hiyo.wallet.redpacket.room.presenter.result.a.class)).e(r2);
        }
    }

    class e implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.redpacket.room.presenter.e> {
        final /* synthetic */ PacketInfo a;
        final /* synthetic */ d b;

        e(d r1, PacketInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.redpacket.room.presenter.e r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(com.yy.hiyo.wallet.redpacket.room.presenter.e r3, Object... r4) {
            if (d.i(this.b) != HandlerState.finish) goto L7;
            m.l("FTRedPacketHandler", "queryPacketResult had destroy", new Object[0]);
            return;
        L7:
            if (com.yy.hiyo.wallet.redpacket.a.a(r3.b()) == false) goto L10;
            ((com.yy.hiyo.wallet.redpacket.room.presenter.chat.a) d.j(this.b).a(com.yy.hiyo.wallet.redpacket.room.presenter.chat.a.class)).k(r3.b());
            return;
        L10:
            if (((com.yy.hiyo.wallet.redpacket.room.presenter.grab.a) d.j(this.b).a(com.yy.hiyo.wallet.redpacket.room.presenter.grab.a.class)).e(this.a.id).a() == GrabPacketState.GrabState.success) goto L14;
            ((com.yy.hiyo.wallet.redpacket.room.presenter.chat.a) d.j(this.b).a(com.yy.hiyo.wallet.redpacket.room.presenter.chat.a.class)).j(r3.b());
            return;
        }
    }

    public d(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d r2, com.yy.hiyo.wallet.redpacket.room.handler.a r3) {
        this.a = HandlerState.none;
        this.f = new a(this);
        this.c = r2;
        this.d = r3;
        q(r2);
        ((com.yy.hiyo.wallet.redpacket.room.presenter.chat.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.chat.a.class)).l(this);
        ((com.yy.hiyo.wallet.redpacket.room.presenter.flow.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.flow.a.class)).g(this);
        ((com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b.class)).i(this.f);
    }

    public static /* synthetic */ void h(d r0) {
        r0.p();
    }

    static /* synthetic */ HandlerState i(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.wallet.redpacket.room.presenter.d j(d r0) {
        return r0.n();
    }

    static /* synthetic */ void k(d r0) {
        r0.r();
    }

    private synchronized com.yy.hiyo.wallet.redpacket.room.presenter.d n() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.wallet.redpacket.room.presenter.d();     // Catch: Throwable -> L9
    L6:
        com.yy.hiyo.wallet.redpacket.room.presenter.d r0 = this.b;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private /* synthetic */ void p() {
        this.b.onDestroy();
    }

    private void q(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d r2) {
        this.a = HandlerState.create;
        n().c(r2);
    }

    private void r() {
        ((com.yy.hiyo.wallet.redpacket.room.presenter.send.c) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.send.c.class)).n();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.b
    public String a() {
        return this.c.c();
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.handler.b
    public void b(Object r2) {
        n().b(r2);
        if (ra.a("red_packet") == true) goto L5;
        return;
    L5:
        if (this.e != null) goto L7;
        this.e = new g(this);
    L7:
        this.e.c(r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.b
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b c(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r3) {
        return ((com.yy.hiyo.wallet.redpacket.room.presenter.entrance.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.entrance.a.class)).h(r3);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.b
    public void d() {
        HandlerState r0 = this.a;
        if (r0 == HandlerState.start) goto L7;
        m.d("FTRedPacketHandler", "showRedPacket mState: %s", new Object[]{r0});
        return;
    L7:
        if (((com.yy.hiyo.wallet.redpacket.room.presenter.guide.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.guide.a.class)).d(new b(this)) == true) goto L9;
        r();
        return;
    L9:
        com.yy.hiyo.wallet.prop.gift.statis.a.Z(a());
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.b
    public void destroy() {
        this.a = HandlerState.finish;
        this.d.a(this);
        if (this.b == null) goto L5;
        u.W(new com.yy.hiyo.wallet.redpacket.room.handler.c(this));
    L5:
        g r0 = this.e;
        if (r0 == null) goto L9;
        r0.b();
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.c.InterfaceC2468c
    public boolean e(String r3) {
        if (((com.yy.hiyo.wallet.redpacket.room.presenter.grab.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.grab.a.class)).e(r3).a() != GrabPacketState.GrabState.success) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.b
    public void f(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r3, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b> r4) {
        ((com.yy.hiyo.wallet.redpacket.room.presenter.entrance.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.entrance.a.class)).i(r3, r4);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.c.InterfaceC2468c
    public void g(com.yy.hiyo.wallet.base.revenue.redpacket.room.c r7) {
        if (r7 != null) goto L6;
        m.d("FTRedPacketHandler", "public chat onClick, msg is null", new Object[0]);
        return;
    L6:
        String r3 = r7.e();
        if (TextUtils.isEmpty(r3) == false) goto L10;
        m.l("FTRedPacketHandler", "public chat onClick packetId is empty", new Object[0]);
        return;
    L10:
        int r8 = r7.f();
        m.l("FTRedPacketHandler", "public chat onClick packetId: %s, type: %s", new Object[]{r3, Integer.valueOf(r8)});
        c r1 = new c(this, r8);
        if (r8 != 3) goto L13;
        ((com.yy.hiyo.wallet.redpacket.room.presenter.grab.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.grab.a.class)).f(r3, GrabOrigin.RoomMsg, r1);
    L14:
        com.yy.hiyo.wallet.prop.gift.statis.a.n0(r8, a());
        return;
    L13:
        ((com.yy.hiyo.wallet.redpacket.room.presenter.grab.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.grab.a.class)).h(r3, r1);
        goto L14
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.b
    public void l(com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.e r4, com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a r5) {
        if (r4 == null) goto L8;
        if (r5 != null) goto L5;
        return;
    L5:
        if ((r5.a() instanceof PacketInfo) == false) goto L10;
        PacketInfo r6 = (PacketInfo) r5.a();
        ((com.yy.hiyo.wallet.redpacket.room.presenter.grab.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.grab.a.class)).f(r6.id, GrabOrigin.PacketRain, new C2545d(this, r4));
        return;
    L10:
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.b
    public void m(PacketInfo r3, int r4) {
        if (r3 != null) goto L6;
        return;
    L6:
        if (r4 != 1) goto L9;
        ((com.yy.hiyo.wallet.redpacket.room.presenter.chat.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.chat.a.class)).h(r3);
        return;
    L9:
        if (r4 != 2) goto L12;
        ((com.yy.hiyo.wallet.redpacket.room.presenter.chat.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.chat.a.class)).j(r3);
        return;
    L12:
        if (r4 != 3) goto L17;
        ((com.yy.hiyo.wallet.redpacket.room.presenter.grab.a) n().a(com.yy.hiyo.wallet.redpacket.room.presenter.grab.a.class)).h(r3.id, new e(this, r3));
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.b
    public void o(@NonNull ViewGroup r2) {
        this.a = HandlerState.start;
        n().t(r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.b
    public void pause() {
        this.a = HandlerState.pause;
        com.yy.hiyo.wallet.redpacket.room.presenter.d r0 = this.b;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }
}
