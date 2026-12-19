package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.component.publicscreen.PublicScreenScreenService;
import com.yy.hiyo.component.publicscreen.model.SimpleMsgModel;
import com.yy.hiyo.component.publicscreen.reply.ReplyDetailService;

/* JADX INFO: loaded from: classes3.dex */
public class f2 implements com.hgrouter.service.e {

    private static class a {
        static final f2 a = null;

        static {
            a = new f2();
        }
    }

    public f2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.component.publicscreen.reply.b.class.equals(r2) == false) goto L6;
        return (T) new ReplyDetailService();
    L6:
        if (com.yy.hiyo.component.publicscreen.model.a.class.equals(r2) == false) goto L9;
        return (T) new SimpleMsgModel();
    L9:
        if (com.yy.hiyo.channel.cbase.publicscreen.c.class.equals(r2) == true) goto L15;
        return null;
    L15:
        return (T) new PublicScreenScreenService();
    }
}
