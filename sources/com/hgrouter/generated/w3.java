package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.relation.findfriend.v2.FindFriendService;
import com.yy.hiyo.relation.friend.FriendService;
import com.yy.hiyo.relation.potential.HighPotentialService;
import com.yy.hiyo.relation.symbol.FriendSymbolService;

/* JADX INFO: loaded from: classes3.dex */
public class w3 implements com.hgrouter.service.e {

    private static class a {
        static final w3 a = null;

        static {
            a = new w3();
        }
    }

    public w3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.relation.findfriend.v2.c.class.equals(r2) == false) goto L6;
        return (T) new FindFriendService();
    L6:
        if (com.yy.hiyo.relation.base.potential.a.class.equals(r2) == false) goto L9;
        return (T) new HighPotentialService();
    L9:
        if (com.yy.hiyo.relation.base.friend.a.class.equals(r2) == false) goto L12;
        return (T) new FriendService();
    L12:
        if (com.yy.hiyo.relation.base.symbol.c.class.equals(r2) == true) goto L19;
        return null;
    L19:
        return (T) new FriendSymbolService();
    }
}
