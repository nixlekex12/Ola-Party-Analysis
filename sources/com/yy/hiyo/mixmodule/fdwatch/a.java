package com.yy.hiyo.mixmodule.fdwatch;

import com.yy.base.fdutils.j;
import com.yy.base.taskexecutor.u;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static int a;
    private static volatile boolean b;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.fdwatch.a$a, reason: collision with other inner class name */
    class RunnableC2090a implements Runnable {
        RunnableC2090a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a();
        }
    }

    class b implements j.a<Integer> {

        /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.fdwatch.a$b$a, reason: collision with other inner class name */
        class C2091a implements j.a<String> {
            final /* synthetic */ Integer a;
            final /* synthetic */ b b;

            C2091a(b r1, Integer r2) {
                this.b = r1;
                this.a = r2;
            }

            public static /* synthetic */ void a(Integer r0) {
                b(r0);
            }

            private static /* synthetic */ void b(Integer r3) {
                a.c(a.b() + Segment.SHARE_MINIMUM);
                StatisContent r0 = new StatisContent();
                r0.h("act", "hagoperf");
                r0.f("ifield", r3.intValue());
                r0.f("ifieldtwo", j.k());
                r0.h("sfieldtwo", j.s());
                r0.h("perftype", "fdmonitor");
                i.M(r0);
            }

            public void c(String r2) {
                final Integer r3 = this.a;
                u.q(new com.yy.hiyo.mixmodule.fdwatch.b(r3));
            }

            @Override // com.yy.base.fdutils.j.a
            public /* bridge */ /* synthetic */ void onSuccess(String r1) {
                c(r1);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.fdwatch.a$b$b, reason: collision with other inner class name */
        class RunnableC2092b implements Runnable {
            final /* synthetic */ b a;

            RunnableC2092b(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.a();
            }
        }

        b() {
        }

        public void a(Integer r3) {
            if (r3.intValue() <= a.b()) goto L5;
            j.h(new C2091a(this, r3));
        L5:
            RunnableC2092b r4 = new RunnableC2092b(this);
            if (com.yy.base.g.t == false) goto L8;
            long r0 = 8000;
        L9:
            u.r(r4, r0);
            return;
        L8:
            r0 = 15000;
            goto L9
        }

        @Override // com.yy.base.fdutils.j.a
        public /* bridge */ /* synthetic */ void onSuccess(Integer r1) {
            a(r1);
        }
    }

    static {
        com.yy.appbase.extensions.a.b();
        a = 600;
    }

    static /* synthetic */ void a() {
        d();
    }

    static /* synthetic */ int b() {
        return a;
    }

    static /* synthetic */ int c(int r0) {
        a = r0;
        return r0;
    }

    private static void d() {
        if (b == true) goto L5;
        return;
    L5:
        j.i(new b());
    }

    public static void e() {
        if (com.yy.base.g.f == false) goto L5;
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        return;
    L8:
        if (b == false) goto L10;
        return;
    L10:
        b = true;
        u.q(new RunnableC2090a());
    }
}
