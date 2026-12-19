package com.yy.mobile.backgroundprocess;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static Context a;
    private static Context b;

    public static void a(Context r1) {
        if (a == null) goto L5;
        return;
    L5:
        a = r1;
    }

    public static void b(Context r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        b = r0;
    }
}
