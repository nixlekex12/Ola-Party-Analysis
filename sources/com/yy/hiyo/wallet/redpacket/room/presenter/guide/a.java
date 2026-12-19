package com.yy.hiyo.wallet.redpacket.room.presenter.guide;

import android.view.ViewGroup;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import com.yy.hiyo.wallet.redpacket.room.presenter.b;
import com.yy.hiyo.wallet.redpacket.room.presenter.c;

/* JADX INFO: loaded from: classes9.dex */
public class a implements c {
    private d a;

    public a() {
    }

    public boolean a() {
        return !d1.g("key_red_packet_new_guide_show", false);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void b(Object r1) {
        b.c(this, r1);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(d r1) {
        this.a = r1;
    }

    public boolean d(com.yy.hiyo.wallet.redpacket.room.presenter.a r6) {
        if (a() == true) goto L5;
        return false;
    L5:
        d1.u("key_red_packet_new_guide_show", true);
        e0 r0 = this.a.b().a();
        com.yy.hiyo.wallet.redpacket.room.presenter.guide.ui.a r3 = new com.yy.hiyo.wallet.redpacket.room.presenter.guide.ui.a(r0.getContext(), r6);
        r3.showBlackMask(true);
        r0.xc(r3, false);
        return true;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onDestroy() {
        b.a(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onPause() {
        b.b(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void t(ViewGroup r1) {
        b.d(this, r1);
    }
}
