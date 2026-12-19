package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.plugins.radio.lunmic.service.LoopMicService;
import com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.VideoAnchorService;

/* JADX INFO: loaded from: classes3.dex */
public class b2 implements com.hgrouter.service.e {

    private static class a {
        static final b2 a = null;

        static {
            a = new b2();
        }
    }

    public b2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class.equals(r2) == false) goto L6;
        return (T) new LoopMicService();
    L6:
        if (com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new VideoAnchorService();
    }
}
