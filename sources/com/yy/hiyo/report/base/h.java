package com.yy.hiyo.report.base;

import com.yy.framework.core.u;

/* JADX INFO: loaded from: classes9.dex */
public class h {
    public static final int a = 0;
    public static final int b = 0;
    public static final int c = 0;

    static {
        a = a();
        b = a();
        c = a();
    }

    private static int a() {
        return u.generateID();
    }
}
