package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.search.HomeSearchService;
import com.yy.hiyo.search.NSearchService;
import com.yy.hiyo.search.SearchService;

/* JADX INFO: loaded from: classes3.dex */
public class x3 implements com.hgrouter.service.e {

    private static class a {
        static final x3 a = null;

        static {
            a = new x3();
        }
    }

    public x3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.search.base.c.class.equals(r2) == false) goto L6;
        return (T) new SearchService();
    L6:
        if (com.yy.hiyo.search.base.b.class.equals(r2) == false) goto L9;
        return (T) new NSearchService();
    L9:
        if (com.yy.hiyo.search.base.a.class.equals(r2) == true) goto L15;
        return null;
    L15:
        return (T) new HomeSearchService();
    }
}
