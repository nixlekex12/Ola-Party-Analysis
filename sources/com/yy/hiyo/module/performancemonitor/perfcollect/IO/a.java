package com.yy.hiyo.module.performancemonitor.perfcollect.IO;

import android.app.Application;
import com.yy.appbase.data.j;
import com.yy.hiyo.module.performancemonitor.perfcollect.global.c;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static void a() {
        com.yy.hiyo.module.performancemonitor.perfcollect.SharedPreferences.a.e();
        j.R(com.yy.appbase.unifyconfig.config.opt.crash.a.g());
    }

    public static void b(Application r0) {
        com.yy.hiyo.module.performancemonitor.perfcollect.SharedPreferences.a.f(r0);
        c.t(r0);
    }

    public static void c() {
        com.yy.hiyo.module.performancemonitor.perfcollect.SharedPreferences.a.g();
    }

    public static void d() {
        com.yy.hiyo.module.performancemonitor.perfcollect.SharedPreferences.a.h();
    }
}
