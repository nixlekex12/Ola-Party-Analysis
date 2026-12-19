package com.yy.hiidostatis.message.sender;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.hiidostatis.inner.util.j;
import com.yy.hiidostatis.inner.util.l;
import com.yy.hiidostatis.message.g;
import com.yy.hiidostatis.message.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class e implements k, Runnable, com.yy.hiidostatis.message.e.a {
    private g a;
    private com.yy.hiidostatis.message.e b;
    private List<com.yy.hiidostatis.message.d> c;
    private volatile boolean d;
    private volatile int f;
    private volatile AtomicInteger g;
    private volatile int h;
    private AtomicInteger i;
    private AtomicInteger j;
    private com.yy.hiidostatis.provider.b k;
    private j l;
    private int m;

    class a extends j {
        final /* synthetic */ e f;

        a(e r1) {
            this.f = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f.execute();
        }
    }

    public e(g r3, com.yy.hiidostatis.message.e r4, List<com.yy.hiidostatis.message.d> r5) {
        this.c = new ArrayList();
        this.f = 0;
        this.g = new AtomicInteger();
        this.h = 40960;
        this.i = new AtomicInteger(0);
        this.j = new AtomicInteger();
        this.m = 0;
        this.a = r3;
        this.b = r4;
        if (r5 == null) goto L5;
        this.c.addAll(r5);
    L5:
        r4.b(this);
    }

    private void b(long r7) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f == 2) goto L6;
    L7:
        this.f = 2;     // Catch: Throwable -> L10
        this.d = false;     // Catch: Throwable -> L10
        this.m = com.yy.hiidostatis.message.utils.c.a();     // Catch: Throwable -> L10
        l.d().b(this, r7);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L6:
        if ((com.yy.hiidostatis.message.utils.c.a() - this.m) <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L8;
        goto L7
    }

    @Override // com.yy.hiidostatis.message.e.a
    public void a(int r8, com.yy.hiidostatis.message.bean.a r9, String r10) {
        int r11 = this.i.decrementAndGet();
        if (r8 != 0) goto L14;
        com.yy.hiidostatis.inner.util.log.c.m(this, "Send Success:%s", new Object[]{r9.d()});
        com.yy.hiidostatis.message.log.a.w(r9.d());
        this.a.c(r9.c());
        this.g.set(this.g.get() / 2);
        if (r11 >= 5) goto L7;
        execute();
    L7:
        int r12 = this.j.incrementAndGet();
        if (r9.f() == true) goto L12;
        if (r12 <= 3) goto L12;
        this.j.set(0);
        this.h = Math.min(this.h + 10240, 40960);
        com.yy.hiidostatis.inner.util.log.c.m(this, "change limit size:%d add", new Object[]{Integer.valueOf(this.h)});
        return;
    L12:
        if (r12 <= 9) goto L24;
        this.j.set(0);
        this.h = Math.min(this.h + 10240, 40960);
        com.yy.hiidostatis.inner.util.log.c.m(this, "change limit size:%d add", new Object[]{Integer.valueOf(this.h)});
        return;
    L24:
        return;
    L14:
        com.yy.hiidostatis.message.log.a.n(r9.d());
        com.yy.hiidostatis.inner.util.log.c.m(this, "Send Error:%s", new Object[]{r9.d()});
        this.a.a(r9.c());
        int r13 = this.g.incrementAndGet();
        if (r13 <= 3) goto L18;
        b(Math.min(((long) r13) * 1000, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
    L18:
        if (r9.f() == false) goto L20;
        return;
    L20:
        if (this.j.decrementAndGet() >= (-3)) goto L27;
        this.j.set(0);
        this.h = Math.max(this.h - 10240, 0);
        com.yy.hiidostatis.inner.util.log.c.m(this, "change limit size:%d reduce", new Object[]{Integer.valueOf(this.h)});
        return;
    }

    public void c(com.yy.hiidostatis.provider.b r9) {
        if (this.k == null) goto L5;
        return;
    L5:
        this.k = r9;
        this.l = new a(this);
        long r0 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        if (r9.j() <= 0) goto L8;
        r0 = ((long) Math.max(r9.j(), 5)) * 1000;
    L8:
        long r6 = r0;
        l.d().f().c(this.l, r6, r6);
    }

    @Override // com.yy.hiidostatis.message.k
    public void execute() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f != 0) goto L6;
    L7:
        this.f = 1;     // Catch: Throwable -> L10
        this.m = com.yy.hiidostatis.message.utils.c.a();     // Catch: Throwable -> L10
        l.d().a(this);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L6:
        if ((com.yy.hiidostatis.message.utils.c.a() - this.m) <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L8;
        goto L7
    }

    @Override // java.lang.Runnable
    public void run() {
    L60:
        e = move-exception;
        e.printStackTrace();
        monitor-enter(this);
    L69:
        th = move-exception;
        throw th;
    L64:
        if (this.f != 1) goto L66;
        this.f = 0;     // Catch: Throwable -> L69
    L66:
        this.d = false;     // Catch: Throwable -> L69
        return;
    L4:
        if (this.d == false) goto L6;
        return;
    L6:
        monitor-enter(this);     // Catch: Exception -> L60
    L57:
        th = move-exception;
        throw th;     // Catch: Exception -> L60
    L8:
        if (this.d == false) goto L11;
        monitor-exit(this);     // Catch: Throwable -> L57
        return;
    L11:
        this.d = true;     // Catch: Throwable -> L57
        monitor-exit(this);     // Catch: Throwable -> L57
        int r2 = 0;
    L15:
        if (this.d == false) goto L47;
        if (r2 >= 10) goto L47;
        monitor-enter(this);     // Catch: Exception -> L60
        this.f = 1;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        this.m = com.yy.hiidostatis.message.utils.c.a();     // Catch: Exception -> L60
        com.yy.hiidostatis.message.bean.a r3 = this.a.b(this.h);     // Catch: Exception -> L60
        if (r3 == null) goto L23;
        if (this.h <= r3.b().length) goto L35;
        this.d = false;     // Catch: Exception -> L60
    L35:
        Iterator<com.yy.hiidostatis.message.d> r4 = this.c.iterator();     // Catch: Exception -> L60
    L37:
        if (r4.hasNext() == false) goto L40;
        r3 = r4.next().a(r3);     // Catch: Exception -> L60
        if (r3 != null) goto L37;
    L40:
        if (r3 == null) goto L15;
        r2 = this.i.incrementAndGet();     // Catch: Exception -> L60
        this.b.a(r3);     // Catch: Exception -> L60
        goto L15
    L23:
        monitor-enter(this);     // Catch: Exception -> L60
    L29:
        th = move-exception;
        throw th;     // Catch: Exception -> L60
    L25:
        if (this.f == 2) goto L27;
        this.f = 0;     // Catch: Throwable -> L29
    L27:
        monitor-exit(this);     // Catch: Throwable -> L29
    L44:
        th = move-exception;
        throw th;     // Catch: Exception -> L60
    L47:
        monitor-enter(this);     // Catch: Exception -> L60
    L54:
        th = move-exception;
        throw th;     // Catch: Exception -> L60
    L49:
        if (this.f != 1) goto L51;
        this.f = 0;     // Catch: Throwable -> L54
    L51:
        this.d = false;     // Catch: Throwable -> L54
        monitor-exit(this);     // Catch: Throwable -> L54
    }
}
