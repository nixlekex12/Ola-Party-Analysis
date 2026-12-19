package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.video.VideoPlayerService;
import com.yy.hiyo.videorecord.VideoRecordService;

/* JADX INFO: loaded from: classes3.dex */
public class u3 implements com.hgrouter.service.e {

    private static class a {
        static final u3 a = null;

        static {
            a = new u3();
        }
    }

    public u3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.videorecord.s.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.videorecord.j0();
    L6:
        if (com.yy.hiyo.videoprocess.b.class.equals(r2) == false) goto L9;
        return (T) new com.yy.hiyo.videoprocess.d();
    L9:
        if (com.yy.hiyo.video.base.a.class.equals(r2) == false) goto L12;
        return (T) new VideoPlayerService();
    L12:
        if (com.yy.hiyo.videorecord.u.class.equals(r2) == false) goto L15;
        return (T) new VideoRecordService();
    L15:
        if (com.yy.hiyo.videorecord.t.class.equals(r2) == true) goto L23;
        return null;
    L23:
        return (T) new com.yy.hiyo.videorecord.a1();
    }
}
