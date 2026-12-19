package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.wallet.base.privilege.service.CheckHadService;

/* JADX INFO: loaded from: classes3.dex */
public class o1 implements com.hgrouter.service.e {

    private static class a {
        static final o1 a = null;

        static {
            a = new o1();
        }
    }

    public o1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.wallet.base.p.b.class.equals(r2) == false) goto L6;
        return (T) new CheckHadService();
    L6:
        if (com.yy.hiyo.wallet.base.p.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new com.yy.hiyo.wallet.base.privilege.a();
    }
}
