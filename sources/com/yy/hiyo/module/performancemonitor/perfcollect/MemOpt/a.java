package com.yy.hiyo.module.performancemonitor.perfcollect.MemOpt;

import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.newab.d;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.yylite.commonbase.crash.CrashSdk;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static void a() {
        i r0 = d.L.getTest();
        if (r0 == null) goto L20;
        if (r0.isValid() == false) goto L20;
        if (com.yy.appbase.abtest.newab.a.g.equals(r0) == false) goto L11;
        d1.w("hometabrecycle", 3);
        CrashSdk r1 = CrashSdk.INSTANCE;
        String r2 = "C";
    L9:
        r1.addExtend("homeTabRecycle", r2);
        return;
    L11:
        if (com.yy.appbase.abtest.newab.a.f.equals(r0) == false) goto L14;
        d1.w("hometabrecycle", 2);
        r1 = CrashSdk.INSTANCE;
        r2 = "B";
        goto L9
    L14:
        if (com.yy.appbase.abtest.newab.a.d.equals(r0) == false) goto L17;
        d1.w("hometabrecycle", 1);
        r1 = CrashSdk.INSTANCE;
        r2 = "A";
        goto L9
    L17:
        if (com.yy.appbase.abtest.newab.a.h.equals(r0) == false) goto L24;
        d1.w("hometabrecycle", 0);
        r1 = CrashSdk.INSTANCE;
        r2 = "D";
        goto L9
    L24:
        return;
    L20:
        if (g.e() == false) goto L25;
        d1.w("hometabrecycle", 2);
        return;
    }

    public static void b() {
        a();
    }

    public static void c() {
        d1.t("window_invisible_opt");
        if (g.e() == true) goto L5;
    L7:
        RecycleImageView.m(false, null);
        return;
    L5:
        if (d1.l("memopt_windowimage_type", 2) != 0) goto L7;
        RecycleImageView.m(true, new com.yy.hiyo.module.performancemonitor.perfcollect.window.a(false, true));
    }

    public static void d() {
        c();
    }
}
