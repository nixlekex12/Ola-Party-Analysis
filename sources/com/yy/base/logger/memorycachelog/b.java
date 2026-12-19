package com.yy.base.logger.memorycachelog;

import android.support.v4.media.session.PlaybackStateCompat;
import com.yy.base.g;
import com.yy.base.logger.e;
import com.yy.base.logger.j;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static final long a = 0;
    private static long b;
    private static long c;
    private static j d;
    private static j e;

    static {
        if (g.c() == false) goto L5;
        double r0 = 1.5d;
    L6:
        a = (long) ((r0 * 1024.0d) * 1024.0d);
        b = 0;
        c = 0;
        return;
    L5:
        r0 = 4.0d;
        goto L6
    }

    public b() {
    }

    static void a(j r5) {
        monitor-enter(b.class);
        c++;     // Catch: Throwable -> L15
        if (d != null) goto L7;
        e = null;     // Catch: Throwable -> L15
        d = r5;     // Catch: Throwable -> L15
    L7:
        j r1 = e;     // Catch: Throwable -> L15
        if (r1 != null) goto L11;
        r5 = d;     // Catch: Throwable -> L15
    L10:
        e = r5;     // Catch: Throwable -> L15
        b += e.j;     // Catch: Throwable -> L15
        monitor-exit(b.class);     // Catch: Throwable -> L15
        return;
    L11:
        r1.a = r5;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public static void b(boolean r7) {
        long r0 = b;
        monitor-enter(b.class);
        j r3 = d;     // Catch: Throwable -> L13
        d = null;     // Catch: Throwable -> L13
        e = null;     // Catch: Throwable -> L13
        b = 0;     // Catch: Throwable -> L13
        c = 0;     // Catch: Throwable -> L13
        monitor-exit(b.class);     // Catch: Throwable -> L13
    L6:
        if (r3 == null) goto L12;
        if (r7 == false) goto L10;
        r0 = r0 - r3.j;
        if (r0 <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) goto L10;
    L11:
        j r2 = r3.a;
        r3.a = null;
        r3 = r2;
    L10:
        e.c().e(r3);
        goto L11
    L12:
        return;
    L13:
        th = move-exception;
        throw th;
    }

    static j c() {
        monitor-enter(b.class);
        long r1 = b;     // Catch: Throwable -> L13
        if (r1 < a) goto L9;
        j r3 = d;     // Catch: Throwable -> L13
        if (r3 == null) goto L9;
        b = r1 - r3.j;     // Catch: Throwable -> L13
        c--;     // Catch: Throwable -> L13
        d = r3.a;     // Catch: Throwable -> L13
    L10:
        r3.p();     // Catch: Throwable -> L13
        monitor-exit(b.class);     // Catch: Throwable -> L13
        return r3;
    L9:
        r3 = j.f();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }
}
