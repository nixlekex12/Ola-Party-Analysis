package com.yy.appbase.constant;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.appbase.constant.a$a, reason: collision with other inner class name */
    class RunnableC0741a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        RunnableC0741a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = this.a;
            if (r0 != null) goto L5;
        L7:
            String r4 = this.b;
            if (r4 != null) goto L10;
        L12:
            StatisContent r1 = new StatisContent();
            r1.h("act", "hagoperf");
            r1.f("ifield", 1);
            r1.h("sfield", r0);
            r1.h("sfieldtwo", String.valueOf(com.yy.appbase.account.b.n()));
            r1.h("sfieldthree", r4);
            r1.h("perftype", "crashprotect");
            i.M(r1);
            return;
        L10:
            if (r4.length() <= 200) goto L12;
            r4 = r4.substring(0, 199);
            goto L12
        L5:
            if (r0.length() <= 200) goto L7;
            r0 = r0.substring(0, 199);
            goto L7
        }
    }

    public static void a(Throwable r0, String r1, String r2) {
        if (r0 != null) goto L4;
        return;
    L4:
        u.r(new RunnableC0741a(r1, r2), 1000);
    }

    public static void b(int r5, boolean r6, int r7, String r8, int r9, String r10, String r11) {
        if (r11 != null) goto L5;
        r11 = "";
    L5:
        if (r5 == 1) goto L11;
        if (r6 == true) goto L21;
    L31:
        e = move-exception;
        m.e("LoginRequestStatHelper", e);
        return;
    L8:
        if (p1.G(r8) == false) goto L21;
        if (g.O(com.yy.base.g.b) == true) goto L11;
    L21:
        if (r5 == 3) goto L23;
        if (r5 == 1) goto L23;
        return;
    L23:
        if (r5 != 3) goto L25;
        String r12 = "hylogin/refreshtoken";
    L26:
        long r13 = r9;
        if (r6 == false) goto L29;
        r11 = "0";
    L29:
        i.K(r12, r13, r11);     // Catch: Exception -> L31
        return;
    L25:
        r12 = "hylogin/request";
    L11:
        int r2 = 0;
        if (p1.G(r8) == true) goto L14;
    L16:
        StatisContent r1 = new StatisContent();     // Catch: Exception -> L31
        r1.h("act", "hagoperf");     // Catch: Exception -> L31
        r1.f("ifield", r5);     // Catch: Exception -> L31
        if (r6 == false) goto L19;
        r2 = 1;
    L19:
        r1.f("ifieldtwo", r2);     // Catch: Exception -> L31
        r1.f("ifieldthree", r7);     // Catch: Exception -> L31
        r1.f("ifieldfour", g.G(com.yy.base.g.b));     // Catch: Exception -> L31
        r1.f("ifieldfive", r9);     // Catch: Exception -> L31
        r1.h("sfield", com.yy.base.guid.a.a().a());     // Catch: Exception -> L31
        r1.h("sfieldtwo", r8);     // Catch: Exception -> L31
        r1.h("sfieldthree", r10);     // Catch: Exception -> L31
        r1.h("perftype", "loginrequest");     // Catch: Exception -> L31
        i.M(r1);     // Catch: Exception -> L31
        goto L21
    L14:
        if (r8.length() <= 300) goto L16;
        r8 = r8.substring(0, 300);     // Catch: Exception -> L31
        goto L16
    }

    public static void c(int r3, boolean r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", r3);
        r0.f("ifieldtwo", 1);
        if (r4 == false) goto L5;
        String r5 = "uloginrequest";
    L6:
        r0.h("perftype", r5);
        i.M(r0);
        return;
    L5:
        r5 = "loginrequest";
        goto L6
    }
}
