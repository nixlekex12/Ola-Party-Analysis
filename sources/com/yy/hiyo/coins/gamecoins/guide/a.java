package com.yy.hiyo.coins.gamecoins.guide;

import android.os.Message;
import com.yy.base.featurelog.d;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.coins.base.c;
import com.yy.hiyo.coins.base.e;

/* JADX INFO: loaded from: classes5.dex */
public class a extends k {
    private CoinsNewGuideWindow a;

    public a(m r1) {
        super(r1);
    }

    private void tO() {
        CoinsNewGuideWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        this.a = null;
        d.b("FTGameCoins", "CoinsNewGuideController closeCoinsNewGuidePanel", new Object[0]);
        y r1 = y.a(com.yy.appbase.notify.a.p);
        z.i().l(r1);
        return;
    }

    private void uO() {
        c.h();
        CoinsNewGuideWindow r0 = this.a;
        if (r0 != null) goto L5;
        r0 = new CoinsNewGuideWindow(getEnvironment().getContext(), this);
        this.a = r0;
    L5:
        this.mWindowMgr.r(r0, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        super.handleMessage(r2);
        int r3 = r2.what;
        if (r3 != e.a) goto L6;
        uO();
        return;
    L6:
        if (r3 != e.b) goto L10;
        tO();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        if ((r1 instanceof CoinsNewGuideWindow) == false) goto L6;
        this.a = null;
        return;
    }
}
