package com.yy.videoplayer.stat;

import com.yy.videoplayer.decoder.StateMonitor;
import com.yy.videoplayer.utils.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    private static volatile e o;
    private static final byte[] p = null;
    private c a;
    private HashMap<Long, d> b;
    private HashMap<Long, d> c;
    private HashMap<Long, d> d;
    private HashMap<Long, d> e;
    private HashMap<Long, d> f;
    private HashMap<Long, d> g;
    private HashMap<Long, d> h;
    private HashMap<Long, d> i;
    private HashMap<Long, Long> j;
    private HashMap<Long, Long> k;
    private ArrayList<d> l;
    private HashMap<Long, Long> m;
    private HashMap<Long, Long> n;

    static {
        p = new byte[1];
    }

    private e() {
        this.a = new c();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new HashMap();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new HashMap();
        f();
    }

    private void b(boolean r4, long r5) {
        int r0 = -1;
        if (r4 == false) goto L32;
        int r6 = StateMonitor.instance().getDecodeAverageFpsState(r5);
        c r1 = this.a;
        if (r1 == null) goto L7;
        r1.g(r5, r6);
    L7:
        HashMap<Long, d> r7 = this.f;
        if (r7 != null) goto L10;
    L13:
        HashMap<Long, d> r8 = this.d;
        if (r8 != null) goto L16;
    L19:
        HashMap<Long, d> r9 = this.b;
        if (r9 != null) goto L22;
    L25:
        HashMap<Long, d> r10 = this.c;
        if (r10 != null) goto L28;
        return;
    L28:
        if (r10.containsKey(Long.valueOf(r5)) == true) goto L30;
        c r11 = this.a;
    L31:
        r11.l(r5, r0);
        return;
    L30:
        this.c.get(Long.valueOf(r5)).a();
        r11 = this.a;
        r0 = this.c.get(Long.valueOf(r5)).b().c;
        goto L31
    L22:
        if (r9.containsKey(Long.valueOf(r5)) == true) goto L24;
        this.a.f(r5, -1);
        goto L25
    L24:
        this.b.get(Long.valueOf(r5)).a();
        this.a.f(r5, this.b.get(Long.valueOf(r5)).b().c);
        goto L25
    L16:
        if (r8.containsKey(Long.valueOf(r5)) == true) goto L18;
        this.a.n(r5, -1);
        this.a.m(r5, -1);
        goto L19
    L18:
        this.d.get(Long.valueOf(r5)).a();
        d.b r12 = this.d.get(Long.valueOf(r5)).b();
        this.a.n(r5, r12.f);
        this.a.m(r5, r12.b);
        goto L19
    L10:
        if (r7.containsKey(Long.valueOf(r5)) == true) goto L12;
        this.a.j(r5, -1);
        goto L13
    L12:
        this.f.get(Long.valueOf(r5)).a();
        this.a.j(r5, this.f.get(Long.valueOf(r5)).b().e);
        goto L13
    L32:
        HashMap<Long, d> r13 = this.g;
        if (r13 != null) goto L35;
    L38:
        HashMap<Long, d> r14 = this.h;
        if (r14 != null) goto L41;
    L44:
        HashMap<Long, d> r15 = this.i;
        if (r15 != null) goto L47;
        return;
    L47:
        if (r15.containsKey(Long.valueOf(r5)) == true) goto L49;
        c r16 = this.a;
    L50:
        r16.i(r5, r0);
        return;
    L49:
        this.i.get(Long.valueOf(r5)).a();
        r16 = this.a;
        r0 = this.i.get(Long.valueOf(r5)).b().b;
        goto L50
    L41:
        if (r14.containsKey(Long.valueOf(r5)) == true) goto L43;
        this.a.k(r5, -1);
        goto L44
    L43:
        this.h.get(Long.valueOf(r5)).a();
        this.a.k(r5, this.h.get(Long.valueOf(r5)).b().b);
        goto L44
    L35:
        if (r13.containsKey(Long.valueOf(r5)) == true) goto L37;
        this.a.e(r5, -1);
        goto L38
    L37:
        this.g.get(Long.valueOf(r5)).a();
        this.a.e(r5, this.g.get(Long.valueOf(r5)).b().b);
        goto L38
    }

    public static synchronized e c() {
        monitor-enter(e.class);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (o != null) goto L16;
        byte[] r1 = p;     // Catch: Throwable -> L19
        monitor-enter(r1);     // Catch: Throwable -> L19
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L9:
        if (o != null) goto L11;
        o = new e();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L13
    L16:
        e r2 = o;     // Catch: Throwable -> L19
        monitor-exit(e.class);
        return r2;
    }

    private void f() {
    }

    public synchronized void a(long r5) {
        monitor-enter(this);
        c r0 = this.a;     // Catch: Throwable -> L49
        if (r0 == null) goto L6;
        r0.a(r5);     // Catch: Throwable -> L49
    L6:
        HashMap<Long, d> r1 = this.f;     // Catch: Throwable -> L49
        if (r1 != null) goto L9;
    L11:
        HashMap<Long, d> r2 = this.d;     // Catch: Throwable -> L49
        if (r2 != null) goto L14;
    L16:
        HashMap<Long, d> r3 = this.e;     // Catch: Throwable -> L49
        if (r3 != null) goto L19;
    L21:
        HashMap<Long, d> r4 = this.b;     // Catch: Throwable -> L49
        if (r4 != null) goto L24;
    L26:
        HashMap<Long, d> r6 = this.c;     // Catch: Throwable -> L49
        if (r6 != null) goto L29;
    L31:
        HashMap<Long, d> r7 = this.g;     // Catch: Throwable -> L49
        if (r7 != null) goto L34;
    L36:
        HashMap<Long, d> r8 = this.i;     // Catch: Throwable -> L49
        if (r8 != null) goto L39;
    L41:
        HashMap<Long, d> r9 = this.h;     // Catch: Throwable -> L49
        if (r9 != null) goto L44;
    L46:
        this.j.clear();     // Catch: Throwable -> L49
        this.k.clear();     // Catch: Throwable -> L49
        this.n.clear();     // Catch: Throwable -> L49
        n.e("YMFPlayerStatisticManager ", "[Stat    ]", "clean streamId:" + r5);     // Catch: Throwable -> L49
        monitor-exit(this);
        return;
    L44:
        if (r9.containsKey(Long.valueOf(r5)) == false) goto L46;
        this.h.remove(Long.valueOf(r5));     // Catch: Throwable -> L49
        goto L46
    L39:
        if (r8.containsKey(Long.valueOf(r5)) == false) goto L41;
        this.i.remove(Long.valueOf(r5));     // Catch: Throwable -> L49
        goto L41
    L34:
        if (r7.containsKey(Long.valueOf(r5)) == false) goto L36;
        this.g.remove(Long.valueOf(r5));     // Catch: Throwable -> L49
        goto L36
    L29:
        if (r6.containsKey(Long.valueOf(r5)) == false) goto L31;
        this.c.remove(Long.valueOf(r5));     // Catch: Throwable -> L49
        goto L31
    L24:
        if (r4.containsKey(Long.valueOf(r5)) == false) goto L26;
        this.b.remove(Long.valueOf(r5));     // Catch: Throwable -> L49
        goto L26
    L19:
        if (r3.containsKey(Long.valueOf(r5)) == false) goto L21;
        this.e.remove(Long.valueOf(r5));     // Catch: Throwable -> L49
        goto L21
    L14:
        if (r2.containsKey(Long.valueOf(r5)) == false) goto L16;
        this.d.remove(Long.valueOf(r5));     // Catch: Throwable -> L49
        goto L16
    L9:
        if (r1.containsKey(Long.valueOf(r5)) == false) goto L11;
        this.f.remove(Long.valueOf(r5));     // Catch: Throwable -> L49
    L49:
        th = move-exception;
        throw th;
    }

    public synchronized String d(int r1) {
        monitor-enter(this);
        String r2 = c.b(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r2;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized String e(boolean r2, long r3) {
        monitor-enter(this);
        if (r2 == false) goto L5;
        StateMonitor.instance().NotifyConcurrentCheckStatistic(r3);     // Catch: Throwable -> L8
        b(r2, r3);     // Catch: Throwable -> L8
        String r4 = c.c(r2, r3);     // Catch: Throwable -> L8
        StateMonitor.instance().NotifyRefreshPlayerState(r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r4;
    L5:
        b(r2, r3);     // Catch: Throwable -> L8
        r4 = c.c(r2, r3);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void g() {
        monitor-enter(this);
        Iterator<Long> r0 = this.j.keySet().iterator();     // Catch: Throwable -> L18
    L5:
        if (r0.hasNext() == false) goto L7;
        long r4 = r0.next().longValue();     // Catch: Throwable -> L18
        this.j.put(Long.valueOf(r4), 0L);     // Catch: Throwable -> L18
        goto L5
    L7:
        Iterator<Long> r1 = this.k.keySet().iterator();     // Catch: Throwable -> L18
    L9:
        if (r1.hasNext() == false) goto L11;
        long r5 = r1.next().longValue();     // Catch: Throwable -> L18
        this.k.put(Long.valueOf(r5), 0L);     // Catch: Throwable -> L18
        goto L9
    L11:
        Iterator<Long> r2 = this.n.keySet().iterator();     // Catch: Throwable -> L18
    L13:
        if (r2.hasNext() == false) goto L15;
        long r3 = r2.next().longValue();     // Catch: Throwable -> L18
        this.n.put(Long.valueOf(r3), Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L18
        goto L13
    L15:
        n.e(this, "[Stat    ]", "reset all");     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public synchronized void h(long r6) {
        monitor-enter(this);
        this.j.put(Long.valueOf(r6), 0L);     // Catch: Throwable -> L6
        this.k.put(Long.valueOf(r6), 0L);     // Catch: Throwable -> L6
        this.n.put(Long.valueOf(r6), Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L6
        n.e(this, "[Stat    ]", "reset streamId：" + r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void i(long r1, int r3) {
    }

    public synchronized void j(long r6, int r8) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
    L30:
        monitor-exit(this);
        return;
    L6:
        if (this.n.containsKey(Long.valueOf(r6)) == true) goto L9;
    L12:
        HashMap<Long, d> r0 = this.b;     // Catch: Throwable -> L32
        if (r0 != null) goto L15;
    L18:
        HashMap<Long, d> r1 = this.g;     // Catch: Throwable -> L32
        if (r1 != null) goto L21;
    L24:
        HashMap<Long, d> r2 = this.i;     // Catch: Throwable -> L32
        if (r2 == null) goto L30;
        if (r2.containsKey(Long.valueOf(r6)) == true) goto L29;
        d r3 = new d();     // Catch: Throwable -> L32
        this.i.put(Long.valueOf(r6), r3);     // Catch: Throwable -> L32
    L29:
        this.i.get(Long.valueOf(r6)).d(r8);     // Catch: Throwable -> L32
        goto L30
    L21:
        if (r1.containsKey(Long.valueOf(r6)) == true) goto L23;
        d r4 = new d();     // Catch: Throwable -> L32
        this.g.put(Long.valueOf(r6), r4);     // Catch: Throwable -> L32
    L23:
        this.g.get(Long.valueOf(r6)).d(r8);     // Catch: Throwable -> L32
        goto L24
    L15:
        if (r0.containsKey(Long.valueOf(r6)) == true) goto L17;
        d r5 = new d();     // Catch: Throwable -> L32
        this.b.put(Long.valueOf(r6), r5);     // Catch: Throwable -> L32
    L17:
        this.b.get(Long.valueOf(r6)).d(r8);     // Catch: Throwable -> L32
        goto L18
    L9:
        if ((System.currentTimeMillis() - this.n.get(Long.valueOf(r6)).longValue()) >= 5000) goto L12;
        monitor-exit(this);
    }

    public synchronized void k(long r2, int r4) {
        monitor-enter(this);
        c r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.h(r2, r4);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void l(long r2, int r4) {
        monitor-enter(this);
        c r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.p(r2, r4);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void m(long r6, long r8) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.i != null) goto L6;
    L16:
        monitor-exit(this);
        return;
    L6:
        if (this.n.containsKey(Long.valueOf(r6)) == false) goto L13;
        if ((System.currentTimeMillis() - this.n.get(Long.valueOf(r6)).longValue()) >= 5000) goto L13;
        monitor-exit(this);
        return;
    L13:
        if (this.i.containsKey(Long.valueOf(r6)) == true) goto L15;
        d r0 = new d();     // Catch: Throwable -> L18
        this.i.put(Long.valueOf(r6), r0);     // Catch: Throwable -> L18
    L15:
        this.i.get(Long.valueOf(r6)).d((int) r8);     // Catch: Throwable -> L18
        goto L16
    }

    public synchronized void n(long r4, int r6) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L11;
        HashMap<Long, d> r0 = this.f;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        if (r0.containsKey(Long.valueOf(r4)) == true) goto L10;
        d r1 = new d();     // Catch: Throwable -> L13
        this.f.put(Long.valueOf(r4), r1);     // Catch: Throwable -> L13
    L10:
        this.f.get(Long.valueOf(r4)).c(r6);     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
    }

    public synchronized void o(long r4, int r6) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L17;
        HashMap<Long, d> r0 = this.c;     // Catch: Throwable -> L19
        if (r0 != null) goto L8;
    L11:
        HashMap<Long, d> r1 = this.h;     // Catch: Throwable -> L19
        if (r1 == null) goto L17;
        if (r1.containsKey(Long.valueOf(r4)) == true) goto L16;
        d r2 = new d();     // Catch: Throwable -> L19
        this.h.put(Long.valueOf(r4), r2);     // Catch: Throwable -> L19
    L16:
        this.h.get(Long.valueOf(r4)).d(r6);     // Catch: Throwable -> L19
        goto L17
    L8:
        if (r0.containsKey(Long.valueOf(r4)) == true) goto L10;
        d r3 = new d();     // Catch: Throwable -> L19
        this.c.put(Long.valueOf(r4), r3);     // Catch: Throwable -> L19
    L10:
        this.c.get(Long.valueOf(r4)).d(r6);     // Catch: Throwable -> L19
    L17:
        monitor-exit(this);
    }

    public synchronized void p(long r4, long r6, long r8) {
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L26;
        HashMap<Long, d> r9 = this.d;     // Catch: Throwable -> L28
        if (r9 == null) goto L26;
        if (r9.containsKey(Long.valueOf(r4)) == true) goto L11;
        d r10 = new d();     // Catch: Throwable -> L28
        this.d.put(Long.valueOf(r4), r10);     // Catch: Throwable -> L28
    L11:
        if (this.k.containsKey(Long.valueOf(r4)) == true) goto L13;
    L23:
        this.k.put(Long.valueOf(r4), Long.valueOf(r6));     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L13:
        if (this.k.get(Long.valueOf(r4)).longValue() == 0) goto L23;
        if (this.n.containsKey(Long.valueOf(r4)) == true) goto L18;
    L22:
        int r11 = (int) (r6 - this.k.get(Long.valueOf(r4)).longValue());     // Catch: Throwable -> L28
        this.k.put(Long.valueOf(r4), Long.valueOf(r6));     // Catch: Throwable -> L28
        this.d.get(Long.valueOf(r4)).e(r11);     // Catch: Throwable -> L28
        goto L26
    L18:
        if ((System.currentTimeMillis() - this.n.get(Long.valueOf(r4)).longValue()) >= 5000) goto L22;
        this.k.put(Long.valueOf(r4), Long.valueOf(r6));     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L26:
        monitor-exit(this);
    }

    public synchronized void q(long r4, long r6) {
        monitor-enter(this);
        n.e(this, "[Stat    ]", "setResetStatistic streamId：" + r4 + " pts：" + r6);     // Catch: Throwable -> L6
        h(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void r(long r2, int r4) {
        monitor-enter(this);
        c r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.o(r2, r4);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
