package com.yy.hiyo.wallet.redpacket.room.presenter.foreshow;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import com.yy.hiyo.wallet.redpacket.room.presenter.c;
import com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.ui.ForeShowView;
import net.ihago.money.api.redpacket.PacketInfo;
import net.ihago.money.api.redpacket.RainNotify;

/* JADX INFO: loaded from: classes9.dex */
public class b implements c, ForeShowView.e {
    ForeShowView a;
    private RainNotify b;
    private InterfaceC2550b c;
    private boolean d;
    private long e;
    private Runnable f;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.a(this.a) != null) goto L5;
            return;
        L5:
            if (b.e(this.a) == null) goto L9;
            m.l("FTRedPacketForeshowPresenter", "over time packetId: %s", new Object[]{b.a(this.a).packet_info.id});
            b.e(this.a).a(b.a(this.a).packet_info);
            b.d(this.a, null);
            b.f(this.a, 0);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b$b, reason: collision with other inner class name */
    public interface InterfaceC2550b {
        void a(PacketInfo r1);

        void b(RainNotify r1);
    }

    public b() {
        this.f = new a(this);
    }

    static /* synthetic */ RainNotify a(b r0) {
        return r0.b;
    }

    static /* synthetic */ RainNotify d(b r0, RainNotify r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ InterfaceC2550b e(b r0) {
        return r0.c;
    }

    static /* synthetic */ long f(b r0, long r1) {
        r0.e = r1;
        return r1;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.ui.ForeShowView.e
    public void U() {
        InterfaceC2550b r0 = this.c;
        if (r0 == null) goto L5;
        r0.b(this.b);
    L5:
        this.b = null;
        this.e = 0;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void b(Object r12) {
        if ((r12 instanceof RainNotify) == false) goto L9;
        RainNotify r13 = (RainNotify) r12;
        this.b = r13;
        if (this.d == false) goto L7;
        m.l("FTRedPacketForeshowPresenter", "onReceiveBro mNotify resume packetId: %s, overtime: %d", new Object[]{r13.packet_info.id, Long.valueOf(this.e)});
        j(this.b);
        return;
    L7:
        long r5 = r13.rain_second.intValue();
        long r7 = 1000 * r5;
        u.X(this.f, r7);
        long r9 = System.currentTimeMillis() + r7;
        this.e = r9;
        m.l("FTRedPacketForeshowPresenter", "onReceiveBro mNotify un resume packetId: %s, overtime: %d, remainTime: %d", new Object[]{this.b.packet_info.id, Long.valueOf(r9), Long.valueOf(r5)});
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(d r1) {
    }

    public void g(RainNotify r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.packet_info == null) goto L9;
        this.a.wc();
        ForeShowView r0 = this.a;
        PacketInfo r4 = r3.packet_info;
        r0.Ac(r4.sender_avatar, r4.sender_nick);
        return;
    }

    void h(ViewGroup r3) {
        if (this.a != null) goto L6;
        this.a = new ForeShowView(r3.getContext());
    L6:
        if (this.a.getParent() == null) goto L8;
        ((ViewGroup) this.a.getParent()).removeView(this.a);
    L8:
        this.a.setCountdownFinishCallback(new com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.a(this));
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(14);
        r3.addView(this.a, r0);
    }

    public void i(InterfaceC2550b r1) {
        this.c = r1;
    }

    public void j(RainNotify r2) {
        u.Z(this.f);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.packet_info == null) goto L10;
        g(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void onDestroy() {
        u.Z(this.f);
        this.c = null;
        ForeShowView r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) this.a.getParent()).removeView(this.a);
    L7:
        this.a.destroy();
        this.a = null;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void onPause() {
        this.d = false;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void t(ViewGroup r5) {
        this.d = true;
        h(r5);
        Object[] r6 = new Object[3];
        RainNotify r1 = this.b;
        if (r1 != null) goto L5;
        String r2 = "";
    L6:
        r6[0] = r2;
        r6[1] = Long.valueOf(this.e);
        r6[2] = Long.valueOf(System.currentTimeMillis());
        m.l("FTRedPacketForeshowPresenter", "onStart packetId: %s, overtime: %d, current: %d", r6);
        if (this.b != null) goto L9;
        return;
    L9:
        if (this.e <= System.currentTimeMillis()) goto L13;
        j(this.b);
        return;
    L13:
        return;
    L5:
        r2 = r1.packet_info.id;
        goto L6
    }
}
