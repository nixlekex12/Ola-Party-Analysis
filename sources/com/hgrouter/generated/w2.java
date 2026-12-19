package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.module.guide.UserGuideService;
import com.yy.hiyo.module.homeplan.UserAgeLevelService;
import com.yy.hiyo.module.socialmedia.SocialMediaService;

/* JADX INFO: loaded from: classes3.dex */
public class w2 implements com.hgrouter.service.e {

    private static class a {
        static final w2 a = null;

        static {
            a = new w2();
        }
    }

    public w2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.appbase.service.i0.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.module.yyuri.a();
    L6:
        if (com.yy.appbase.service.h0.class.equals(r2) == false) goto L9;
        return (T) new com.yy.hiyo.app.web.f();
    L9:
        if (com.yy.appbase.service.d0.class.equals(r2) == false) goto L12;
        return (T) new SocialMediaService();
    L12:
        if (com.yy.appbase.service.f0.class.equals(r2) == false) goto L15;
        return (T) new UserAgeLevelService();
    L15:
        if (com.yy.appbase.service.userguide.a.class.equals(r2) == false) goto L18;
        return (T) new UserGuideService();
    L18:
        if (com.yy.appbase.service.app.a.class.equals(r2) == false) goto L21;
        return (T) new com.yy.hiyo.app.wrapper.b();
    L21:
        if (com.yy.appbase.service.h.class.equals(r2) == true) goto L31;
        return null;
    L31:
        return (T) new com.yy.hiyo.app.serverwrapper.env.a();
    }
}
