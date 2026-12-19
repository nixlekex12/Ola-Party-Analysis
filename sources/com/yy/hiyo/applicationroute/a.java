package com.yy.hiyo.applicationroute;

import android.app.Application;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static com.yy.base.env.i a(Application r1) {
        if (b(r1, new i().P(r1)) == false) goto L7;
        return new i();
    L7:
        if (b(r1, new k().b(r1)) == true) goto L9;
        return null;
    L9:
        return new k();
    }

    private static boolean b(Application r0, String r1) {
        if (p1.m(r1, com.yy.base.env.j.g(r0)) == false) goto L6;
        return true;
    L6:
        return false;
    }
}
