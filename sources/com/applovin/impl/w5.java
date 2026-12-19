package com.applovin.impl;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class w5 implements z6 {
    private final UUID c;
    private final x7.c d;
    private final ld e;
    private final HashMap f;
    private final boolean g;
    private final int[] h;
    private final boolean i;
    private final g j;
    private final hc k;
    private final h l;
    private final long m;
    private final List n;
    private final Set o;
    private final Set p;
    private int q;
    private x7 r;
    private v5 s;
    private v5 t;
    private Looper u;
    private Handler v;
    private int w;
    private byte[] x;
    volatile d y;

    static /* synthetic */ class a {
    }

    public static final class b {
        private final HashMap a;
        private UUID b;
        private x7.c c;
        private boolean d;
        private int[] e;
        private boolean f;
        private hc g;
        private long h;

        public b() {
            this.a = new HashMap();
            this.b = r2.d;
            this.c = k9.d;
            this.g = new e6();
            this.e = new int[0];
            this.h = 300000;
        }

        public b a(UUID r1, x7.c r2) {
            this.b = (UUID) a1.a(r1);
            this.c = (x7.c) a1.a(r2);
            return this;
        }

        public b a(boolean r1) {
            this.d = r1;
            return this;
        }

        public b a(int... r7) {
            int r0 = r7.length;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L10;
            int r3 = r7[r2];
            boolean r5 = true;
            if (r3 == 2) goto L9;
            if (r3 == 1) goto L9;
            r5 = false;
        L9:
            a1.a(r5);
            r2 = r2 + 1;
            goto L3
        L10:
            this.e = (int[]) r7.clone();
            return this;
        }

        public w5 a(ld r14) {
            return new w5(this.b, this.c, r14, this.a, this.d, this.e, this.f, this.g, this.h, null);
        }

        public b b(boolean r1) {
            this.f = r1;
            return this;
        }
    }

    private class c implements x7.b {
        final /* synthetic */ w5 a;

        private c(w5 r1) {
            this.a = r1;
        }

        /* synthetic */ c(w5 r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.x7.b
        public void a(x7 r1, byte[] r2, int r3, int r4, byte[] r5) {
            ((d) a1.a(this.a.y)).obtainMessage(r3, r2).sendToTarget();
        }
    }

    private class d extends Handler {
        final /* synthetic */ w5 a;

        public d(w5 r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            byte[] r0 = (byte[]) r5.obj;
            if (r0 != null) goto L5;
            return;
        L5:
            Iterator r1 = w5.f(this.a).iterator();
        L7:
            if (r1.hasNext() == false) goto L15;
            v5 r2 = (v5) r1.next();
            if (r2.a(r0) == false) goto L7;
            r2.a(r5.what);
            return;
        }
    }

    public static final class e extends Exception {
        private e(UUID r3) {
            super("Media does not support uuid: " + r3);
        }

        /* synthetic */ e(UUID r1, a r2) {
            this(r1);
        }
    }

    private class f implements z6.b {
        private final y6.a b;
        private x6 c;
        private boolean d;
        final /* synthetic */ w5 e;

        public f(w5 r1, y6.a r2) {
            this.e = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(f r0, d9 r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(d9 r5) {
            if (w5.j(this.e) != 0) goto L5;
            return;
        L5:
            if (this.d == true) goto L10;
            w5 r0 = this.e;
            this.c = w5.a(r0, (Looper) a1.a(w5.e(r0)), this.b, r5, false);
            w5.d(this.e).add(this);
            return;
        }

        public static /* synthetic */ void b(f r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            if (this.d == false) goto L5;
            return;
        L5:
            x6 r0 = this.c;
            if (r0 == null) goto L8;
            r0.a(this.b);
        L8:
            w5.d(this.e).remove(this);
            this.d = true;
        }

        @Override // com.applovin.impl.z6.b
        public void a() {
            yp.a((Handler) a1.a(w5.i(this.e)), new b90(this));
        }

        public void a(final d9 r3) {
            ((Handler) a1.a(w5.i(this.e))).post(new c90(this, r3));
        }
    }

    private class g implements v5.a {
        private final Set a;
        private v5 b;
        final /* synthetic */ w5 c;

        public g(w5 r1) {
            this.c = r1;
            this.a = new HashSet();
        }

        @Override // com.applovin.impl.v5.a
        public void a() {
            this.b = null;
            ab r0 = ab.a(this.a);
            this.a.clear();
            qp r1 = r0.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((v5) r1.next()).i();
            goto L4
        }

        @Override // com.applovin.impl.v5.a
        public void a(v5 r2) {
            this.a.add(r2);
            if (this.b == null) goto L5;
            return;
        L5:
            this.b = r2;
            r2.k();
        }

        @Override // com.applovin.impl.v5.a
        public void a(Exception r3, boolean r4) {
            this.b = null;
            ab r0 = ab.a(this.a);
            this.a.clear();
            qp r1 = r0.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((v5) r1.next()).b(r3, r4);
            goto L4
        }

        public void b(v5 r2) {
            this.a.remove(r2);
            if (this.b != r2) goto L8;
            this.b = null;
            if (this.a.isEmpty() == true) goto L9;
            v5 r3 = (v5) this.a.iterator().next();
            this.b = r3;
            r3.k();
            return;
        L9:
            return;
        }
    }

    private class h implements v5.b {
        final /* synthetic */ w5 a;

        private h(w5 r1) {
            this.a = r1;
        }

        /* synthetic */ h(w5 r1, a r2) {
            this(r1);
        }

        private static /* synthetic */ void a(v5 r1) {
            r1.a(null);
        }

        public static /* synthetic */ void b(v5 r0) {
            a(r0);
        }

        @Override // com.applovin.impl.v5.b
        public void a(v5 r5, int r6) {
            if (w5.g(this.a) == (-9223372036854775807L)) goto L6;
            w5.h(this.a).remove(r5);
            ((Handler) a1.a(w5.i(this.a))).removeCallbacksAndMessages(r5);
            return;
        }

        @Override // com.applovin.impl.v5.b
        public void b(final v5 r6, int r7) {
            if (r7 == 1) goto L5;
        L9:
            if (r7 != 0) goto L19;
            w5.f(this.a).remove(r6);
            if (w5.k(this.a) != r6) goto L14;
            w5.b(this.a, null);
        L14:
            if (w5.a(this.a) != r6) goto L16;
            w5.a(this.a, null);
        L16:
            w5.b(this.a).b(r6);
            if (w5.g(this.a) == (-9223372036854775807L)) goto L19;
            ((Handler) a1.a(w5.i(this.a))).removeCallbacksAndMessages(r6);
            w5.h(this.a).remove(r6);
        L19:
            w5.c(this.a);
            return;
        L5:
            if (w5.j(this.a) <= 0) goto L9;
            if (w5.g(this.a) == (-9223372036854775807L)) goto L9;
            w5.h(this.a).add(r6);
            ((Handler) a1.a(w5.i(this.a))).postAtTime(new d90(r6), r6, SystemClock.uptimeMillis() + w5.g(this.a));
            goto L19
        }
    }

    private w5(UUID r3, x7.c r4, ld r5, HashMap r6, boolean r7, int[] r8, boolean r9, hc r10, long r11) {
        a1.a(r3);
        a1.a(!r2.b.equals(r3), "Use C.CLEARKEY_UUID instead");
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r9;
        this.k = r10;
        this.j = new g(this);
        this.l = new h(this, null);
        this.w = 0;
        this.n = new ArrayList();
        this.o = nj.b();
        this.p = nj.b();
        this.m = r11;
    }

    /* synthetic */ w5(UUID r1, x7.c r2, ld r3, HashMap r4, boolean r5, int[] r6, boolean r7, hc r8, long r9, a r11) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ v5 a(w5 r0) {
        return r0.t;
    }

    static /* synthetic */ v5 a(w5 r0, v5 r1) {
        r0.t = r1;
        return r1;
    }

    private v5 a(List r17, boolean r18, y6.a r19) {
        a1.a(this.r);
        boolean r9 = this.i | r18;
        v5 r1 = new v5(this.c, this.r, this.j, this.l, r17, this.w, r9, r18, this.x, this.f, this.e, (Looper) a1.a(this.u), this.k);
        r1.b(r19);
        if (this.m == (-9223372036854775807L)) goto L5;
        r1.b(null);
    L5:
        return r1;
    }

    private v5 a(List r3, boolean r4, y6.a r5, boolean r6) {
        v5 r0 = a(r3, r4, r5);
        if (a(r0) == false) goto L8;
        if (this.p.isEmpty() == true) goto L8;
        d();
        a(r0, r5);
        r0 = a(r3, r4, r5);
    L8:
        if (a(r0) == false) goto L17;
        if (r6 == true) goto L11;
        return r0;
    L11:
        if (this.o.isEmpty() == true) goto L19;
        e();
        if (this.p.isEmpty() == true) goto L15;
        d();
    L15:
        a(r0, r5);
        return a(r3, r4, r5);
    L19:
        return r0;
    L17:
        return r0;
    }

    private x6 a(int r5, boolean r6) {
        x7 r0 = (x7) a1.a(this.r);
        if (r0.c() != 2) goto L8;
        if (j9.d == false) goto L8;
    L18:
        return null;
    L8:
        if (yp.a(this.h, r5) == (-1)) goto L18;
        if (r0.c() == 1) goto L18;
        v5 r7 = this.s;
        if (r7 != null) goto L15;
        v5 r8 = a(ab.h(), true, null, r6);
        this.n.add(r8);
        this.s = r8;
    L17:
        return this.s;
    L15:
        r7.b(null);
        goto L17
    }

    /* JADX WARN: Multi-variable type inference failed */
    private x6 a(Looper r5, y6.a r6, d9 r7, boolean r8) {
        b(r5);
        w6 r9 = r7.p;
        if (r9 == null) goto L5;
        v5 r1 = null;
        Object[] r2 = 0;
        if (this.x != null) goto L15;
        List r10 = a((w6) a1.a(r9), this.c, false);
        if (r10.isEmpty() == false) goto L17;
        e r11 = new e(this.c, r2 == true ? 1 : 0);
        kc.a("DefaultDrmSessionMgr", "DRM error", r11);
        if (r6 == null) goto L14;
        r6.a(r11);
    L14:
        return new s7(new x6.a(r11, 6003));
    L17:
        if (this.g == true) goto L19;
        r1 = this.t;
    L25:
        if (r1 != null) goto L30;
        r1 = a(r10, false, r6, r8);
        if (this.g == true) goto L29;
        this.t = r1;
    L29:
        this.n.add(r1);
    L31:
        return r1;
    L30:
        r1.b(r6);
        goto L31
    L19:
        Iterator r12 = this.n.iterator();
    L21:
        if (r12.hasNext() == false) goto L25;
        v5 r3 = (v5) r12.next();
        if (yp.a(r3.a, r10) == false) goto L21;
        r1 = r3;
        goto L25
    L15:
        r10 = null;
        goto L17
    L5:
        return a(df.e(r7.m), r8);
    }

    static /* synthetic */ x6 a(w5 r0, Looper r1, y6.a r2, d9 r3, boolean r4) {
        return r0.a(r1, r2, r3, r4);
    }

    private static List a(w6 r4, UUID r5, boolean r6) {
        ArrayList r0 = new ArrayList(r4.d);
        int r1 = 0;
    L4:
        if (r1 >= r4.d) goto L16;
        w6.b r2 = r4.a(r1);
        if (r2.a(r5) == true) goto L12;
        if (r2.c.equals(r5) == false) goto L15;
        if (r2.a(r2.b) == true) goto L12;
    L15:
        r1 = r1 + 1;
    L12:
        if (r2.f != null) goto L14;
        if (r6 == false) goto L15;
    L14:
        r0.add(r2);
        goto L15
    L16:
        return r0;
    }

    private synchronized void a(Looper r2) {
        monitor-enter(this);
        Looper r0 = this.u;     // Catch: Throwable -> L12
        if (r0 != null) goto L6;
        this.u = r2;     // Catch: Throwable -> L12
        this.v = new Handler(r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L6:
        if (r0 != r2) goto L8;
        boolean r3 = true;
    L9:
        a1.b(r3);     // Catch: Throwable -> L12
        a1.a(this.v);     // Catch: Throwable -> L12
        goto L10
    L8:
        r3 = false;
    L12:
        th = move-exception;
        throw th;
    }

    private void a(x6 r5, y6.a r6) {
        r5.a(r6);
        if (this.m == (-9223372036854775807L)) goto L6;
        r5.a(null);
        return;
    }

    private boolean a(w6 r5) {
        if (this.x == null) goto L6;
        return true;
    L6:
        if (a(r5, this.c, true).isEmpty() == true) goto L8;
    L13:
        String r6 = r5.c;
        if (r6 != null) goto L16;
    L32:
        return true;
    L16:
        if ("cenc".equals(r6) == true) goto L32;
        if ("cbcs".equals(r6) == false) goto L26;
        if (yp.a >= 25) goto L33;
        return false;
    L33:
        return true;
    L26:
        if ("cbc1".equals(r6) == false) goto L28;
    L31:
        return false;
    L28:
        if ("cens".equals(r6) == true) goto L31;
        return true;
    L8:
        if (r5.d == 1) goto L10;
    L12:
        return false;
    L10:
        if (r5.a(0).a(r2.b) == false) goto L12;
        kc.d("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.c);
        goto L13
    }

    private static boolean a(x6 r3) {
        if (r3.b() == 1) goto L5;
    L9:
        return false;
    L5:
        if (yp.a >= 19) goto L7;
        return true;
    L7:
        if ((((x6.a) a1.a(r3.getError())).getCause() instanceof ResourceBusyException) == false) goto L9;
        return true;
    }

    static /* synthetic */ v5 b(w5 r0, v5 r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ g b(w5 r0) {
        return r0.j;
    }

    private void b(Looper r2) {
        if (this.y != null) goto L6;
        this.y = new d(this, r2);
        return;
    }

    private void c() {
        if (this.r != null) goto L5;
        return;
    L5:
        if (this.q == 0) goto L7;
        return;
    L7:
        if (this.n.isEmpty() == true) goto L9;
        return;
    L9:
        if (this.o.isEmpty() == false) goto L15;
        ((x7) a1.a(this.r)).a();
        this.r = null;
        return;
    }

    static /* synthetic */ void c(w5 r0) {
        r0.c();
    }

    static /* synthetic */ Set d(w5 r0) {
        return r0.o;
    }

    private void d() {
        qp r0 = eb.a(this.p).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((x6) r0.next()).a(null);
        goto L4
    }

    static /* synthetic */ Looper e(w5 r0) {
        return r0.u;
    }

    private void e() {
        qp r0 = eb.a(this.o).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((f) r0.next()).a();
        goto L4
    }

    static /* synthetic */ List f(w5 r0) {
        return r0.n;
    }

    static /* synthetic */ long g(w5 r2) {
        return r2.m;
    }

    static /* synthetic */ Set h(w5 r0) {
        return r0.p;
    }

    static /* synthetic */ Handler i(w5 r0) {
        return r0.v;
    }

    static /* synthetic */ int j(w5 r0) {
        return r0.q;
    }

    static /* synthetic */ v5 k(w5 r0) {
        return r0.s;
    }

    @Override // com.applovin.impl.z6
    public int a(d9 r3) {
        int r0 = ((x7) a1.a(this.r)).c();
        w6 r1 = r3.p;
        if (r1 != null) goto L10;
        int r4 = df.e(r3.m);
        if (yp.a(this.h, r4) != (-1)) goto L14;
        return 0;
    L14:
        return r0;
    L10:
        if (a(r1) == true) goto L15;
        return 1;
    L15:
        return r0;
    }

    @Override // com.applovin.impl.z6
    public x6 a(Looper r3, y6.a r4, d9 r5) {
        if (this.q <= 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        a(r3);
        return a(r3, r4, r5, true);
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.z6
    public final void a() {
        int r0 = this.q - 1;
        this.q = r0;
        if (r0 == 0) goto L6;
        return;
    L6:
        if (this.m == (-9223372036854775807L)) goto L11;
        ArrayList r1 = new ArrayList(this.n);
        int r2 = 0;
    L9:
        if (r2 >= r1.size()) goto L11;
        ((v5) r1.get(r2)).a(null);
        r2 = r2 + 1;
    L11:
        e();
        c();
    }

    public void a(int r2, byte[] r3) {
        a1.b(this.n.isEmpty());
        if (r2 != 1) goto L5;
    L6:
        a1.a(r3);
    L7:
        this.w = r2;
        this.x = r3;
        return;
    L5:
        if (r2 != 3) goto L7;
        goto L6
    }

    @Override // com.applovin.impl.z6
    public z6.b b(Looper r2, y6.a r3, d9 r4) {
        if (this.q <= 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        a(r2);
        f r5 = new f(this, r3);
        r5.a(r4);
        return r5;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.z6
    public final void b() {
        int r0 = this.q;
        this.q = r0 + 1;
        if (r0 == 0) goto L5;
        return;
    L5:
        a r1 = null;
        if (this.r != null) goto L9;
        x7 r2 = this.d.a(this.c);
        this.r = r2;
        r2.a(new c(this, r1));
        return;
    L9:
        if (this.m == (-9223372036854775807L)) goto L16;
        int r3 = 0;
    L12:
        if (r3 >= this.n.size()) goto L17;
        ((v5) this.n.get(r3)).b(null);
        r3 = r3 + 1;
        goto L12
    L17:
        return;
    }
}
