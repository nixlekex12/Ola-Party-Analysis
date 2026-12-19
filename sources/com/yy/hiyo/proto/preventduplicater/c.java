package com.yy.hiyo.proto.preventduplicater;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.squareup.wire.AndroidMessage;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c<REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> {
    protected String a;
    private long b;
    private String c;
    protected REQ d;
    private final ArrayList<com.yy.hiyo.proto.callback.d<RES>> e;
    private long f;
    protected REQ g;
    private RES h;
    private long i;
    private String j;
    private String k;
    private long l;
    private e m;
    private int n;
    private long o;
    private Runnable p;

    class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.proto.callback.d a;
        final /* synthetic */ AndroidMessage b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ c f;

        a(c r1, com.yy.hiyo.proto.callback.d r2, AndroidMessage r3, long r4, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.proto.callback.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.l(this.b, this.c, this.d);
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<RES> {
        final /* synthetic */ com.yy.hiyo.proto.callback.d d;
        final /* synthetic */ c f;

        b(c r1, com.yy.hiyo.proto.callback.d r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public long b() {
            com.yy.hiyo.proto.callback.d r0 = this.d;
            if (r0 == null) goto L7;
            return r0.b();
        L7:
            return super.b();
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean d() {
            com.yy.hiyo.proto.callback.d r0 = this.d;
            if (r0 != null) goto L5;
            return true;
        L5:
            return r0.d();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((AndroidMessage) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            return c.d(this.f, r2, r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            return c.c(this.f, r2);
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            n((AndroidMessage) r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable RES r2) {
            c.h(this.f, r2);
        }

        @UiThread
        public void n(@NonNull RES r9, long r10, String r12) {
            c r0 = this.f;
            monitor-enter(r0);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (r.u(r10) == true) goto L7;
        L11:
            List<com.yy.hiyo.proto.callback.d<RES>> r3 = this.f.t();     // Catch: Throwable -> L15
            this.f.A();     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            this.f.J();
            c.e(this.f, r3, r9, r10, r12);
            return;
        L7:
            if (c.i(this.f) != null) goto L9;
        L10:
            c.j(this.f, r9);     // Catch: Throwable -> L15
            c r1 = this.f;     // Catch: Throwable -> L15
            r1.g = r1.d;     // Catch: Throwable -> L15
            c.l(r1, c.m(r1));     // Catch: Throwable -> L15
            c.n(this.f, r10);     // Catch: Throwable -> L15
            c.o(this.f, r12);     // Catch: Throwable -> L15
            c r2 = this.f;     // Catch: Throwable -> L15
            c.p(r2, c.q(r2));     // Catch: Throwable -> L15
            goto L11
        L9:
            if (c.k(this.f) >= c.m(this.f)) goto L11;
            goto L10
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.proto.preventduplicater.c$c, reason: collision with other inner class name */
    class C2253c extends com.yy.hiyo.proto.callback.d<RES> {
        final /* synthetic */ com.yy.hiyo.proto.callback.d d;
        final /* synthetic */ AndroidMessage f;
        final /* synthetic */ long g;
        final /* synthetic */ String h;
        final /* synthetic */ c i;

        C2253c(c r1, com.yy.hiyo.proto.callback.d r2, AndroidMessage r3, long r4, String r6) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean d() {
            com.yy.hiyo.proto.callback.d r0 = this.d;
            if (r0 != null) goto L5;
            return true;
        L5:
            return r0.d();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((AndroidMessage) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            return this.d.f(r2, r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            return this.d.g(r2);
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.g
        public boolean g0() {
            return this.d.g0();
        }

        @Override // com.yy.hiyo.proto.callback.b
        public void h(com.yy.hiyo.proto.callback.b.a r2) {
            this.d.h(r2);
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return Long.MIN_VALUE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            n((AndroidMessage) r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable RES r2) {
            this.d.e(r2);
        }

        @UiThread
        public void n(@NonNull RES r7, long r8, String r10) {
            if (r.u(r8) == false) goto L16;
            c r0 = this.i;
            monitor-enter(r0);
        L13:
            th = move-exception;
            throw th;
        L7:
            if (c.i(this.i) != null) goto L9;
        L10:
            c.j(this.i, r7);     // Catch: Throwable -> L13
            c r1 = this.i;     // Catch: Throwable -> L13
            r1.g = (REQ) this.f;     // Catch: Throwable -> L13
            c.l(r1, this.g);     // Catch: Throwable -> L13
            c.n(this.i, r8);     // Catch: Throwable -> L13
            c.o(this.i, r10);     // Catch: Throwable -> L13
            c.p(this.i, this.h);     // Catch: Throwable -> L13
        L11:
            monitor-exit(r0);     // Catch: Throwable -> L13
            goto L16
        L9:
            if (c.k(this.i) >= c.m(this.i)) goto L11;
        L16:
            this.i.J();
            this.d.l(r7, r8, r10);
        }
    }

    class d implements Runnable {
        final /* synthetic */ AndroidMessage a;
        final /* synthetic */ c b;

        d(c r1, AndroidMessage r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c r0 = this.b;
            monitor-enter(r0);
        L13:
            th = move-exception;
            throw th;
        L5:
            if (this.a != c.i(this.b)) goto L7;
            c.f(this.b);     // Catch: Throwable -> L13
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L13
            if (com.yy.base.utils.g.e() == false) goto L11;
            m.l(this.b.a, "recycleResponse!", new Object[0]);
        L11:
            c.g(this.b, null);
        }
    }

    public interface e<REQ extends AndroidMessage<REQ, ?>> {
        long a(@Nullable com.yy.hiyo.proto.callback.d r1, f r2);

        void b(c r1, long r2, f r4, REQ r5, REQ r6);

        void c(boolean r1, f r2, int r3, int r4, int r5);
    }

    public interface f<REQ extends AndroidMessage<REQ, ?>> {
        boolean a(REQ r1, REQ r2);

        String h1();

        String methodName();
    }

    public c(e r4) {
        this.a = "";
        this.c = "";
        this.e = new ArrayList(3);
        this.k = "";
        this.n = 0;
        this.o = 0;
        this.p = null;
        this.m = r4;
    }

    private void D(@Nullable final RES r4) {
        List<com.yy.hiyo.proto.callback.d<RES>> r0 = t();
        A();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L24;
        Iterator<com.yy.hiyo.proto.callback.d<RES>> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L25;
        final com.yy.hiyo.proto.callback.d<RES> r2 = r1.next();
        if (r2 == null) goto L8;
        if (r2.g0() == true) goto L13;
        r2.e(r4);
        goto L8
    L13:
        u.W(new com.yy.hiyo.proto.preventduplicater.b(r2, r4));
        goto L8
    L25:
        return;
    }

    private void E(List<com.yy.hiyo.proto.callback.d<RES>> r8, @NonNull final RES r9, final long r10, final String r12) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() <= 0) goto L23;
        Iterator<com.yy.hiyo.proto.callback.d<RES>> r11 = r8.iterator();
    L7:
        if (r11.hasNext() == false) goto L24;
        final com.yy.hiyo.proto.callback.d<RES> r2 = r11.next();
        if (r2 == null) goto L7;
        if (r2.g0() == true) goto L12;
        r2.l(r9, r10, r12);
        goto L7
    L12:
        u.W(new com.yy.hiyo.proto.preventduplicater.a(r2, r9, r10, r12));
        goto L7
    L24:
        return;
    }

    private void K() {
        this.h = null;
        this.i = -1;
        this.j = "";
        this.g = null;
        this.f = -1;
        this.k = "";
    }

    private boolean L(boolean r3, String r4, int r5) {
        List<com.yy.hiyo.proto.callback.d<RES>> r0 = t();
        A();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.size() <= 0) goto L19;
        Iterator<com.yy.hiyo.proto.callback.d<RES>> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L20;
        com.yy.hiyo.proto.callback.d<RES> r2 = r1.next();
        if (r2 == null) goto L8;
        r2.f(r3, r4, r5);
        goto L8
    L20:
        return false;
    L19:
        return false;
    }

    private boolean M(boolean r3) {
        List<com.yy.hiyo.proto.callback.d<RES>> r0 = t();
        A();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.size() <= 0) goto L19;
        Iterator<com.yy.hiyo.proto.callback.d<RES>> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L20;
        com.yy.hiyo.proto.callback.d<RES> r2 = r1.next();
        if (r2 == null) goto L8;
        r2.g(r3);
        goto L8
    L20:
        return false;
    L19:
        return false;
    }

    public static /* synthetic */ void a(com.yy.hiyo.proto.callback.d r0, AndroidMessage r1, long r2, String r4) {
        z(r0, r1, r2, r4);
    }

    public static /* synthetic */ void b(com.yy.hiyo.proto.callback.d r0, AndroidMessage r1) {
        y(r0, r1);
    }

    static /* synthetic */ boolean c(c r0, boolean r1) {
        return r0.M(r1);
    }

    static /* synthetic */ boolean d(c r0, boolean r1, String r2, int r3) {
        return r0.L(r1, r2, r3);
    }

    static /* synthetic */ void e(c r0, List r1, AndroidMessage r2, long r3, String r5) {
        r0.E(r1, r2, r3, r5);
    }

    static /* synthetic */ void f(c r0) {
        r0.K();
    }

    static /* synthetic */ Runnable g(c r0, Runnable r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ void h(c r0, AndroidMessage r1) {
        r0.D(r1);
    }

    static /* synthetic */ AndroidMessage i(c r0) {
        return r0.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ AndroidMessage j(c r0, AndroidMessage r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ long k(c r2) {
        return r2.f;
    }

    static /* synthetic */ long l(c r0, long r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ long m(c r2) {
        return r2.b;
    }

    static /* synthetic */ long n(c r0, long r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ String o(c r0, String r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ String p(c r0, String r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ String q(c r0) {
        return r0.c;
    }

    private int s(String r5, REQ r6, com.yy.hiyo.proto.rpc.a<REQ, RES> r7, f<REQ> r8, long r9, long r11) {
        if (this.h != null) goto L5;
    L33:
        return 3;
    L5:
        if (p1.k(r5, this.k) == false) goto L33;
        if (r11 > 0) goto L10;
        r11 = SystemClock.uptimeMillis();
    L10:
        if (r11 > 0) goto L12;
    L31:
        this.n = 0;
        return 2;
    L12:
        if ((r11 - this.f) >= r9) goto L31;
        if (r8 == null) goto L28;
        if (r6 == null) goto L28;
        REQ r10 = this.g;
        if (r10 == null) goto L28;
        if (r8.a(r10, r6) == false) goto L28;
        if (this.n != 0) goto L23;
        this.o = r11;
    L25:
        int r12 = com.yy.hiyo.proto.callback.c.a + 1;
        com.yy.hiyo.proto.callback.c.a = r12;
        this.n++;
        m.l(this.a, "hit cache:1, happen prevent duplicate num:%d, allRequestNum:%d!", new Object[]{Integer.valueOf(r12), Integer.valueOf(com.yy.hiyo.proto.callback.c.c)});
        return 1;
    L23:
        if ((r11 - this.o) <= 60000) goto L25;
        this.o = r11;
        this.n = 0;
    L28:
        if (com.yy.base.utils.g.e() == false) goto L33;
        m.l(this.a, "hit cache:0, by request params not equal!", new Object[0]);
        return 3;
    }

    private com.yy.hiyo.proto.callback.d<RES> u(String r9, REQ r10, long r11, com.yy.hiyo.proto.callback.d<RES> r13) {
        if (r13 != null) goto L6;
        return null;
    L6:
        return new C2253c(this, r13, r10, r11, r9);
    }

    private int v(String r8, REQ r9, com.yy.hiyo.proto.rpc.a<REQ, RES> r10, f<REQ> r11, long r12, long r14) {
        if (w() == true) goto L5;
    L42:
        return 4;
    L5:
        if (p1.k(r8, this.c) == true) goto L11;
        if (l.E() == false) goto L9;
        m.l(this.a, "hit cache:0, by roomid not equal:%s,%s,class:%s!", new Object[]{r8, this.c, r9.getClass()});
    L9:
        return 3;
    L11:
        if (this.d == null) goto L42;
        if (r14 != (-1)) goto L16;
        r14 = SystemClock.uptimeMillis();
    L16:
        if (r14 != 0) goto L18;
    L38:
        this.n = 0;
        if (l.E() == false) goto L41;
        m.l(this.a, "hit cache:0, has a request is sending, but time out!", new Object[0]);
    L41:
        return 2;
    L18:
        if ((r14 - this.b) > r12) goto L38;
        if (r11 == null) goto L35;
        if (r9 == null) goto L35;
        REQ r13 = this.d;
        if (r13 == null) goto L35;
        if (r11.a(r13, r9) == false) goto L35;
        if (this.n != 0) goto L30;
        this.o = r14;
    L32:
        com.yy.hiyo.proto.callback.c.a++;
        this.n++;
        return 1;
    L30:
        if ((r14 - this.o) <= 60000) goto L32;
        this.o = r14;
        this.n = 0;
    L35:
        if (l.E() == false) goto L37;
        m.l(this.a, "hit cache:0, has a request is sending, but params not equal!", new Object[0]);
    L37:
        return 3;
    }

    private static /* synthetic */ void y(com.yy.hiyo.proto.callback.d r0, AndroidMessage r1) {
        r0.e(r1);
    }

    private static /* synthetic */ void z(com.yy.hiyo.proto.callback.d r0, AndroidMessage r1, long r2, String r4) {
        r0.l(r1, r2, r4);
    }

    protected void A() {
        monitor-enter(this);
        this.d = null;     // Catch: Throwable -> L7
        this.b = 0;     // Catch: Throwable -> L7
        this.c = null;     // Catch: Throwable -> L7
        this.e.clear();     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    protected void B() {
        monitor-enter(this);
        this.b = 0;     // Catch: Throwable -> L7
        K();     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    protected void C() {
        monitor-enter(this);
        this.b = 0;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        if (l.E() == false) goto L15;
        m.l(this.a, "onNetConnected!", new Object[0]);
        return;
    L15:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected void F(REQ r3, com.yy.hiyo.proto.callback.d<RES> r4) {
        monitor-enter(this);
        this.b = SystemClock.uptimeMillis();     // Catch: Throwable -> L7
        this.d = r3;     // Catch: Throwable -> L7
        this.e.add(r4);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        G();
        return;
    L7:
        th = move-exception;
        throw th;
    }

    protected void G() {
    }

    protected void H(long r4) {
        monitor-enter(this);
        this.b = 0;     // Catch: Throwable -> L11
        if (this.h != null) goto L7;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L7:
        if ((r4 - this.f) <= this.l) goto L9;
        K();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    protected void I() {
        monitor-enter(this);
        this.b = 0;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void J() {
        long r0 = this.l;
        if (r0 > 0) goto L5;
        return;
    L5:
        if (this.h == null) goto L12;
        Runnable r2 = this.p;
        if (r2 == null) goto L9;
        u.Y(r2);
    L9:
        d r3 = new d(this, this.h);
        this.p = r3;
        u.X(r3, r0 + 2000);
        return;
    }

    public void N(String r23, REQ r24, com.yy.hiyo.proto.rpc.a<REQ, RES> r25, @Nullable com.yy.hiyo.proto.callback.d<RES> r26, f<REQ> r27, com.yy.hiyo.proto.preventduplicater.e r28) {
        if (r23 != null) goto L5;
        String r13 = "";
    L6:
        e r1 = this.m;
        if (r1 == null) goto L10;
        long r2 = r1.a(r26, r27);
    L9:
        long r14 = r2;
        if (r14 > 0) goto L24;
        if (r28 == null) goto L18;
        r28.a(r13, r24, r25, r26, x());
        return;
    L18:
        if (com.yy.base.utils.g.e() == true) goto L22;
        O(r13, r24, u(r13, r24, SystemClock.uptimeMillis(), r26));
        return;
    L22:
        throw new RuntimeException("");
    L24:
        if (p1.E(this.a) == false) goto L27;
        if (r27 == null) goto L27;
        this.a = "RequestPreventer_Proto_" + r27.h1() + "_" + r27.methodName();
    L27:
        com.yy.hiyo.proto.callback.c.b++;
        if (this.h == null) goto L30;
        long r18 = SystemClock.uptimeMillis();
    L31:
        this.l = r14;
        monitor-enter(this);
        int r3 = s(r13, r24, r25, r27, r14, r18);     // Catch: Throwable -> L97
        if (r3 == 1) goto L39;
        if (r3 == 2) goto L39;
        RES r6 = null;
        String r7 = null;
        REQ r9 = null;
        long r4 = -1;
        long r20 = -1;
    L40:
        monitor-exit(this);     // Catch: Throwable -> L97
        if (r3 != 1) goto L49;
        if (r6 == null) goto L49;
        e r0 = this.m;
        if (r0 == null) goto L46;
        r0.c(false, r27, com.yy.hiyo.proto.callback.c.a, com.yy.hiyo.proto.callback.c.c, this.n);
    L46:
        u.W(new a(this, r26, r6, r20, r7));
        return;
    L49:
        if (r3 != 2) goto L54;
        this.n = 0;
        e r5 = this.m;
        if (r5 == null) goto L55;
        r5.b(this, r4, r27, r9, r24);
    L55:
        monitor-enter(this);
        int r8 = v(r13, r24, r25, r27, r14, r18);     // Catch: Throwable -> L94
        if (r8 != 1) goto L61;
        r(r26);     // Catch: Throwable -> L94
    L63:
        monitor-exit(this);     // Catch: Throwable -> L94
        if (r8 != 1) goto L69;
        e r10 = this.m;
        if (r10 == null) goto L68;
        r10.c(true, r27, com.yy.hiyo.proto.callback.c.a, com.yy.hiyo.proto.callback.c.c, this.n);
    L68:
        m.l(this.a, "hit cache:1, has a request is sending, happen prevent duplicate num:%d, allRequestNum:%d!", new Object[]{Integer.valueOf(com.yy.hiyo.proto.callback.c.a), Integer.valueOf(com.yy.hiyo.proto.callback.c.c)});
        return;
    L69:
        if (r8 == 2) goto L82;
        if (r8 == 3) goto L82;
        com.yy.hiyo.proto.callback.d<RES> r11 = new b(this, r26);
        if (r28 == null) goto L77;
        boolean r12 = x();
        String r15 = r13;
        REQ r16 = r24;
    L87:
        r28.a(r15, r16, r25, r11, r12);
        return;
    L77:
        if (com.yy.base.utils.g.e() == true) goto L80;
        O(r13, r24, r11);
        return;
    L80:
        throw new RuntimeException("");
    L82:
        if (r18 != (-1)) goto L84;
        long r17 = SystemClock.uptimeMillis();
    L85:
        if (r28 == null) goto L89;
        r15 = r13;
        r16 = r24;
        r11 = u(r15, r16, r17, r26);
        r12 = x();
        goto L87
    L89:
        if (com.yy.base.utils.g.e() == true) goto L93;
        O(r13, r24, u(r13, r24, r17, r26));
        return;
    L93:
        throw new RuntimeException("");
    L84:
        r17 = r18;
        goto L85
    L61:
        if (r8 != 4) goto L63;
        this.c = r13;     // Catch: Throwable -> L94
        F(r24, r26);     // Catch: Throwable -> L94
    L94:
        th = move-exception;
        throw th;
    L54:
        m.l(this.a, "hit cache:0, by request params not equal!", new Object[0]);
    L39:
        RES r19 = this.h;     // Catch: Throwable -> L97
        long r21 = this.i;     // Catch: Throwable -> L97
        String r22 = this.j;     // Catch: Throwable -> L97
        long r29 = this.f;     // Catch: Throwable -> L97
        r9 = this.g;     // Catch: Throwable -> L97
        r20 = r21;
        r4 = r29;
        r6 = r19;
        r7 = r22;
    L97:
        th = move-exception;
        throw th;
    L30:
        r18 = -1;
        goto L31
    L10:
        if (r26 == null) goto L12;
        r2 = r26.j();
        goto L9
    L12:
        r2 = com.yy.hiyo.proto.callback.c.b();
        goto L9
    L5:
        r13 = r23;
        goto L6
    }

    protected abstract void O(String r1, REQ r2, @Nullable com.yy.hiyo.proto.callback.d<RES> r3);

    protected void r(com.yy.hiyo.proto.callback.d<RES> r2) {
        monitor-enter(this);
        if (r2 != null) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L6:
        this.e.add(r2);     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    protected List<com.yy.hiyo.proto.callback.d<RES>> t() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(this.e);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean w() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.e.size() <= 0) goto L6;
        boolean r0 = true;
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return r0;
    L6:
        r0 = false;
        goto L7
    }

    protected abstract boolean x();
}
