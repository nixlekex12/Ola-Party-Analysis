package com.hgrouter.generated;

import com.duowan.hiyo.soloshow.SoloShowService;
import com.duowan.hiyo.soloshow.data.SoloDataService;
import com.duowan.hiyo.soloshow.entershow.EnterShowService;
import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class s1 implements com.hgrouter.service.e {

    private static class a {
        static final s1 a = null;

        static {
            a = new s1();
        }
    }

    public s1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.duowan.hiyo.soloshow.base.e.class.equals(r2) == false) goto L6;
        return (T) new SoloShowService();
    L6:
        if (com.duowan.hiyo.soloshow.data.a.class.equals(r2) == false) goto L9;
        return (T) new SoloDataService();
    L9:
        if (com.duowan.hiyo.soloshow.entershow.a.class.equals(r2) == true) goto L15;
        return null;
    L15:
        return (T) new EnterShowService();
    }
}
