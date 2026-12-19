package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.module.recommend.service.DiscoverChannelService;

/* JADX INFO: loaded from: classes3.dex */
public class k3 implements com.hgrouter.service.e {

    private static class a {
        static final k3 a = null;

        static {
            a = new k3();
        }
    }

    public k3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.module.recommend.base.n.class.equals(r2) == false) goto L6;
        return (T) new DiscoverChannelService();
    L6:
        if (com.yy.hiyo.channel.module.recommend.base.e.class.equals(r2) == false) goto L9;
        return (T) new com.yy.hiyo.channel.module.recommend.service.a();
    L9:
        if (com.yy.hiyo.channel.module.recommend.base.s.class.equals(r2) == false) goto L12;
        return (T) new com.yy.hiyo.channel.module.recommend.service.e();
    L12:
        if (com.yy.hiyo.channel.module.recommend.base.f.class.equals(r2) == true) goto L19;
        return null;
    L19:
        return (T) new com.yy.hiyo.channel.module.recommend.service.b();
    }
}
