package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.creator.RoomCreateService;
import com.yy.hiyo.channel.creator.sceneselect.Party3DSceneSelectService;

/* JADX INFO: loaded from: classes3.dex */
public class y1 implements com.hgrouter.service.e {

    private static class a {
        static final y1 a = null;

        static {
            a = new y1();
        }
    }

    public y1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.creator.service.c.class.equals(r2) == false) goto L6;
        return (T) new RoomCreateService();
    L6:
        if (com.yy.hiyo.channel.creator.service.b.class.equals(r2) == false) goto L9;
        return (T) new Party3DSceneSelectService();
    L9:
        if (com.yy.hiyo.channel.creator.service.a.class.equals(r2) == true) goto L15;
        return null;
    L15:
        return (T) new com.yy.hiyo.channel.creator.seat.a();
    }
}
