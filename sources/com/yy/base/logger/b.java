package com.yy.base.logger;

import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b {
    public static j a(c r1, int r2, Object r3, String r4, Object... r5) {
        j r0 = new j();
        r0.k(r2);
        r0.n(r1.tag(r3));
        r0.j(r4);
        r0.i(r5);
        r0.p();
        if (r2 != com.yy.hago.xlog.i.e) goto L5;
        r0.o(null);
    L5:
        return r0;
    }

    public static String b(c r1, Object r2) {
        if (r2 != null) goto L5;
        String r3 = "";
    L9:
        if (com.yy.base.a.d == false) goto L11;
        return r3;
    L11:
        String r4 = c();
        if (TextUtils.isEmpty(r4) == false) goto L15;
        return r3;
    L15:
        return r4 + r3;
    L5:
        if ((r2 instanceof String) == false) goto L7;
        r3 = (String) r2;
        goto L9
    L7:
        r3 = r2.getClass().getSimpleName();
        goto L9
    }

    public static String c() {
        boolean r4 = true;
        if (com.yy.base.g.d == true) goto L5;
        Thread r0 = Thread.currentThread();
        String r5 = r0.getName();
        String[] r6 = r5.split("#", 2);
        if (r6.length <= 1) goto L14;
        r5 = r6[1];
    L14:
        StringBuilder r7 = new StringBuilder();
        r7.append("[");
        r7.append(r5);
    L15:
        r7.append("-");
        r7.append(r0.getId());
        r7.append("]");
        return r7.toString();
    L5:
        if (Looper.myLooper() == Looper.getMainLooper()) goto L8;
        r4 = false;
    L8:
        if (r4 == false) goto L10;
        return "[MainThread]";
    L10:
        r0 = Thread.currentThread();
        r7 = new StringBuilder();
        r7.append("[");
        r7.append(r0.getName());
        goto L15
    }
}
