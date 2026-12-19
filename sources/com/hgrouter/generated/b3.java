package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.user.interest.InterestLabelService;
import com.yy.hiyo.user.profile.sevice.ProfileService;

/* JADX INFO: loaded from: classes3.dex */
public class b3 implements com.hgrouter.service.e {

    private static class a {
        static final b3 a = null;

        static {
            a = new b3();
        }
    }

    public b3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.user.interest.a.class.equals(r2) == false) goto L6;
        return (T) new InterestLabelService();
    L6:
        if (com.yy.hiyo.user.base.service.a.class.equals(r2) == false) goto L9;
        return (T) new ProfileService();
    L9:
        if (com.yy.hiyo.user.base.photo.c.class.equals(r2) == false) goto L12;
        return (T) new com.yy.hiyo.user.profile.soloshow.o();
    L12:
        if (com.yy.hiyo.user.base.freeze.a.class.equals(r2) == true) goto L19;
        return null;
    L19:
        return (T) new com.yy.hiyo.user.freeze.a();
    }
}
