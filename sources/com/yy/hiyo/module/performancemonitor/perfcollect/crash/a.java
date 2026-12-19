package com.yy.hiyo.module.performancemonitor.perfcollect.crash;

import com.yy.base.env.l;
import com.yy.base.memoryrecycle.views.h;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.crash.a$a, reason: collision with other inner class name */
    class C2132a implements h.a {
        C2132a() {
        }

        @Override // com.yy.base.memoryrecycle.views.h.a
        public void a(Exception r4) {
            i.I("svgaimageviewrbe/", 0, "1");
        }

        @Override // com.yy.base.memoryrecycle.views.h.a
        public void b(Exception r4) {
            i.I("imageviewrbe/", 0, "1");
        }

        @Override // com.yy.base.memoryrecycle.views.h.a
        public void c(Throwable r4) {
            i.I("YYEditTextFocusChange/exception", 0, "1");
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        b(String r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.N(com.yy.base.g.b) == true) goto L5;
            return;
        L5:
            if (p1.G(this.a) == false) goto L12;
            i.I("hygamecrash/" + this.a, 0, "0");
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("sfield", com.yy.base.guid.a.a().a());
            r0.h("sfieldtwo", this.a);
            r0.h("sfieldthree", l.v());
            if (p1.G(this.b) == false) goto L9;
            String r8 = this.b;
        L10:
            r0.h("sfieldfour", r8);
            r0.h("perftype", "gamecrash");
            i.M(r0);
            d1.t("gameincrash");
            goto L12
        L9:
            r8 = "";
        L12:
            if (p1.G(this.c) == false) goto L16;
            i.I("channelcrash", 0, "0");
            StatisContent r5 = new StatisContent();
            r5.h("act", "hagoperf");
            r5.h("sfieldtwo", this.c);
            r5.h("perftype", "channelcrash");
            i.M(r5);
            d1.t("roomincrash");
            return;
        }
    }

    public static void a() {
        h.b(new C2132a());
    }

    public static void b() {
        String r0 = d1.o("gameincrash");
        String r1 = d1.o("gameversionincrash");
        String r2 = d1.o("roomincrash");
        if (p1.G(r0) == false) goto L5;
    L6:
        b r3 = new b(r0, r1, r2);
        if (l.I() == false) goto L9;
        long r4 = 5000;
    L10:
        u.r(r3, r4);
        return;
    L9:
        r4 = 3000;
        goto L10
    L5:
        if (p1.G(r2) == true) goto L6;
    }
}
