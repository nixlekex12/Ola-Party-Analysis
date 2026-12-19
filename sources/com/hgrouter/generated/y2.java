package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.newhome.homgdialog.HomeFlowWindowService;
import com.yy.hiyo.newhome.v5.ChannelTabService;

/* JADX INFO: loaded from: classes3.dex */
public class y2 implements com.hgrouter.service.e {

    private static class a {
        static final y2 a = null;

        static {
            a = new y2();
        }
    }

    public y2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.newhome.v5.dialog.c.class.equals(r2) == false) goto L6;
        return (T) new HomeFlowWindowService();
    L6:
        if (com.yy.hiyo.home.base.channeltab.a.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new ChannelTabService();
    }
}
