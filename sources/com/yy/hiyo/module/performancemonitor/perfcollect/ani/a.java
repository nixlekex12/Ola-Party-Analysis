package com.yy.hiyo.module.performancemonitor.perfcollect.ani;

import com.yy.appbase.unifyconfig.config.opt.ani.AniOptConfigItem;
import com.yy.appbase.util.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.ani.a$a, reason: collision with other inner class name */
    class C2125a implements com.yy.base.imageloader.b.a {
        C2125a() {
        }

        @Override // com.yy.base.imageloader.b.a
        public void a() {
            i.a("GifAutoPause");
        }

        @Override // com.yy.base.imageloader.b.a
        public boolean b() {
            AniOptConfigItem r0 = com.yy.appbase.unifyconfig.config.opt.ani.a.b("gif");
            if (r0 != null) goto L5;
            return true;
        L5:
            if (r0.totalSwitch == true) goto L10;
            return false;
        L10:
            return true;
        }
    }

    public static void a() {
        com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga.a.j();
        b.h();
        d.f();
        com.yy.base.imageloader.b.g(new C2125a());
    }

    public static void b() {
        b.k();
        com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga.a.m();
        d.h();
    }
}
