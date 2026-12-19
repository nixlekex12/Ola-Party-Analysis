package com.apm.insight.runtime;

import android.system.Os;
import android.system.OsConstants;

/* JADX INFO: loaded from: classes.dex */
public class q {
    private static long a = -1;

    public static class a {
        private static long a = -1;

        static {
        }

        public static long a() {
            if (q.a() != (-1)) goto L6;
            q.a(1000 / b());
        L6:
            return q.a();
        }

        public static long a(long r5) {
            long r0 = a;
            if (r0 <= 0) goto L5;
            return r0;
        L5:
            long r1 = Os.sysconf(OsConstants._SC_CLK_TCK);
            if (r1 <= 0) goto L8;
            r5 = r1;
        L8:
            a = r5;
            return r5;
        }

        private static long a(String r7, long r8) {
            int r9 = Class.forName("libcore.io.OsConstants").getField(r7).getInt(null);     // Catch: Throwable -> L4
            Class<?> r1 = Class.forName("libcore.io.Libcore");     // Catch: Throwable -> L4
            Class<?> r2 = Class.forName("libcore.io.Os");     // Catch: Throwable -> L4
            Object r0 = r1.getField("os").get(null);     // Catch: Throwable -> L4
            return ((Long) r2.getMethod("sysconf", new Class[]{Integer.TYPE}).invoke(r0, new Object[]{Integer.valueOf(r9)})).longValue();
        L4:
            return r8;
        }

        public static long b() {
            return a(100);
        }
    }

    static {
    }

    static /* synthetic */ long a() {
        return a;
    }

    static /* synthetic */ long a(long r0) {
        a = r0;
        return r0;
    }
}
