package com.yy.hiyo.gamelist.home.statistics;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;

/* JADX INFO: loaded from: classes8.dex */
public class j {

    class a implements com.yy.location.c {

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.statistics.j$a$a, reason: collision with other inner class name */
        class RunnableC1923a implements Runnable {
            final /* synthetic */ com.yy.location.e a;
            final /* synthetic */ com.yy.location.e b;
            final /* synthetic */ a c;

            RunnableC1923a(a r1, com.yy.location.e r2, com.yy.location.e r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                j.a(this.a, this.b);
            }
        }

        a() {
        }

        @Override // com.yy.location.c
        public void a(com.yy.location.e r2, com.yy.location.e r3) {
            u.q(new RunnableC1923a(this, r2, r3));
        }
    }

    static /* synthetic */ void a(com.yy.location.e r0, com.yy.location.e r1) {
        b(r0, r1);
    }

    private static void b(com.yy.location.e r14, com.yy.location.e r15) {
        if (r14 == null) goto L11;
        if (r15 == null) goto L12;
        double r4 = (r14.h() - r15.h()) / 3600000.0d;
        if (r4 != 0.0d) goto L7;
        return;
    L7:
        double r2 = e(r14.f(), r14.e(), r15.f(), r15.e());
        double r0 = r2 / r4;
        if (r0 <= 1000.0d) goto L13;
        m.l("LocationStatics", "checkAndReport speed: %s", new Object[]{Double.valueOf(r0)});
        i(r14, r15, r2, r4);
        return;
    L13:
        return;
    L12:
        return;
    }

    private static String c(com.yy.location.e r3) {
        if (r3 != null) goto L6;
        return "";
    L6:
        return p1.p("%s_%s_%s", new Object[]{r3.b(), r3.g(), r3.a()});
    }

    private static String d(com.yy.location.e r2) {
        if (r2 != null) goto L6;
        return "";
    L6:
        return com.yy.base.utils.m.b(r2.h(), "yyyy-MM-dd HH:mm:ss");
    }

    private static double e(double r2, double r4, double r6, double r8) {
        double r5 = h(r4);
        double r9 = h(r8);
        return Math.round(((Math.round(((Math.asin(Math.sqrt(Math.pow(Math.sin((r5 - r9) / 2.0d), 2.0d) + ((Math.cos(r5) * Math.cos(r9)) * Math.pow(Math.sin((h(r2) - h(r6)) / 2.0d), 2.0d)))) * 2.0d) * 6378.137d) * 10000.0d) / 10000.0d) * 1000.0d) / 100.0d) / 10.0d;
    }

    private static String f(com.yy.location.e r4) {
        if (r4 != null) goto L6;
        return "";
    L6:
        return p1.p("%s_%s", new Object[]{Double.valueOf(r4.f()), Double.valueOf(r4.e())});
    }

    public static void g() {
        com.yy.location.d.j(new a());
    }

    private static double h(double r2) {
        return (r2 * 3.141592653589793d) / 180.0d;
    }

    private static void i(com.yy.location.e r4, com.yy.location.e r5, double r6, double r8) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "abnormal_location");
        r0.h("sfield", c(r4) + "/" + c(r5));
        r0.h("sfieldtwo", f(r4) + "/" + f(r5));
        r0.h("sfieldthree", d(r4) + "/" + d(r5));
        r0.e("sfieldfour", r6);
        r0.e("sfieldfive", r8);
        r0.g("ifield", com.yy.appbase.account.b.n());
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }
}
