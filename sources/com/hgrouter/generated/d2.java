package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.mediaservice.StreamingService;
import com.yy.voice.bgpermission.BackgroundPermissionImp;
import com.yy.voice.debug.MediaRoomDebugInfoService;

/* JADX INFO: loaded from: classes3.dex */
public class d2 implements com.hgrouter.service.e {

    private static class a {
        static final d2 a = null;

        static {
            a = new d2();
        }
    }

    public d2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.voice.base.channelvoice.a.class.equals(r2) == false) goto L6;
        return (T) new com.yy.voice.yyvoicemanager.a();
    L6:
        if (com.yy.mediaservice.x.class.equals(r2) == false) goto L9;
        return (T) new com.yy.mediaservice.f0();
    L9:
        if (com.yy.mediaservice.d0.class.equals(r2) == false) goto L12;
        return (T) new StreamingService();
    L12:
        if (com.yy.voice.debug.a.class.equals(r2) == false) goto L15;
        return (T) new MediaRoomDebugInfoService();
    L15:
        if (com.yy.hiyo.voice.base.offlinevoice.f.class.equals(r2) == false) goto L18;
        return (T) new com.yy.voice.officialvoice.b();
    L18:
        if (com.yy.hiyo.voice.base.bgpermission.b.class.equals(r2) == true) goto L27;
        return null;
    L27:
        return (T) new BackgroundPermissionImp();
    }
}
