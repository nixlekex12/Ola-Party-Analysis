package com.yy.hiyo.moduleloader;

import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes8.dex */
public class p {
    public static volatile a a;

    static {
        int r0 = a();
        if (r0 != 0) goto L5;
    L8:
        a r1 = new q();
    L9:
        a = r1;
        return;
    L5:
        if (r0 == 10) goto L8;
        r1 = s.k();
        goto L9
    }

    private static int a() {
        if (d1.q() == true) goto L5;
        return 0;
    L5:
        return d1.l("key_modules_creator_type", 0);
    }

    public static a b() {
        return a;
    }
}
