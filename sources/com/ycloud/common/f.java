package com.ycloud.common;

import com.orangefilter.OrangeFilter;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static boolean a;
    private static AtomicBoolean b;
    private static long c;
    private static b d;

    static /* synthetic */ class a {
    }

    private static final class b implements OrangeFilter.OF_LogListener {
        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // com.orangefilter.OrangeFilter.OF_LogListener
        public void logCallBackFunc(String r3) {
            if (r3 == null) goto L5;
            com.ycloud.toolbox.log.c.l("OFLoader", "[OFSDK]:" + r3);
            return;
        }

        @Override // com.orangefilter.OrangeFilter.OF_LogListener
        public void logCallBackFunc2(String r4, int r5) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r5 != 1) goto L6;
            StringBuilder r6 = new StringBuilder();
        L16:
            r6.append("[OFSDK]:");
            r6.append(r4);
            com.ycloud.toolbox.log.c.l("OFLoader", r6.toString());
            return;
        L6:
            if (r5 != 2) goto L8;
            com.ycloud.toolbox.log.c.v("OFLoader", "[OFSDK]:" + r4);
            return;
        L8:
            if (r5 != 4) goto L10;
            com.ycloud.toolbox.log.c.e("OFLoader", "[OFSDK]:" + r4);
            return;
        L10:
            if (r5 == 8) goto L12;
            r6 = new StringBuilder();
            goto L16
        L12:
            com.ycloud.toolbox.log.c.b("OFLoader", "[OFSDK]:" + r4);
        }
    }

    static {
        b = new AtomicBoolean(false);
        c = 0;
        d = null;
    }

    public f() {
    }

    public static int a(String r5) {
        monitor-enter(f.class);
        if (r5 != null) goto L15;
    L8:
        int r6 = OrangeFilter.createContext();     // Catch: Throwable -> L12
    L9:
        c();     // Catch: Throwable -> L12
        com.ycloud.toolbox.log.c.l("OFLoader", "createOrangeFilterContext context = " + r6 + ", thread id = " + Thread.currentThread().getId());     // Catch: Throwable -> L12
        monitor-exit(f.class);     // Catch: Throwable -> L12
        return r6;
    L12:
        th = move-exception;
        throw th;
    L15:
        if (r5.length() <= 0) goto L8;
        r6 = OrangeFilter.createContextExt(r5);     // Catch: Throwable -> L12
        goto L9
    }

    public static void b(int r5) {
        monitor-enter(f.class);
        if (r5 != (-1)) goto L13;
    L7:
        com.ycloud.toolbox.log.c.l("OFLoader", "destroyOrangeFilterContext context = " + r5 + ", thread id = " + Thread.currentThread().getId());     // Catch: Throwable -> L10
        monitor-exit(f.class);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L13:
        OrangeFilter.destroyContext(r5);     // Catch: Throwable -> L10
        goto L7
    }

    private static void c() {
        if (d != null) goto L6;
        b r0 = new b(null);
        d = r0;
        OrangeFilter.setLogCallback2(r0);
        return;
    }

    public static void d(boolean r4) {
        monitor-enter(f.class);
        a = r4;     // Catch: Throwable -> L7
        com.ycloud.toolbox.log.c.l("OFLoader", "setNeedResumeEffect needResume=" + r4);     // Catch: Throwable -> L7
        monitor-exit(f.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
