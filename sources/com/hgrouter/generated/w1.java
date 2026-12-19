package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.plugins.radio.service.FansClubServiceImpl;

/* JADX INFO: loaded from: classes3.dex */
public class w1 implements com.hgrouter.service.e {

    private static class a {
        static final w1 a = null;

        static {
            a = new w1();
        }
    }

    public w1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.service.radio.a.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.channel.plugins.radio.service.i();
    L6:
        if (com.yy.hiyo.channel.base.u.class.equals(r2) == false) goto L9;
        return (T) new com.yy.hiyo.channel.plugins.radio.service.k();
    L9:
        if (com.yy.hiyo.channel.anchorfansclub.b.class.equals(r2) == true) goto L15;
        return null;
    L15:
        return (T) new FansClubServiceImpl();
    }
}
