package com.xiaomi.push;

import android.util.Pair;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class bb {
    private static Vector<Pair<String, Long>> a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ConcurrentHashMap<String, Long> f182a;

    static {
        a = new Vector();
        f182a = new ConcurrentHashMap();
    }

    public static String a() {
        StringBuilder r0 = new StringBuilder();
        Vector<Pair<String, Long>> r1 = a;
        monitor-enter(r1);
        int r2 = 0;
    L18:
    L15:
        th = move-exception;
        throw th;
    L6:
        if (r2 >= a.size()) goto L11;
        Pair<String, Long> r3 = a.elementAt(r2);     // Catch: Throwable -> L15
        r0.append((String) r3.first);     // Catch: Throwable -> L15
        r0.append(":");     // Catch: Throwable -> L15
        r0.append(r3.second);     // Catch: Throwable -> L15
        if (r2 >= (a.size() - 1)) goto L10;
        r0.append(";");     // Catch: Throwable -> L15
    L10:
        r2 = r2 + 1;     // Catch: Throwable -> L15
        goto L18
    L11:
        a.clear();     // Catch: Throwable -> L15
        monitor-exit(r1);     // Catch: Throwable -> L15
        return r0.toString();
    }
}
