package com.yy.im.utils;

import com.yy.base.env.l;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private static boolean a;

    static {
        a = !"android.intent.action.MAIN".equals(l.s0);
    }

    public static boolean a() {
        return a;
    }

    public static void b(boolean r0) {
        a = r0;
    }
}
