package com.tencent.component.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class k {
    private static Thread a;
    private static Handler b;
    private static final WeakHashMap<Looper, Object> c = null;

    static {
        a = Looper.getMainLooper().getThread();
        b = new Handler(Looper.getMainLooper());
        c = new WeakHashMap();
    }

    public static boolean a() {
        if (a != Thread.currentThread()) goto L5;
        return true;
    L5:
        return false;
    }

    public static void b(Runnable r1) {
        b.post(r1);
    }

    public static void c(Runnable r1) {
        if (a() == false) goto L5;
        r1.run();
        return;
    L5:
        b(r1);
    }
}
