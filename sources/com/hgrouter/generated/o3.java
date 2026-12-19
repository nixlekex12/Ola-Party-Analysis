package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.plugins.family.service.FamilyService;

/* JADX INFO: loaded from: classes3.dex */
public class o3 implements com.hgrouter.service.e {

    private static class a {
        static final o3 a = null;

        static {
            a = new o3();
        }
    }

    public o3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.plugins.family.base.n.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new FamilyService();
    }
}
