package com.yy.hiyo.im.session.localpush;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.utils.r;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static int a(String r2) {
        if (r.e(r2) == true) goto L20;
        int r0 = ((i0) ServiceManagerProxy.d().U(i0.class)).py(r2);
        if (r0 != com.yy.appbase.yyuri.a.r) goto L9;
        return 5;
    L9:
        if (r0 != com.yy.appbase.yyuri.a.g0) goto L13;
        return 4;
    L13:
        if (r0 != com.yy.appbase.yyuri.a.o) goto L15;
        return 15;
    L15:
        if (r2.startsWith("http") == false) goto L17;
        return 15;
    L17:
        if (r2.startsWith("HTTP") == false) goto L24;
        return 15;
    L24:
        return 99;
    L20:
        return 99;
    }
}
