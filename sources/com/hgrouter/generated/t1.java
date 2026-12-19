package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.cbase.roomfollow.RoomFollowService;

/* JADX INFO: loaded from: classes3.dex */
public class t1 implements com.hgrouter.service.e {

    private static class a {
        static final t1 a = null;

        static {
            a = new t1();
        }
    }

    public t1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.follow.room.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new RoomFollowService();
    }
}
