package com.yy.hiyo.mixmodule.oss.stat;

import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    public static void a(int r3, String r4, int r5, String r6, long r7, long r9, String r11, long r12, int r14, boolean r15) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", r3);
        r0.h("sfield", r4);
        r0.f("ifieldtwo", r14);
        if (r14 != 1) goto L5;
        r0.f("ifieldthree", r5);
    L5:
        r0.g("ifieldfour", r7);
        r0.g("ifieldfive", r9);
        if (r3 == 0) goto L10;
        if (r6 != null) goto L9;
        r6 = "";
    L9:
        r0.h("sfieldtwo", r6);
    L10:
        r0.h("sfieldthree", r12 + "");
        if (r15 == false) goto L13;
        String r8 = "1";
    L14:
        r0.h("sfieldfour", r8);
        r0.h("sfieldfive", r11);
        r0.h("perftype", "selectphoto_upload");
        i.M(r0);
        return;
    L13:
        r8 = "0";
        goto L14
    }
}
