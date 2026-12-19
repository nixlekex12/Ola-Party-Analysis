package com.yy.yylite.commonbase;

import com.yy.base.logger.m;
import com.yy.yylite.commonbase.crash.CrashSdk;
import com.yy.yylite.commonbase.hiido.HiidoStatisInit;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public static boolean a;
    private static InterfaceC2732a b;

    /* JADX INFO: renamed from: com.yy.yylite.commonbase.a$a, reason: collision with other inner class name */
    public interface InterfaceC2732a {
    }

    static {
    }

    public static void a(long r0) {
        a = true;
        if (m.o() == true) goto L6;
        m.o();
        return;
    }

    public static void b(long r1) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        CrashSdk.INSTANCE.onLogin(r1);
        HiidoStatisInit.INSTANCE.onLogin(r1);
    }

    public static void c() {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        CrashSdk.INSTANCE.onLogout();
        HiidoStatisInit.INSTANCE.onLogout();
    }

    public static void d(long r0, String r2) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        CrashSdk.INSTANCE.onUpdateAccount(r0);
        HiidoStatisInit.INSTANCE.onLogin(r0);
    }

    public static void e(InterfaceC2732a r0) {
        b = r0;
    }
}
