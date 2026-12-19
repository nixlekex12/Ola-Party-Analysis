package com.yy.hiyo;

import android.app.Application;
import android.content.Context;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.framework.service.h;
import com.yy.hiyo.app.u;
import com.yy.hiyo.applicationroute.i;

/* JADX INFO: loaded from: classes5.dex */
class c {
    public static void a(Context r0) {
    }

    public static void b(Application r10) {
        long r1 = -1;
        if (g.e() == false) goto L5;
        long r3 = System.currentTimeMillis();
    L6:
        d1.s(r10);
        l.F();
        if (g.e() == false) goto L9;
        long r5 = System.currentTimeMillis();
    L10:
        i.v(r10);
        if (g.e() == false) goto L13;
        r1 = System.currentTimeMillis();
    L13:
        i.u(r10);
        if (g.e() == false) goto L16;
        m.l("HagoPartySdkInit", "SettingFlags init end :%s!", new Object[]{String.valueOf(r5 - r3)});
        m.l("HagoPartySdkInit", "Application beforeAppCreate end :%s!", new Object[]{String.valueOf(r1 - r3)});
        m.l("HagoPartySdkInit", "Application afterAppCreate end :%s!", new Object[]{String.valueOf(System.currentTimeMillis() - r3)});
    L16:
        h r11 = u.c(r10);
        if (g.e() == false) goto L19;
        m.l("HagoPartySdkInit", "initEnv end :%s!", new Object[]{String.valueOf(System.currentTimeMillis() - r3)});
    L19:
        new com.yy.hiyo.app.startup.b().a();
        if (g.e() == false) goto L22;
        m.l("HagoPartySdkInit", "InitUtils end :%s!", new Object[]{String.valueOf(System.currentTimeMillis() - r3)});
    L22:
        new com.yy.hiyo.app.startup.a(r11).a();
        if (g.e() == false) goto L25;
        m.l("HagoPartySdkInit", "end:%s!", new Object[]{String.valueOf(System.currentTimeMillis() - r3)});
        return;
    L25:
        m.l("HagoPartySdkInit", "end!", new Object[0]);
        return;
    L9:
        r5 = -1;
        goto L10
    L5:
        r3 = -1;
        goto L6
    }
}
