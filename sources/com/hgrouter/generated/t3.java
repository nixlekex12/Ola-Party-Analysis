package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.appbase.screen.ScreenBroadcastService;

/* JADX INFO: loaded from: classes3.dex */
public class t3 implements com.hgrouter.service.e {

    private static class a {
        static final t3 a = null;

        static {
            a = new t3();
        }
    }

    public t3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.appbase.service.audioplay.g.class.equals(r2) == false) goto L6;
        return (T) new com.yy.appbase.service.audioplay.e();
    L6:
        if (com.yy.appbase.screen.a.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new ScreenBroadcastService();
    }
}
