package com.yy.hiyo.gamelist.home.data.repository;

import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.c1;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.gamelist.home.data.y;
import com.yy.yylite.commonbase.hiido.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @Nullable
    private Runnable a;
    private boolean b;

    public b() {
    }

    public static /* synthetic */ void a(boolean r0, String r1, boolean r2, boolean r3, long r4, int r6) {
        c(r0, r1, r2, r3, r4, r6);
    }

    private static final void c(boolean r5, String r6, boolean r7, boolean r8, long r9, int r11) {
        String r0 = "0";
        if (r5 == false) goto L5;
    L15:
        if (r7 == true) goto L17;
        return;
    L17:
        if (c1.d() == true) goto L21;
        if (c1.c() == true) goto L21;
        return;
    L21:
        if (l.K() == false) goto L27;
        if (r8 == false) goto L24;
        String r10 = "hyhomeserver/2";
    L25:
        if (r5 == true) goto L33;
    L32:
        r0 = String.valueOf(r11);
    L33:
        i.I(r10, r9, r0);
        return;
    L24:
        r10 = "hyhomeserver/new/2";
        goto L25
    L27:
        if (r8 == false) goto L29;
        r10 = "hyhomeserver/1";
    L30:
        if (r5 == false) goto L32;
    L29:
        r10 = "hyhomeserver/new/1";
        goto L30
    L5:
        if (p1.G(r6) == false) goto L15;
        if (g.O(com.yy.base.g.b) == false) goto L15;
        StatisContent r1 = new StatisContent();
        r1.h("act", "hagoperf");
        r1.h("sfield", "datas");
        r1.g("sfieldtwo", com.yy.appbase.account.b.n());
        r1.f("ifield", r5 ? 1 : 0);
        r1.f("ifieldtwo", y.j() ? 1 : 0);
        r1.f("ifieldthree", 1);
        r1.f("ifieldfour", r7 ? 1 : 0);
        if (p1.G(r6) == false) goto L11;
        r1.h("sfieldthree", r6);
    L11:
        if (r8 == false) goto L13;
        String r12 = "1";
    L14:
        r1.h("sfieldfour", r12);
        r1.f("ifieldfive", l.K() ? 1 : 0);
        r1.h("perftype", "home");
        i.M(r1);
        goto L15
    L13:
        r12 = "0";
        goto L14
    }

    public final void b(final boolean r12, @Nullable Exception r13, final boolean r14, @Nullable final String r15, final int r16, final boolean r17, final long r18) {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        return;
    L6:
        if (this.b == false) goto L8;
        return;
    L8:
        this.b = r12;
        Runnable r2 = this.a;
        if (r2 == null) goto L11;
        u.Z(r2);
    L11:
        Runnable r10 = new a(r12, r15, r14, r17, r18, r16);
        this.a = r10;
        u.r(r10, 5000);
    }
}
