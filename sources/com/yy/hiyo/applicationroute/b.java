package com.yy.hiyo.applicationroute;

import android.app.Application;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static String a(Application r0) {
        return com.yy.base.env.h.c(r0);
    }

    public static boolean b(Application r1) {
        if (p1.n(a(r1), "com.live.party") == false) goto L6;
        return true;
    L6:
        return false;
    }
}
