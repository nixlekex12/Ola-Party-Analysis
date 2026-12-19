package com.yy.hiyo.wallet.redpacket.room.presenter.result;

import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import com.yy.hiyo.wallet.redpacket.room.presenter.c;
import com.yy.hiyo.wallet.redpacket.room.presenter.e;
import com.yy.hiyo.wallet.redpacket.room.presenter.result.ui.b;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.redpacket.PacketInfo;
import net.ihago.money.api.redpacket.WinnerInfo;

/* JADX INFO: loaded from: classes9.dex */
public class a implements c, b {
    private d a;
    e b;
    com.yy.hiyo.wallet.base.revenue.redpacket.room.a c;

    public a() {
    }

    private boolean d(List<WinnerInfo> r5, long r6) {
        if (r.f(r5) == false) goto L5;
        return false;
    L5:
        Iterator<WinnerInfo> r7 = r5.iterator();
    L7:
        if (r7.hasNext() == false) goto L12;
        if (r7.next().uid.longValue() != r6) goto L7;
        return true;
    L12:
        return false;
    }

    private void f(e r9, com.yy.hiyo.wallet.redpacket.room.presenter.result.ui.d r10) {
        if (r9 != null) goto L5;
    L19:
        m.d("FTRedPacketResultPresenter", "updatePanelView data is null", new Object[0]);
        return;
    L5:
        if (r9.d() == null) goto L19;
        if (r9.b() == null) goto L19;
        this.b = r9;
        List<WinnerInfo> r2 = r9.d();
        PacketInfo r3 = r9.b();
        boolean r4 = d(r9.d(), com.yy.appbase.account.b.n());
        m.l("FTRedPacketResultPresenter", "updatePanelView isWinner: %b, senderUid: %d", new Object[]{Boolean.valueOf(r4), r3.sender});
        if (r4 == false) goto L13;
        r10.Y(0, r9);
    L17:
        r10.b0(r2);
        return;
    L13:
        if (r3.sender.longValue() != com.yy.appbase.account.b.n()) goto L15;
        int r0 = 10;
    L16:
        r10.Y(r0, r9);
        goto L17
    L15:
        r0 = 11;
        goto L16
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.result.ui.b
    public void a() {
        if (this.c == null) goto L6;
        com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.a r0 = new com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.a(this.b.b().id, this.b.c().share_pic_url, this.b.c().im_pic_url);
        this.c.z8(r0);
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void b(Object r1) {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.c(this, r1);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(d r1) {
        this.a = r1;
        this.c = r1.b();
    }

    public boolean e(e r7) {
        Object[] r1 = new Object[1];
        if (r7 != null) goto L5;
        String r2 = "";
    L6:
        r1[0] = r2;
        m.l("FTRedPacketResultPresenter", "showPacketResult packetId: %s", r1);
        e0 r3 = this.a.b().a();
        com.yy.hiyo.wallet.redpacket.room.presenter.result.ui.d r4 = new com.yy.hiyo.wallet.redpacket.room.presenter.result.ui.d(r3.getContext(), this, this.a.c());
        r4.showBlackMask(true);
        f(r7, r4);
        r3.xc(r4, false);
        return true;
    L5:
        r2 = r7.a();
        goto L6
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onDestroy() {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.a(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onPause() {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.b(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void t(ViewGroup r1) {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.d(this, r1);
    }
}
