package com.ycloud.gpuimagefilter.filter;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ycloud.gpuimagefilter.param.DecodedVideoFilterParameter;
import com.ycloud.gpuimagefilter.param.OFEditStickerEffectFilterParameter;
import com.ycloud.mediafilters.RepeatSegmentFilter;
import com.ycloud.mediafilters.VideoResizeFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    private static volatile h e;
    private HashMap<Integer, com.ycloud.gpuimagefilter.utils.h> a;
    private ConcurrentHashMap<Integer, CopyOnWriteArrayList<c>> b;
    private com.ycloud.gpuimagefilter.utils.o<Integer, com.ycloud.gpuimagefilter.utils.n> c;
    private ConcurrentHashMap<Integer, com.ycloud.gpuimagefilter.utils.g> d;

    class a extends Handler {
        final /* synthetic */ c a;
        final /* synthetic */ h b;

        a(h r1, Looper r2, Handler.Callback r3, c r4) {
            this.b = r1;
            this.a = r4;
            super(r2, r3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            switch(r5.what) {
                case 1: goto L17;
                case 2: goto L16;
                case 3: goto L14;
                case 4: goto L13;
                case 5: goto L12;
                case 6: goto L11;
                case 7: goto L10;
                case 8: goto L9;
                case 9: goto L8;
                case 10: goto L7;
                case 11: goto L6;
                case 12: goto L5;
                default: goto L29;
            };
        L5:
            this.a.a.c(com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1));
            return;
        L6:
            this.a.a.i((Integer) r5.obj, com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1));
            return;
        L7:
            this.a.a.f(com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1));
            return;
        L8:
            this.a.a.o(((e) r5.obj).a, com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1), ((e) r5.obj).b);
            return;
        L9:
            this.a.a.k();
            return;
        L10:
            d r0 = this.a.a;
            com.ycloud.gpuimagefilter.utils.n r1 = (com.ycloud.gpuimagefilter.utils.n) r5.obj;
            long r2 = com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1);
            boolean r6 = false;
        L15:
            r0.n(r1, r2, r6);
            return;
        L11:
            this.a.a.l((ArrayList) r5.obj, com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1));
            return;
        L12:
            this.a.a.e((ArrayList) r5.obj, com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1));
            return;
        L13:
            this.a.a.a((ArrayList) r5.obj, com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1));
            return;
        L14:
            r0 = this.a.a;
            r1 = (com.ycloud.gpuimagefilter.utils.n) r5.obj;
            r2 = com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1);
            r6 = true;
            goto L15
        L16:
            this.a.a.b((Integer) r5.obj, com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1));
            return;
        L17:
            this.a.a.j((com.ycloud.gpuimagefilter.utils.n) r5.obj, com.ycloud.gpuimagefilter.utils.b.f(r5.arg2, r5.arg1));
            return;
        }
    }

    class b implements Comparator<com.ycloud.gpuimagefilter.utils.n> {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        public int a(com.ycloud.gpuimagefilter.utils.n r1, com.ycloud.gpuimagefilter.utils.n r2) {
            if (r1 == null) goto L6;
            if (r2 == null) goto L6;
            return r1.d - r2.d;
        L6:
            if (r1 == null) goto L9;
            return 1;
        L9:
            return -1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.ycloud.gpuimagefilter.utils.n r1, com.ycloud.gpuimagefilter.utils.n r2) {
            return a(r1, r2);
        }
    }

    public static class c {
        d a;
        Handler b;

        public c(d r1) {
            this.a = r1;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L15:
            return false;
        L8:
            if (getClass() != r5.getClass()) goto L15;
            if (this.a == ((c) r5).a) goto L16;
            return false;
        L16:
            return true;
        }
    }

    public interface d {
        void a(ArrayList<com.ycloud.gpuimagefilter.utils.n> r1, long r2);

        void b(Integer r1, long r2);

        void c(long r1);

        void e(ArrayList<Integer> r1, long r2);

        void f(long r1);

        void i(Integer r1, long r2);

        void j(com.ycloud.gpuimagefilter.utils.n r1, long r2);

        void k();

        void l(ArrayList<com.ycloud.gpuimagefilter.utils.n> r1, long r2);

        void n(com.ycloud.gpuimagefilter.utils.n r1, long r2, boolean r4);

        void o(com.ycloud.gpuimagefilter.utils.n r1, long r2, com.ycloud.gpuimagefilter.utils.v r4);
    }

    public static class e {
        com.ycloud.gpuimagefilter.utils.n a;
        com.ycloud.gpuimagefilter.utils.v b;

        public e() {
        }
    }

    private h() {
        this.b = new ConcurrentHashMap();
        this.c = new com.ycloud.gpuimagefilter.utils.o();
        this.d = new ConcurrentHashMap();
        D(5, t.class, com.ycloud.gpuimagefilter.param.d.class);
        D(6, d0.class, com.ycloud.gpuimagefilter.param.u.class);
        D(7, v.class, com.ycloud.gpuimagefilter.param.f.class);
        D(8, y.class, com.ycloud.gpuimagefilter.param.h.class);
        D(10, w.class, com.ycloud.gpuimagefilter.param.g.class);
        D(11, g.class, com.ycloud.gpuimagefilter.param.i.class);
        D(13, g0.class, com.ycloud.gpuimagefilter.param.y.class);
        D(14, x.class, OFEditStickerEffectFilterParameter.class);
        D(12, s.class, com.ycloud.gpuimagefilter.param.n.class);
        D(16, b0.class, com.ycloud.gpuimagefilter.param.q.class);
        D(17, z.class, com.ycloud.gpuimagefilter.param.o.class);
        D(18, c0.class, com.ycloud.gpuimagefilter.param.t.class);
        D(19, u.class, com.ycloud.gpuimagefilter.param.e.class);
        D(20, com.ycloud.gpuimagefilter.filter.d.class, DecodedVideoFilterParameter.class);
        D(21, r.class, com.ycloud.gpuimagefilter.param.m.class);
        D(22, p.class, com.ycloud.gpuimagefilter.param.l.class);
        D(24, VideoResizeFilter.class, com.ycloud.gpuimagefilter.param.a0.class);
        D(20, com.ycloud.gpuimagefilter.filter.d.class, DecodedVideoFilterParameter.class);
        D(23, l.class, com.ycloud.gpuimagefilter.param.j.class);
        D(25, RepeatSegmentFilter.class, com.ycloud.gpuimagefilter.param.r.class);
        D(23, l.class, com.ycloud.gpuimagefilter.param.j.class);
        D(26, com.ycloud.gpuimagefilter.filter.a.class, com.ycloud.gpuimagefilter.param.a.class);
        D(27, a0.class, com.ycloud.gpuimagefilter.param.k.class);
        D(28, f0.class, com.ycloud.gpuimagefilter.param.w.class);
        D(29, e0.class, com.ycloud.gpuimagefilter.param.v.class);
        D(30, com.ycloud.gpuimagefilter.filter.b.class, com.ycloud.gpuimagefilter.param.b.class);
    }

    public static h r() {
        if (e != null) goto L15;
        monitor-enter(h.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        e = new h();     // Catch: Throwable -> L11
    L9:
        monitor-exit(h.class);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    public synchronized void A(int r7, Integer r8, long r9) {
        monitor-enter(this);
        CopyOnWriteArrayList<c> r10 = this.b.get(r8);     // Catch: Throwable -> L16
        if (r10 == null) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r10.size()) goto L14;
        c r1 = r10.get(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Handler r2 = r1.b;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.sendMessage(r2.obtainMessage(2, com.ycloud.gpuimagefilter.utils.b.c(r9), com.ycloud.gpuimagefilter.utils.b.e(r9), Integer.valueOf(r7)));     // Catch: Throwable -> L16
    L13:
        r0 = r0 + 1;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized void B(Integer r6, long r7) {
        monitor-enter(this);
        CopyOnWriteArrayList<c> r8 = this.b.get(r6);     // Catch: Throwable -> L16
        if (r8 == null) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r8.size()) goto L14;
        c r1 = r8.get(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Handler r2 = r1.b;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.sendMessage(r2.obtainMessage(12, com.ycloud.gpuimagefilter.utils.b.c(r7), com.ycloud.gpuimagefilter.utils.b.e(r7)));     // Catch: Throwable -> L16
    L13:
        r0 = r0 + 1;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void C(int r3, int r4, Integer r5, Object r6, com.ycloud.gpuimagefilter.param.c r7) {
        HashMap<Integer, com.ycloud.gpuimagefilter.utils.h> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get(Integer.valueOf(r3)) == null) goto L10;
        if (r7 == null) goto L11;
        this.a.get(Integer.valueOf(r3)).d(r4, r5, r6, r7);
        return;
    L11:
        return;
    }

    public boolean D(int r2, Class r3, Class r4) {
        com.ycloud.gpuimagefilter.utils.g r0 = new com.ycloud.gpuimagefilter.utils.g();
        r0.a = r3;
        r0.b = r4;
        if (this.d.put(Integer.valueOf(r2), r0) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void E(int r5) {
        Integer r6 = Integer.valueOf(r5);
        com.ycloud.gpuimagefilter.utils.l.b<Integer, com.ycloud.gpuimagefilter.utils.n> r0 = this.c.k(r6);
        ArrayList<Integer> r1 = r0.c;
        if (r1 == null) goto L6;
        w(r1, r6, r0.a);
        return;
    }

    public boolean F(int r4, int r5) {
        Integer r0 = Integer.valueOf(r5);
        Integer r1 = Integer.valueOf(r4);
        com.ycloud.gpuimagefilter.utils.n r6 = this.c.f(r1, Integer.valueOf(r5)).f;
        if (r6 != null) goto L6;
        return false;
    L6:
        com.ycloud.gpuimagefilter.utils.l.b<Integer, com.ycloud.gpuimagefilter.utils.n> r7 = this.c.l(r1, Integer.valueOf(r6.a), r0);
        if (r7.b == false) goto L10;
        A(r4, r0, r7.a);
    L10:
        return r7.b;
    }

    public void G(int r2) {
        HashMap<Integer, com.ycloud.gpuimagefilter.utils.h> r0 = this.a;
        if (r0 == null) goto L5;
        r0.remove(Integer.valueOf(r2));
    L5:
        this.a = null;
    }

    public void H(d r3, int r4) {
        if (r3 == null) goto L14;
        Integer r5 = Integer.valueOf(r4);
        CopyOnWriteArrayList<c> r0 = this.b.get(r5);
        if (r0 == null) goto L17;
        monitor-enter(this);
        r0.remove(new c(r3));     // Catch: Throwable -> L11
        if (r0.isEmpty() == false) goto L9;
        this.b.remove(r5);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L17:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int I(int r4, com.ycloud.gpuimagefilter.param.c r5, int r6) {
        int r0 = com.ycloud.gpuimagefilter.utils.m.b();
        r5.mParameterID = r0;
        com.ycloud.gpuimagefilter.utils.l.b r7 = this.c.r(Integer.valueOf(r4), r5, Integer.valueOf(r6));
        if (r7.b == false) goto L8;
        V r8 = r7.f;
        if (r8 == 0) goto L10;
        y((com.ycloud.gpuimagefilter.utils.n) r8, Integer.valueOf(r6), r7.a);
        return r0;
    L10:
        return -1;
    L8:
        return -1;
    }

    public void J(int r3) {
        B(Integer.valueOf(r3), this.c.p().a);
    }

    public void K(com.ycloud.gpuimagefilter.utils.u r2, int r3) {
        Integer r4 = Integer.valueOf(r3);
        this.c.m(r2, r4);
    }

    public boolean L(int r2, int r3, com.ycloud.gpuimagefilter.param.c r4, int r5) {
        com.ycloud.gpuimagefilter.utils.l.b r6 = this.c.s(Integer.valueOf(r2), r3, r4, Integer.valueOf(r5));
        if (r6.b == true) goto L5;
        return false;
    L5:
        if (r6.f == 0) goto L10;
        return true;
    L10:
        return false;
    }

    public int a(int r3, String r4, int r5) {
        Integer r0 = Integer.valueOf(r5);
        com.ycloud.gpuimagefilter.utils.n r1 = new com.ycloud.gpuimagefilter.utils.n(r3, r4);
        r1.d = com.ycloud.gpuimagefilter.utils.q.d();
        if (r3 != 26) goto L5;
        r1.d = 536870811;
    L5:
        int r6 = com.ycloud.gpuimagefilter.utils.m.a();
        r1.c = r6;
        r1.g = r5;
        long r7 = this.c.a(Integer.valueOf(r6), Integer.valueOf(r1.a), r1, r0);
        u(r1.a(), r0, r7);
        return r1.c;
    }

    public int b(int r3, String r4, int r5, int r6) {
        Integer r0 = Integer.valueOf(r6);
        com.ycloud.gpuimagefilter.utils.n r1 = new com.ycloud.gpuimagefilter.utils.n(r3, r4);
        r1.d = r5;
        int r7 = com.ycloud.gpuimagefilter.utils.m.a();
        r1.c = r7;
        r1.g = r6;
        long r8 = this.c.a(Integer.valueOf(r7), Integer.valueOf(r1.a), r1, r0);
        u(r1.a(), r0, r8);
        return r1.c;
    }

    public ArrayList<Integer> c(String r13, int r14, boolean r15) {
        com.ycloud.gpuimagefilter.utils.i r0 = new com.ycloud.gpuimagefilter.utils.i();
        r0.c(r13);
        ArrayList<com.ycloud.gpuimagefilter.utils.n> r16 = r0.b;
        if (r16 == null) goto L5;
    L8:
        Integer r17 = Integer.valueOf(r14);
        b r1 = new b(this);
        Collections.sort(r0.b, r1);
        long r2 = -1;
        ArrayList<com.ycloud.gpuimagefilter.utils.n> r3 = new ArrayList();
        ArrayList<Integer> r4 = new ArrayList();
        Iterator<com.ycloud.gpuimagefilter.utils.n> r5 = r0.b.iterator();
    L10:
        if (r5.hasNext() == false) goto L22;
        com.ycloud.gpuimagefilter.utils.n r6 = r5.next();
        if (r15 == false) goto L14;
        r6.d = com.ycloud.gpuimagefilter.utils.q.d();
        r6.c = com.ycloud.gpuimagefilter.utils.m.a();
    L15:
        com.ycloud.common.d.d().e();
        if (com.ycloud.api.config.h.L == false) goto L20;
        if (r6.a != 23) goto L20;
        r().C(r14, r6.a, Integer.valueOf(Segment.SHARE_MINIMUM), "", r6.i.firstEntry().getValue());
    L20:
        long r7 = this.c.a(Integer.valueOf(r6.c), Integer.valueOf(r6.a), r6, r17);
        r3.add(r6);
        r4.add(Integer.valueOf(r6.c));
        r2 = r7;
        goto L10
    L14:
        com.ycloud.gpuimagefilter.utils.q.j(r6.d + 1);
        com.ycloud.gpuimagefilter.utils.m.d(r6.c + 1);
        goto L15
    L22:
        if (r3.isEmpty() == true) goto L24;
        v(r3, r17, r2);
    L24:
        return r4;
    L5:
        if (r16.isEmpty() == false) goto L8;
        return null;
    }

    public void d(int r2, com.ycloud.gpuimagefilter.utils.h r3) {
        if (this.a != null) goto L5;
        this.a = new HashMap();
    L5:
        this.a.put(Integer.valueOf(r2), r3);
    }

    public void e(d r3, Looper r4, int r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        c r0 = new c(r3);
        if (r4 != null) goto L8;
        r4 = Looper.getMainLooper();
    L8:
        r0.b = new a(this, r4, null, r0);
        Integer r6 = Integer.valueOf(r5);
        CopyOnWriteArrayList<c> r7 = this.b.get(r6);
        monitor-enter(this);
        if (r7 == null) goto L20;
    L14:
        r7.add(r0);     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    L20:
        r7 = this.b.get(r6);     // Catch: Throwable -> L17
        if (r7 != null) goto L14;
        r7 = new CopyOnWriteArrayList();     // Catch: Throwable -> L17
        this.b.put(r6, r7);     // Catch: Throwable -> L17
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int f(int r4, com.ycloud.gpuimagefilter.param.c r5, int r6) {
        int r0 = com.ycloud.gpuimagefilter.utils.m.b();
        r5.mParameterID = r0;
        com.ycloud.gpuimagefilter.utils.l.b r7 = this.c.o(Integer.valueOf(r4), r5, Integer.valueOf(r6));
        if (r7.b == false) goto L8;
        V r8 = r7.f;
        if (r8 == 0) goto L10;
        y((com.ycloud.gpuimagefilter.utils.n) r8, Integer.valueOf(r6), r7.a);
        return r0;
    L10:
        return -1;
    L8:
        return -1;
    }

    public void g(int r2) {
        this.c.b(r2);
        this.a = null;
    }

    public void h(int r3) {
        x(Integer.valueOf(r3), this.c.p().a);
    }

    public k i() {
        return new k(com.ycloud.gpuimagefilter.utils.m.c());
    }

    public k j(int r2) {
        return new k(r2);
    }

    public List<com.ycloud.gpuimagefilter.utils.a> k() {
        return this.c.c();
    }

    public List<com.ycloud.gpuimagefilter.utils.f> l() {
        return this.c.d();
    }

    public ArrayList<com.ycloud.gpuimagefilter.utils.n> m(int r2) {
        return this.c.e(Integer.valueOf(r2)).d;
    }

    public com.ycloud.gpuimagefilter.utils.g n(int r2) {
        return this.d.get(Integer.valueOf(r2));
    }

    public com.ycloud.gpuimagefilter.utils.n o(Integer r2, int r3) {
        Integer r4 = Integer.valueOf(r2.intValue());
        Integer r5 = Integer.valueOf(r3);
        return this.c.f(r4, r5).f;
    }

    public com.ycloud.gpuimagefilter.utils.u p(int r2) {
        return this.c.h(Integer.valueOf(r2));
    }

    com.ycloud.gpuimagefilter.utils.l.b<Integer, com.ycloud.gpuimagefilter.utils.n> q(int r2) {
        return this.c.e(Integer.valueOf(r2));
    }

    public List<com.ycloud.gpuimagefilter.utils.w.a> s() {
        return this.c.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean t(int r7, int r8, com.ycloud.gpuimagefilter.param.c r9, int r10, boolean r11) {
        com.ycloud.gpuimagefilter.utils.l.b r12 = this.c.q(Integer.valueOf(r7), r8, r9, Integer.valueOf(r10), r11);
        if (r12.b == false) goto L12;
        V r13 = r12.f;
        if (r13 == 0) goto L15;
        com.ycloud.gpuimagefilter.utils.n r14 = (com.ycloud.gpuimagefilter.utils.n) r13;
        Integer r15 = Integer.valueOf(r10);
        if (r11 == false) goto L9;
        y(r14, r15, r12.a);
        return true;
    L9:
        z(r14, r15, r12.a);
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public synchronized void u(com.ycloud.gpuimagefilter.utils.n r6, Integer r7, long r8) {
        monitor-enter(this);
        CopyOnWriteArrayList<c> r9 = this.b.get(r7);     // Catch: Throwable -> L16
        if (r9 == null) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r9.size()) goto L14;
        c r1 = r9.get(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Handler r2 = r1.b;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.sendMessage(r2.obtainMessage(1, com.ycloud.gpuimagefilter.utils.b.c(r8), com.ycloud.gpuimagefilter.utils.b.e(r8), r6));     // Catch: Throwable -> L16
    L13:
        r0 = r0 + 1;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized void v(ArrayList<com.ycloud.gpuimagefilter.utils.n> r6, Integer r7, long r8) {
        monitor-enter(this);
        CopyOnWriteArrayList<c> r9 = this.b.get(r7);     // Catch: Throwable -> L16
        if (r9 == null) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r9.size()) goto L14;
        c r1 = r9.get(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Handler r2 = r1.b;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.sendMessage(r2.obtainMessage(4, com.ycloud.gpuimagefilter.utils.b.c(r8), com.ycloud.gpuimagefilter.utils.b.e(r8), r6));     // Catch: Throwable -> L16
    L13:
        r0 = r0 + 1;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized void w(ArrayList<Integer> r6, Integer r7, long r8) {
        monitor-enter(this);
        CopyOnWriteArrayList<c> r9 = this.b.get(r7);     // Catch: Throwable -> L16
        if (r9 == null) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r9.size()) goto L14;
        c r1 = r9.get(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Handler r2 = r1.b;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.sendMessage(r2.obtainMessage(5, com.ycloud.gpuimagefilter.utils.b.c(r8), com.ycloud.gpuimagefilter.utils.b.e(r8), r6));     // Catch: Throwable -> L16
    L13:
        r0 = r0 + 1;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized void x(Integer r6, long r7) {
        monitor-enter(this);
        CopyOnWriteArrayList<c> r8 = this.b.get(r6);     // Catch: Throwable -> L16
        if (r8 == null) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r8.size()) goto L14;
        c r1 = r8.get(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Handler r2 = r1.b;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.sendMessage(r2.obtainMessage(10, com.ycloud.gpuimagefilter.utils.b.c(r7), com.ycloud.gpuimagefilter.utils.b.e(r7)));     // Catch: Throwable -> L16
    L13:
        r0 = r0 + 1;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized void y(com.ycloud.gpuimagefilter.utils.n r6, Integer r7, long r8) {
        monitor-enter(this);
        CopyOnWriteArrayList<c> r9 = this.b.get(r7);     // Catch: Throwable -> L16
        if (r9 == null) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r9.size()) goto L14;
        c r1 = r9.get(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Handler r2 = r1.b;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.sendMessage(r2.obtainMessage(3, com.ycloud.gpuimagefilter.utils.b.c(r8), com.ycloud.gpuimagefilter.utils.b.e(r8), r6));     // Catch: Throwable -> L16
    L13:
        r0 = r0 + 1;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized void z(com.ycloud.gpuimagefilter.utils.n r6, Integer r7, long r8) {
        monitor-enter(this);
        CopyOnWriteArrayList<c> r9 = this.b.get(r7);     // Catch: Throwable -> L16
        if (r9 == null) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r9.size()) goto L14;
        c r1 = r9.get(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        Handler r2 = r1.b;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.sendMessage(r2.obtainMessage(7, com.ycloud.gpuimagefilter.utils.b.c(r8), com.ycloud.gpuimagefilter.utils.b.e(r8), r6));     // Catch: Throwable -> L16
    L13:
        r0 = r0 + 1;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
