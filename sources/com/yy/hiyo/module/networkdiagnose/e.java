package com.yy.hiyo.module.networkdiagnose;

import android.os.Message;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.WsConnectUtils;
import com.yy.base.utils.network.g;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.module.networkdiagnose.view.CheckNetworkWindow;

/* JADX INFO: loaded from: classes8.dex */
public class e extends k {
    public e(m r1) {
        super(r1);
    }

    public static /* synthetic */ void tO(CheckNetworkWindow r0) {
        yO(r0);
    }

    public static /* synthetic */ void uO(CheckNetworkWindow r0, a.C2122a r1) {
        xO(r0, r1);
    }

    public static /* synthetic */ void vO(CheckNetworkWindow r0, CheckNetworkType r1, int r2, BaseTestResult r3) {
        wO(r0, r1, r2, r3);
    }

    private static /* synthetic */ void wO(CheckNetworkWindow r0, CheckNetworkType r1, int r2, BaseTestResult r3) {
        r0.xc(r2);
    }

    private static /* synthetic */ void xO(CheckNetworkWindow r0, a.C2122a r1) {
        r0.Ac(r1);
    }

    private static /* synthetic */ void yO(final CheckNetworkWindow r2) {
        a r0 = new a();
        final a.C2122a r1 = r0.a(r0.c(new c(r2)));
        u.W(new d(r2, r1));
    }

    private void zO() {
        final CheckNetworkWindow r0 = new CheckNetworkWindow(getActivity(), this, "CheckNetworkWindow", this.mWindowMgr);
        this.mWindowMgr.r(r0, false);
        u.q(new b(r0));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        super.handleMessage(r2);
        if (com.yy.framework.core.d.MSG_ENTER_NETWORK_DIAGNOSE != r2.what) goto L6;
        zO();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a == com.yy.framework.core.e.i) goto L5;
        return;
    L5:
        if (g.N(com.yy.base.g.b) == true) goto L9;
        WsConnectUtils.b(false);
        z.i().l(y.a(com.yy.appbase.notify.a.x));
        return;
    }
}
