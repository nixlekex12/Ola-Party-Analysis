package com.yy.hiyo.pk.video.report;

import com.yy.appbase.account.b;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final StatisContent a() {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "pk");
        r0.f("ifield", 1);
        return r0;
    }

    private final int b(long r4) {
        if (r4 != b.n()) goto L5;
        return 1;
    L5:
        return 2;
    }

    @NotNull
    public final StatisContent c(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        StatisContent r0 = a();
        r0.f("ifieldthree", a.b(r7.k()));
        r0.g("sfield", r7.g());
        r0.h("sfieldtwo", r7.f());
        r0.g("sfieldthree", r7.k());
        r0.h("sfieldfour", r7.e());
        if (r7.i() <= 0) goto L5;
        r0.g("sfieldfive", System.currentTimeMillis() - r7.i());
    L5:
        return r0;
    }

    public final void d(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "info");
        StatisContent r6 = c(r3);
        r6.f("ifieldtwo", 2);
        StringBuilder r0 = new StringBuilder();
        r0.append(r4);
        r0.append('*');
        r0.append(r5);
        r6.h("ifieldfour", r0.toString());
        i.M(r6);
    }

    public final void e(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        StatisContent r4 = c(r3);
        r4.f("ifieldtwo", 1);
        i.M(r4);
    }
}
