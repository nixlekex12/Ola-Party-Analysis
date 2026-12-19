package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class v2 implements com.hgrouter.service.e {

    private static class a {
        static final v2 a = null;

        static {
            a = new v2();
        }
    }

    public v2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.videoeffect.venus.a.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.videoeffect.t();
    L6:
        if (com.yy.hiyo.videoeffect.orangefilter.a.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new com.yy.hiyo.videoeffect.m();
    }
}
