package com.yy.hiyo.module.performancemonitor.perfcollect.ImageLoad;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.util.i;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.g;
import com.yy.weight.viewpager.ViewPagerFixed;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.ImageLoad.a$a, reason: collision with other inner class name */
    class C2123a implements com.yy.base.memoryrecycle.drawablerecycle.a.InterfaceC0813a {
        C2123a() {
        }

        @Override // com.yy.base.memoryrecycle.drawablerecycle.a.InterfaceC0813a
        public void a(g r1) {
            i.a("DrawableRecycler");
        }
    }

    class b implements com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga.a.h {
        b() {
        }

        @Override // com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga.a.h
        public View a(ViewGroup r1) {
            return a.a(r1);
        }
    }

    class c implements com.yy.base.imageloader.a.InterfaceC0807a {
        c() {
        }

        @Override // com.yy.base.imageloader.a.InterfaceC0807a
        public View a(ViewGroup r1) {
            return a.a(r1);
        }
    }

    static /* synthetic */ View a(ViewGroup r0) {
        return d(r0);
    }

    public static void b() {
        com.yy.hiyo.module.svga.b.a.b();
    }

    private static boolean c() {
        return false;
    }

    private static View d(ViewGroup r5) {
        if (c() == true) goto L5;
        return r5;
    L5:
        Object r0 = r5.getTag(R.id.yy_view_pager_id);
        if (r0 != null) goto L8;
        return r5;
    L8:
        if ((r0 instanceof Boolean) == true) goto L10;
        return r5;
    L10:
        if ((r5 instanceof ViewPagerFixed) == false) goto L23;
        ViewPagerFixed r1 = (ViewPagerFixed) r5;
        if (r1.getCloseRecoveryBySelectFlag() == false) goto L14;
        return r5;
    L14:
        int r2 = r1.getCurrentItem();
        View r3 = r1.g(r2);
        if (com.yy.base.utils.g.e() == false) goto L17;
        m.l("ImagePerfOpt", "getRecoverView viewPager:%s,curIndex:%d,curPage:%s", new Object[]{r1, Integer.valueOf(r2), r3});
    L17:
        if (r3 != null) goto L20;
        return r5;
    L20:
        return r3;
    L23:
        return r5;
    }

    public static void e() {
        g();
        f();
        com.yy.hiyo.module.svga.b.a.c();
    }

    private static void f() {
        com.yy.base.memoryrecycle.drawablerecycle.a.v(new C2123a());
    }

    private static void g() {
        if (com.yy.base.g.d == false) goto L6;
        com.yy.hiyo.module.performancemonitor.perfcollect.ani.svga.a.v(new b());
        com.yy.base.imageloader.a.d(new c());
        return;
    }
}
