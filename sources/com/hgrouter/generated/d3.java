package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.ktvtool.audioeffect.KtvAudioEffectService;
import com.yy.hiyo.ktvtool.service.KTVService;

/* JADX INFO: loaded from: classes3.dex */
public class d3 implements com.hgrouter.service.e {

    private static class a {
        static final d3 a = null;

        static {
            a = new d3();
        }
    }

    public d3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.base.service.r0.class.equals(r2) == false) goto L6;
        return (T) new KtvAudioEffectService();
    L6:
        if (com.yy.hiyo.ktvtool.base.service.d.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new KTVService();
    }
}
