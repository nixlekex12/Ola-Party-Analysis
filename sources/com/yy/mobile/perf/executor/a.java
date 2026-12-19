package com.yy.mobile.perf.executor;

import android.os.Process;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static FifoPriorityThreadPoolExecutor a;
    private static Thread b;
    private static int c;
    private static final HashMap<Runnable, Object> d = null;

    static {
        a = new FifoPriorityThreadPoolExecutor(8, FifoPriorityThreadPoolExecutor.UncaughtThrowableStrategy.LOG);
        b = null;
        c = -1;
        d = new HashMap();
    }

    public static int a() {
        if (c != (-1)) goto L6;
        c = Process.myPid();
    L6:
        return c;
    }
}
