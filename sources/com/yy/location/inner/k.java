package com.yy.location.inner;

import com.yy.hiidostatis.api.StatisContent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    @NotNull
    public static final k a = null;

    static {
        a = new k();
    }

    private k() {
    }

    public static /* synthetic */ void b(k r0, int r1, boolean r2, long r3, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r3 = -1;
    L5:
        r0.a(r1, r2, r3);
    }

    public final void a(int r4, boolean r5, long r6) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", r4);
        if (r5 == false) goto L5;
        int r7 = 1;
    L6:
        r0.f("ifieldtwo", r7);
        r0.g("ifieldthree", r6);
        r0.h("perftype", "location_service_pref");
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L5:
        r7 = 2;
        goto L6
    }
}
