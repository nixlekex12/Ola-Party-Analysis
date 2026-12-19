package com.yy.appbase.util;

import com.yy.base.utils.d1;
import com.yy.hiidostatis.api.StatisContent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    private static ArrayList<String> a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;

        a(String r1, int r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("FunctionReporter", "statFunctionWorked:%s,%d", new Object[]{this.a, Integer.valueOf(this.b)});
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("sfield", this.a);
            r0.f("ifield", this.b);
            long r1 = this.c;
            if (r1 <= 0) goto L5;
            r0.g("ifieldtwo", r1);
        L5:
            r0.h("perftype", "FunctionWorkReport");
            com.yy.yylite.commonbase.hiido.i.M(r0);
        }
    }

    public static synchronized void a(String r2) {
        monitor-enter(i.class);
        b(r2, 1);     // Catch: Throwable -> L8
        monitor-exit(i.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized void b(String r3, int r4) {
        monitor-enter(i.class);
        c(r3, r4, 0);     // Catch: Throwable -> L8
        monitor-exit(i.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized void c(String r6, int r7, long r8) {
        monitor-enter(i.class);
    L27:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L8;
        a = new ArrayList(20);     // Catch: Throwable -> L27
    L8:
        if (a.contains(r6) == false) goto L18;
        if (r7 > 10) goto L14;
        if (r7 > 1) goto L13;
    L15:
        monitor-exit(i.class);
        return;
    L13:
        if (com.yy.base.utils.g.e() == false) goto L15;
    L14:
        com.yy.base.logger.m.l("FunctionReporter", "statFunctionWorked:%s,%d,%d", new Object[]{r6, Integer.valueOf(r7), Integer.valueOf((int) r8)});     // Catch: Throwable -> L27
        goto L15
    L18:
        if (d1.l("functionworkreport", 1) == 1) goto L21;
        monitor-exit(i.class);
        return;
    L21:
        a.add(r6);     // Catch: Throwable -> L27
        a r1 = new a(r6, r7, r8);     // Catch: Throwable -> L27
        if (com.yy.base.g.o == false) goto L24;
        r1.run();     // Catch: Throwable -> L27
    L25:
        monitor-exit(i.class);
        return;
    L24:
        com.yy.base.taskexecutor.u.r(r1, 5000);     // Catch: Throwable -> L27
        goto L25
    }
}
