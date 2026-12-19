package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.WorldFightingService;

/* JADX INFO: loaded from: classes3.dex */
public class n2 implements com.hgrouter.service.e {

    private static class a {
        static final n2 a = null;

        static {
            a = new n2();
        }
    }

    public n2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new WorldFightingService();
    }
}
