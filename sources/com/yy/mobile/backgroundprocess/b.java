package com.yy.mobile.backgroundprocess;

import android.app.Application;
import android.content.Context;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.yylite.commonbase.crash.CrashSdk;
import com.yy.yylite.commonbase.hiido.l;
import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static volatile boolean a;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int r7 = d1.l("crash_sdk_anr_check_interval", -1);
            CrashSdk.INSTANCE.init(true, b.a(), l.a(), r7, null);
        }
    }

    static /* synthetic */ long a() {
        return b();
    }

    private static long b() {
        return com.yy.mobile.backgroundprocess.Util.sharedpref.a.d().b("uid", -1);
    }

    static void c(Context r1) {
        if (a == false) goto L5;
        return;
    L5:
        a = true;
        com.yy.mobile.backgroundprocess.a.a(r1);
        com.yy.mobile.backgroundprocess.a.b(r1);
        f(r1);
        d();
        e();
    }

    private static void d() {
        u.q(new a());
    }

    private static void e() {
    }

    private static void f(Context r3) {
        com.yy.mobile.http.u.c().a(r3, "yyhigo" + File.separator + "remoteprocess/http");
    }

    private static boolean g(Application r4, String r5) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (p1.k(":RemoteBackgroundProcess", r5) == false) goto L8;
        return true;
    L8:
        String r6 = r4.getPackageName();
        if (r6 == null) goto L12;
        r6 = r6 + ":RemoteBackgroundProcess";
    L12:
        if (p1.k(r5, r6) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public static void h(Application r0, String r1) {
        if (g(r0, r1) == false) goto L6;
        c(r0);
        return;
    }
}
