package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.translate.TranslateService;

/* JADX INFO: loaded from: classes3.dex */
public class g3 implements com.hgrouter.service.e {

    private static class a {
        static final g3 a = null;

        static {
            a = new g3();
        }
    }

    public g3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.translate.base.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new TranslateService();
    }
}
