package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.hgrouter.navigate.hagowindow.HagoWindowHandler;
import com.yy.hiyo.wallet.ad.test.AdTestWindow;
import com.yy.hiyo.wallet.ad.ui.LcAdWindow;

/* JADX INFO: loaded from: classes3.dex */
public class n1 {
    public static void a() {
        com.hgrouter.navigate.common.f r0 = HgRouter.f().t();
        r0.j("/wallet/ad/lc", new HagoWindowHandler(LcAdWindow.class), new com.hgrouter.navigate.core.g[0]);
        r0.j("/ad/test", new HagoWindowHandler(AdTestWindow.class), new com.hgrouter.navigate.core.g[0]);
    }
}
