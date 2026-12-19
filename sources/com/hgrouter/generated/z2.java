package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.plugins.party3d.anchoract.Party3dAnchorActService;

/* JADX INFO: loaded from: classes3.dex */
public class z2 implements com.hgrouter.service.e {

    private static class a {
        static final z2 a = null;

        static {
            a = new z2();
        }
    }

    public z2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (anchoract.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new Party3dAnchorActService();
    }
}
