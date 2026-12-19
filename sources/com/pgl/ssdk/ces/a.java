package com.pgl.ssdk.ces;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public a() {
    }

    public static native Object meta(int r0, Context r1, Object r2);

    public static Object njss(int r2, Object r3) {
        c r1 = c.g();     // Catch: Throwable -> L7
        if (r1 == null) goto L10;
        return r1.a(r2, r3);
    L10:
        return null;
    L11:
        return null;
    }
}
