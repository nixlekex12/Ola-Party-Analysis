package org.chromium.net;

import android.net.TrafficStats;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class y {
    private static final Method a = null;
    private static final Method b = null;

    static {
        a = TrafficStats.class.getMethod("setThreadStatsUid", new Class[]{Integer.TYPE});     // Catch: SecurityException -> L4 Throwable -> L6
        b = TrafficStats.class.getMethod("clearThreadStatsUid", new Class[0]);     // Catch: SecurityException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get TrafficStats methods", e);
    }

    public static void a() {
        b.invoke(null, new Object[0]);     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L8
        return;
    L8:
        e = move-exception;
        throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", e);
    L5:
        e = move-exception;
        throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", e);
    }

    public static void b(int r5) {
        a.invoke(null, new Object[]{Integer.valueOf(r5)});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L8
        return;
    L8:
        e = move-exception;
        throw new RuntimeException("TrafficStats.setThreadStatsUid failed", e);
    L5:
        e = move-exception;
        throw new RuntimeException("TrafficStats.setThreadStatsUid failed", e);
    }
}
