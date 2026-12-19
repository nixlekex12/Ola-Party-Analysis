package com.huawei.secure.android.common.ssl.util;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static Context a;

    public c() {
    }

    public static Context a() {
        return a;
    }

    public static void a(Context r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (a != null) goto L8;
        a = r1.getApplicationContext();
        return;
    }
}
