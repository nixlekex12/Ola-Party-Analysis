package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.virtualmetabolt.MetaBoltMsgService;
import com.yy.hiyo.virtualmetabolt.MetaBoltService;

/* JADX INFO: loaded from: classes3.dex */
public class p3 implements com.hgrouter.service.e {

    private static class a {
        static final p3 a = null;

        static {
            a = new p3();
        }
    }

    public p3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.virtualmetaboltbase.d.class.equals(r2) == false) goto L6;
        return (T) new MetaBoltMsgService();
    L6:
        if (com.yy.hiyo.virtualmetaboltbase.e.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new MetaBoltService();
    }
}
