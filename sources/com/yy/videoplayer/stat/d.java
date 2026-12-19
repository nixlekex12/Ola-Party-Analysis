package com.yy.videoplayer.stat;

import com.yy.videoplayer.utils.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    private int a;
    private long b;
    private int c;
    private int d;
    private int e;
    private long f;
    private boolean g;
    private List<Integer> h;
    private List<Integer> i;
    private List<Integer> j;
    private List<Integer> k;
    private List<Integer> l;
    private b m;

    public static class a {
        public static int a(List<Integer> r17) {
            if (r17 != null) goto L5;
            return 0;
        L5:
            if (r17.size() <= 0) goto L10;
            ArrayList r1 = new ArrayList();
            ArrayList r2 = new ArrayList();
            double r3 = r17.size();
            c(r17, r1);
            b(r17, r2);
            double r5 = e(r1);
            double r0 = r1.size();
            return (int) ((1.0d - Math.exp((((-3.499999875202775E-4d) * r0) * r5) * (((r5 * 0.9990000128746033d) / (((r3 - ((double) r2.size())) * 1000.0d) + ((double) e(r2)))) + ((r0 * 9.999871253967285E-4d) / r3)))) * 100.0d);
        L10:
            return 0;
        }

        public static void b(List<Integer> r2, List<Integer> r3) {
            Iterator<Integer> r4 = r2.iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            int r0 = r4.next().intValue();
            if (d(r0, 1000) <= 0) goto L4;
            r3.add(Integer.valueOf(r0));
            goto L4
        }

        public static void c(List<Integer> r2, List<Integer> r3) {
            Iterator<Integer> r4 = r2.iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            int r0 = r4.next().intValue();
            if (d(r0, 500) <= 0) goto L4;
            r3.add(Integer.valueOf(r0));
            goto L4
        }

        public static int d(int r0, int r1) {
            if (r0 < r1) goto L4;
            return r0;
        L4:
            return 0;
        }

        public static int e(List<Integer> r2) {
            Iterator<Integer> r3 = r2.iterator();
            int r0 = 0;
        L4:
            if (r3.hasNext() == false) goto L6;
            r0 = r0 + r3.next().intValue();
            goto L4
        L6:
            return r0;
        }
    }

    public class b {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        final /* synthetic */ d g;

        public b(d r1) {
            this.g = r1;
            this.a = -1;
            this.b = -1;
            this.c = -1;
            this.f = -1;
        }
    }

    public d() {
        this.c = -1;
        this.d = -1;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new b(this);
    }

    public synchronized void a() {
        monitor-enter(this);
        b r0 = this.m;     // Catch: Throwable -> L39
        r0.c = -1;     // Catch: Throwable -> L39
        r0.b = this.c;     // Catch: Throwable -> L39
        r0.a = this.d;     // Catch: Throwable -> L39
        int r2 = this.e;     // Catch: Throwable -> L39
        r0.e = r2;     // Catch: Throwable -> L39
        int r3 = this.a;     // Catch: Throwable -> L39
        if (r3 <= 0) goto L6;
        r0.c = r2 / r3;     // Catch: Throwable -> L39
    L6:
        this.c = -1;     // Catch: Throwable -> L39
        this.d = -1;     // Catch: Throwable -> L39
        this.e = 0;     // Catch: Throwable -> L39
        this.a = 0;     // Catch: Throwable -> L39
        List<Integer> r1 = this.i;     // Catch: Throwable -> L39
        if (r1 != null) goto L9;
    L11:
        List<Integer> r4 = this.j;     // Catch: Throwable -> L39
        if (r4 != null) goto L14;
    L22:
        List<Integer> r5 = this.k;     // Catch: Throwable -> L39
        if (r5 != null) goto L25;
    L27:
        List<Integer> r6 = this.h;     // Catch: Throwable -> L39
        if (r6 != null) goto L30;
    L32:
        List<Integer> r7 = this.l;     // Catch: Throwable -> L39
        if (r7 != null) goto L35;
    L37:
        monitor-exit(this);
        return;
    L35:
        if (r7.size() <= 0) goto L37;
        this.m.e = com.yy.videoplayer.stat.a.d(this.l);     // Catch: Throwable -> L39
        this.l.clear();     // Catch: Throwable -> L39
        goto L37
    L30:
        if (r6.size() <= 0) goto L32;
        this.m.d = com.yy.videoplayer.stat.a.b(this.h);     // Catch: Throwable -> L39
        this.h.clear();     // Catch: Throwable -> L39
        goto L32
    L25:
        if (r5.size() <= 0) goto L27;
        this.m.a = com.yy.videoplayer.stat.a.c(this.k);     // Catch: Throwable -> L39
        this.k.clear();     // Catch: Throwable -> L39
        goto L27
    L14:
        if (r4.size() <= 0) goto L22;
        this.m.b = com.yy.videoplayer.stat.a.a(this.j);     // Catch: Throwable -> L39
        if (this.g == false) goto L19;
        this.m.f = a.a(this.j);     // Catch: Throwable -> L39
    L19:
        if (this.m.f <= 0) goto L21;
        n.e(null, "[Stat    ]", "calcStallingRate mMaxList: " + this.j);     // Catch: Throwable -> L39
    L21:
        this.j.clear();     // Catch: Throwable -> L39
        goto L22
    L9:
        if (r1.size() <= 0) goto L11;
        this.m.c = com.yy.videoplayer.stat.a.b(this.i);     // Catch: Throwable -> L39
        this.i.clear();     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    }

    public synchronized b b() {
        monitor-enter(this);
        b r0 = this.m;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void c(int r3) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.d == (-1)) goto L6;
    L8:
        this.a++;     // Catch: Throwable -> L18
        int r0 = this.c;     // Catch: Throwable -> L18
        if (r0 >= r3) goto L11;
        r0 = r3;
    L11:
        this.c = r0;     // Catch: Throwable -> L18
        int r1 = this.d;     // Catch: Throwable -> L18
        if (r1 < r3) goto L15;
        r1 = r3;
    L15:
        this.d = r1;     // Catch: Throwable -> L18
        this.e += r3;     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L6:
        if (this.c != (-1)) goto L8;
        this.d = r3;     // Catch: Throwable -> L18
        this.c = r3;     // Catch: Throwable -> L18
        goto L8
    }

    public synchronized void d(int r8) {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L25
        this.b = r0;     // Catch: Throwable -> L25
        long r2 = this.f;     // Catch: Throwable -> L25
        if (r2 != 0) goto L9;
        this.f = System.currentTimeMillis();     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L9:
        if (this.d == (-1)) goto L11;
    L13:
        int r4 = this.a + 1;     // Catch: Throwable -> L25
        this.a = r4;     // Catch: Throwable -> L25
        int r6 = this.c;     // Catch: Throwable -> L25
        if (r6 >= r8) goto L16;
        r6 = r8;
    L16:
        this.c = r6;     // Catch: Throwable -> L25
        int r7 = this.d;     // Catch: Throwable -> L25
        if (r7 < r8) goto L20;
        r7 = r8;
    L20:
        this.d = r7;     // Catch: Throwable -> L25
        this.e += r8;     // Catch: Throwable -> L25
        if ((r0 - r2) < 1000) goto L23;
        this.h.add(Integer.valueOf(r4));     // Catch: Throwable -> L25
        this.i.add(Integer.valueOf(this.e / this.a));     // Catch: Throwable -> L25
        this.j.add(Integer.valueOf(this.c));     // Catch: Throwable -> L25
        this.k.add(Integer.valueOf(this.d));     // Catch: Throwable -> L25
        this.l.add(Integer.valueOf(this.e));     // Catch: Throwable -> L25
        this.a = 0;     // Catch: Throwable -> L25
        this.f = this.b;     // Catch: Throwable -> L25
        this.c = -1;     // Catch: Throwable -> L25
        this.e = 0;     // Catch: Throwable -> L25
        this.d = -1;     // Catch: Throwable -> L25
    L23:
        monitor-exit(this);
        return;
    L11:
        if (this.c != (-1)) goto L13;
        this.d = r8;     // Catch: Throwable -> L25
        this.c = r8;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    public synchronized void e(int r9) {
        monitor-enter(this);
        this.g = true;     // Catch: Throwable -> L26
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L26
        this.b = r1;     // Catch: Throwable -> L26
        long r3 = this.f;     // Catch: Throwable -> L26
        if (r3 != 0) goto L10;
        this.f = System.currentTimeMillis();     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L10:
        if (this.d == (-1)) goto L12;
    L14:
        int r5 = this.a + 1;     // Catch: Throwable -> L26
        this.a = r5;     // Catch: Throwable -> L26
        int r0 = this.c;     // Catch: Throwable -> L26
        if (r0 >= r9) goto L17;
        r0 = r9;
    L17:
        this.c = r0;     // Catch: Throwable -> L26
        int r2 = this.d;     // Catch: Throwable -> L26
        if (r2 < r9) goto L21;
        r2 = r9;
    L21:
        this.d = r2;     // Catch: Throwable -> L26
        this.e += r9;     // Catch: Throwable -> L26
        if ((r1 - r3) < 1000) goto L24;
        this.h.add(Integer.valueOf(r5));     // Catch: Throwable -> L26
        this.i.add(Integer.valueOf(this.e / this.a));     // Catch: Throwable -> L26
        this.j.add(Integer.valueOf(this.c));     // Catch: Throwable -> L26
        this.k.add(Integer.valueOf(this.d));     // Catch: Throwable -> L26
        this.l.add(Integer.valueOf(this.e));     // Catch: Throwable -> L26
        this.a = 0;     // Catch: Throwable -> L26
        this.f = this.b;     // Catch: Throwable -> L26
        this.c = -1;     // Catch: Throwable -> L26
        this.e = 0;     // Catch: Throwable -> L26
        this.d = -1;     // Catch: Throwable -> L26
    L24:
        monitor-exit(this);
        return;
    L12:
        if (this.c != (-1)) goto L14;
        this.d = r9;     // Catch: Throwable -> L26
        this.c = r9;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }
}
