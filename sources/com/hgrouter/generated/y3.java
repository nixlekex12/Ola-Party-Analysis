package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.newchannellist.internal.InnerDeepLinkService;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.EventTabService;

/* JADX INFO: loaded from: classes3.dex */
public class y3 implements com.hgrouter.service.e {

    private static class a {
        static final y3 a = null;

        static {
            a = new y3();
        }
    }

    public y3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.newchannellist.internal.a.class.equals(r2) == false) goto L6;
        return (T) new InnerDeepLinkService();
    L6:
        if (com.yy.hiyo.newchannellist.v5.a.class.equals(r2) == false) goto L9;
        return (T) new com.yy.hiyo.newchannellist.v5.b();
    L9:
        if (com.yy.hiyo.newchannellist.v5.listui.eventtab.k.class.equals(r2) == true) goto L15;
        return null;
    L15:
        return (T) new EventTabService();
    }
}
