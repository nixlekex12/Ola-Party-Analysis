package com.yy.hiyo.channel.module.recommend.ola;

import com.yy.framework.core.v;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    public static final void a(int r3) {
        if (r3 != 0) goto L4;
        int r4 = 6;
        String r0 = "7";
    L8:
        v.r().b(com.yy.appbase.a.F, r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "home_search_but_click").p("search_but_source", r0));
        return;
    L4:
        if (r3 == 1) goto L6;
        r4 = 2;
        r0 = "6";
        goto L8
    L6:
        r4 = 7;
        r0 = "8";
        goto L8
    }
}
