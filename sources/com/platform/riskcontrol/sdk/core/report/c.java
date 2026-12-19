package com.platform.riskcontrol.sdk.core.report;

import android.content.Context;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static volatile c a;

    public static final class a {
        public static String a = "";

        static {
        }

        public static void a(Context r0) {
            a = c.a(r0);
        }
    }

    public static final class b {
        public static int a = 50440;

        static {
        }
    }

    static {
    }

    public c() {
    }

    static /* synthetic */ String a(Context r0) {
        return b(r0);
    }

    private static String b(Context r4) {
        return r4.getPackageManager().getApplicationInfo(r4.getPackageName(), TJ.FLAG_FORCESSE3).loadLabel(r4.getPackageManager()) + "";
    L5:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static synchronized c c() {
        monitor-enter(c.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = new c();     // Catch: Throwable -> L10
    L7:
        c r1 = a;     // Catch: Throwable -> L10
        monitor-exit(c.class);
        return r1;
    }

    public String d(String r3) {
        return a.a + "/" + r3;
    }
}
