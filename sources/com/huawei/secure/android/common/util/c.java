package com.huawei.secure.android.common.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static Handler a;

    static {
        a = new Handler(Looper.getMainLooper());
    }

    public c() {
    }

    public static void a(Runnable r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        a.post(r1);
    }
}
