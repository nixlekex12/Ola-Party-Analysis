package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.im.session.ChatSessionService;
import com.yy.hiyo.im.session.service.CheckExpireService;
import com.yy.hiyo.im.session.ui.window.chattab.ChatPageService;

/* JADX INFO: loaded from: classes3.dex */
public class r3 implements com.hgrouter.service.e {

    private static class a {
        static final r3 a = null;

        static {
            a = new r3();
        }
    }

    public r3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.im.session.viewmodel.i.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.im.session.viewmodel.k();
    L6:
        if (com.yy.hiyo.im.session.base.service.a.class.equals(r2) == false) goto L9;
        return (T) new ChatPageService();
    L9:
        if (com.yy.hiyo.im.session.base.a.class.equals(r2) == false) goto L12;
        return (T) new com.yy.hiyo.im.session.d();
    L12:
        if (com.yy.hiyo.im.session.base.b.class.equals(r2) == false) goto L15;
        return (T) new ChatSessionService();
    L15:
        if (com.yy.hiyo.im.session.base.c.class.equals(r2) == true) goto L23;
        return null;
    L23:
        return (T) new CheckExpireService();
    }
}
