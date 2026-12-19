package com.yy.hiyo.module.performancemonitor.perfcollect.network;

import android.os.SystemClock;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private final ArrayList<C2140a> a;

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.network.a$a, reason: collision with other inner class name */
    private static class C2140a {
        public long a;
        public boolean b;
        public String c;
        public String d;

        private C2140a() {
        }

        static /* synthetic */ C2140a a(long r0, String r2, boolean r3, String r4) {
            return b(r0, r2, r3, r4);
        }

        private static C2140a b(long r1, String r3, boolean r4, String r5) {
            C2140a r0 = new C2140a();
            r0.a = r1;
            r0.c = r3;
            r0.b = r4;
            if (p1.G(r5) == false) goto L5;
            r0.d = r5;
        L5:
            return r0;
        }
    }

    public a() {
        this.a = new ArrayList(5);
    }

    private synchronized C2140a d(String r5) {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (p1.E(r5) == false) goto L8;
        monitor-exit(this);
        return null;
    L8:
        Iterator<C2140a> r0 = this.a.iterator();     // Catch: Throwable -> L17
    L10:
        if (r0.hasNext() == false) goto L15;
        C2140a r2 = r0.next();     // Catch: Throwable -> L17
        if (p1.k(r2.c, r5) == false) goto L10;
        monitor-exit(this);
        return r2;
    L15:
        monitor-exit(this);
        return null;
    }

    public void a(String r2, boolean r3, long r4, String r6) {
        this.a.add(C2140a.a(r4, r2, r3, r6));
    }

    public synchronized void b() {
        monitor-enter(this);
        this.a.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void c(String r2) {
        if (this.a.isEmpty() == true) goto L8;
        C2140a r3 = d(r2);
        if (r3 == null) goto L9;
        this.a.remove(r3);
        return;
    L9:
        return;
    }

    public boolean e() {
        long r0 = SystemClock.uptimeMillis();
        int r2 = d1.l("netdiag_errortimes", 5);
        if (r2 >= 3) goto L6;
        r2 = 3;
    L6:
        if (this.a.size() <= r2) goto L9;
        this.a.remove(0);
    L9:
        if (this.a.size() < r2) goto L24;
        int r5 = 0;
    L11:
        if (r5 >= r2) goto L18;
        C2140a r6 = this.a.get(r5);
        if (r6 == null) goto L17;
        if ((r0 - r6.a) <= 120000) goto L17;
        this.a.remove(r6);
        return false;
    L17:
        r5 = r5 + 1;
        goto L11
    L18:
        return true;
    L24:
        return false;
    }
}
