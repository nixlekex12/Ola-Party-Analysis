package com.yy.hiyo.home.base.startup;

import com.yy.appbase.unifyconfig.config.BackupHostConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.yylite.commonbase.crash.CrashSdk;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    private static boolean a;
    private static com.yy.base.taskexecutor.j b;

    static {
    }

    public static /* synthetic */ void a() {
        f();
    }

    public static /* synthetic */ void b() {
        e();
    }

    public static void c() {
        if (a == false) goto L5;
        return;
    L5:
        a = true;
        com.yy.hiyo.crashprotect.a.h();
        String r0 = VersionUtils.e();
        String r2 = d1.p("startup_versionname", "");
        if (com.yy.base.utils.g.e() == false) goto L8;
    L11:
        d1.y("startup_versionname", r0);
        d();
        return;
    L8:
        if (p1.n(r0, r2) == false) goto L11;
        if (h.g() == true) goto L11;
    }

    public static void d() {
        if (d1.q() == true) goto L5;
    L7:
        int r7 = d1.l("crash_sdk_anr_check_interval", -1);
        CrashSdk.INSTANCE.init(true, com.yy.appbase.account.b.n(), com.yy.yylite.commonbase.hiido.l.a(), r7, b);
        com.yy.appbase.encrypt.a.b();
        com.yy.base.taskexecutor.j r0 = b;
        if (r0 != null) goto L10;
        u.r(new a(), 500);
        return;
    L10:
        r0.execute(new b());
        return;
    L5:
        if (d1.g("sync_init_crash_protecter", true) == false) goto L7;
        b = u.k();
        goto L7
    }

    private static /* synthetic */ void e() {
        com.yy.hiyo.crashprotect.c.i();
        String r0 = BackupHostConfig.h("Crash");
        if (p1.G(r0) == false) goto L5;
        CrashSdk.INSTANCE.setCrashUrl(r0);
    L5:
        String r1 = BackupHostConfig.h("CrashAnr");
        if (p1.G(r1) == false) goto L8;
        CrashSdk.INSTANCE.setAnrUrl(r1);
    L8:
        String r2 = BackupHostConfig.h("CrashDau");
        if (p1.G(r2) == false) goto L11;
        CrashSdk.INSTANCE.setDauUrl(r2);
    L11:
        String r3 = BackupHostConfig.h("CrashFeedBack");
        if (p1.G(r3) == false) goto L15;
        CrashSdk.INSTANCE.setFeedbackUrl(r3);
        return;
    }

    private static /* synthetic */ void f() {
        com.yy.hiyo.crashprotect.c.i();
        String r0 = BackupHostConfig.h("Crash");
        if (p1.G(r0) == false) goto L5;
        CrashSdk.INSTANCE.setCrashUrl(r0);
    L5:
        String r1 = BackupHostConfig.h("CrashAnr");
        if (p1.G(r1) == false) goto L8;
        CrashSdk.INSTANCE.setAnrUrl(r1);
    L8:
        String r2 = BackupHostConfig.h("CrashDau");
        if (p1.G(r2) == false) goto L11;
        CrashSdk.INSTANCE.setDauUrl(r2);
    L11:
        String r3 = BackupHostConfig.h("CrashFeedBack");
        if (p1.G(r3) == false) goto L15;
        CrashSdk.INSTANCE.setFeedbackUrl(r3);
        return;
    }
}
