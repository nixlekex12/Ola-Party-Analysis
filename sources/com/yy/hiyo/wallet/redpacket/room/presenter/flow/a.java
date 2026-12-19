package com.yy.hiyo.wallet.redpacket.room.presenter.flow;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.e;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.ihago.money.api.redpacket.PacketInfo;
import net.ihago.money.api.redpacket.UserJoinNotify;

/* JADX INFO: loaded from: classes9.dex */
public class a implements com.yy.hiyo.wallet.redpacket.room.presenter.c, c {
    private ViewGroup a;
    private b b;
    private com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.c c;
    private String d;
    private final Queue<PacketInfo> e;

    public a() {
        this.e = new ConcurrentLinkedQueue();
    }

    private void d(PacketInfo r4) {
        Iterator<PacketInfo> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().id.equals(r4.id) == false) goto L4;
        m.l("FTRedPacketFlowPacketPresenter", "addQueue duplication packet in queue, packetId: %s", new Object[]{r4.id});
        return;
    L9:
        this.e.add(r4);
    }

    private void h() {
        m.l("FTRedPacketFlowPacketPresenter", "showNext mPendingBroQueue.size: %d", new Object[]{Integer.valueOf(this.e.size())});
        if (this.e.isEmpty() == false) goto L5;
        return;
    L5:
        if (this.a == null) goto L9;
        j(this.e.poll());
        return;
    }

    private void j(PacketInfo r6) {
        boolean r0 = com.yy.hiyo.wallet.redpacket.a.a(r6);
        Object[] r1 = new Object[2];
        r1[0] = Boolean.valueOf(r0);
        if (r6 != null) goto L5;
        String r2 = "";
    L6:
        r1[1] = r2;
        m.l("FTRedPacketFlowPacketPresenter", "showRedPocketRain hadRemain: %b, packetId: %s", r1);
        if (r6 != null) goto L9;
    L18:
        h();
        return;
    L9:
        if (this.a == null) goto L18;
        if (r0 == false) goto L18;
        if (this.c != null) goto L15;
        this.c = new com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.c(this.a.getContext(), this, this.d);
    L15:
        if (this.c.getParent() != null) goto L17;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        this.a.addView(this.c, r3);
    L17:
        this.c.setVisibility(0);
        this.c.lc(r6.rain_second.intValue());
        this.c.setPacketInfo(r6);
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).d5("red_packet");
        return;
    L5:
        r2 = r6.id;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.c
    public void a(PacketInfo r3) {
        h();
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("red_packet");
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.m(r3, 3);
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void b(Object r4) {
        if ((r4 instanceof UserJoinNotify) == false) goto L6;
        UserJoinNotify r5 = (UserJoinNotify) r4;
        m.l("FTRedPacketFlowPacketPresenter", "onReceiveBro userJoinNotify packetId: %s", new Object[]{r5.rec_packet.id});
        d(r5.rec_packet);
        h();
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(d r1) {
        this.d = r1.c();
    }

    public void e(e r1, int r2, String r3) {
        com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.c r4 = this.c;
        if (r4 == null) goto L6;
        r4.hc(r1);
        return;
    }

    public void f(com.yy.hiyo.wallet.redpacket.room.presenter.e r3) {
        com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.hideView();
    L6:
        if (this.b != null) goto L8;
        return;
    L8:
        if (r3.e() == false) goto L10;
        b r1 = this.b;
        PacketInfo r4 = r3.b();
        int r2 = 1;
    L11:
        r1.m(r4, r2);
        return;
    L10:
        r1 = this.b;
        r4 = r3.b();
        r2 = 2;
        goto L11
    }

    public void g(b r1) {
        this.b = r1;
    }

    public void i(PacketInfo r1) {
        d(r1);
        h();
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.flow.c
    public void l(e r2, com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.a r3) {
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.l(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void onDestroy() {
        com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui.c r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        ViewGroup r1 = this.a;
        if (r1 == null) goto L11;
        r1.removeView(this.c);
        return;
    L11:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("red_packet");
        goto L7
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void onPause() {
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void t(ViewGroup r1) {
        this.a = r1;
        h();
    }
}
