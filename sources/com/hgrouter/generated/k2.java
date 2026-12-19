package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.plugins.teamup.TeamUpGameService;

/* JADX INFO: loaded from: classes3.dex */
public class k2 implements com.hgrouter.service.e {

    private static class a {
        static final k2 a = null;

        static {
            a = new k2();
        }
    }

    public k2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.teamup.base.push.a.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.channel.plugins.teamup.push.k();
    L6:
        if (com.yy.hiyo.channel.base.service.m1.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new TeamUpGameService();
    }
}
