package com.yy.hiyo.game.framework.engine;

import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class h {
    private static final int h = 0;
    private boolean a;
    private long b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;

    static {
        h = "2018-11-29 10:36:54.532 21955-22019/com.yy.hiyo D/[GLThread 5128, hc = 189377395, XXXXXXXXXX]:".getBytes().length;
    }

    public h() {
    }

    public synchronized void a(int r11, String r12) {
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.base.g.f == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (p1.G(r12) == false) goto L25;
        int r13 = r12.getBytes().length;     // Catch: Throwable -> L27
        if (2 != r11) goto L12;
        this.b += (long) r13;     // Catch: Throwable -> L27
    L20:
        long r14 = this.g + ((long) h);     // Catch: Throwable -> L27
        this.g = r14;     // Catch: Throwable -> L27
        long r5 = ((((this.b + this.c) + this.d) + this.e) + this.f) + r14;     // Catch: Throwable -> L27
        if (r5 < 2097152) goto L25;
        if (this.a == true) goto L25;
        ToastUtils.q(com.yy.base.g.b, "current log size is too big", 0);     // Catch: Throwable -> L27
        this.a = true;     // Catch: Throwable -> L27
        m.d("LogSizeHelper", "game log size too big !!!total:%d ,v:%d, d:%d, i:%d, w:%d, e:%d ,pre:%d", new Object[]{Long.valueOf(r5), Long.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g)});     // Catch: Throwable -> L27
        goto L25
    L12:
        if (3 != r11) goto L14;
        this.c += (long) r13;     // Catch: Throwable -> L27
        goto L20
    L14:
        if (4 != r11) goto L16;
        this.d += (long) r13;     // Catch: Throwable -> L27
        goto L20
    L16:
        if (5 != r11) goto L18;
        this.e += (long) r13;     // Catch: Throwable -> L27
        goto L20
    L18:
        if (6 != r11) goto L20;
        this.f += (long) r13;     // Catch: Throwable -> L27
    L25:
        monitor-exit(this);
    }

    public synchronized void b() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.base.g.f == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        m.d("LogSizeHelper", "current game log total size:%d, v:%d, d:%d, i:%d, w:%d, e:%d ,pre:%d", new Object[]{Long.valueOf(((((this.b + this.c) + this.d) + this.e) + this.f) + this.g), Long.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g)});     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public synchronized void c() {
        monitor-enter(this);
        this.a = false;     // Catch: Throwable -> L7
        this.b = 0;     // Catch: Throwable -> L7
        this.c = 0;     // Catch: Throwable -> L7
        this.d = 0;     // Catch: Throwable -> L7
        this.e = 0;     // Catch: Throwable -> L7
        this.f = 0;     // Catch: Throwable -> L7
        this.g = 0;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
