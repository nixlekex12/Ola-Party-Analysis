package org.chromium.net.impl;

import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.common.ContainerUtils;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNIAdditionalImport;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;
import org.chromium.net.CronetException;
import org.chromium.net.InlineExecutionProhibitedException;
import org.chromium.net.d0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes10.dex */
@JNIAdditionalImport
@JNINamespace
@VisibleForTesting
public final class CronetUrlRequest extends UrlRequestBase {
    private int A;
    private CronetException B;
    private org.chromium.net.impl.d C;
    private j D;

    @GuardedBy
    private Runnable E;
    private final boolean b;

    @GuardedBy
    private long c;

    @GuardedBy
    private boolean d;

    @GuardedBy
    private boolean e;

    @GuardedBy
    private boolean f;
    private final Object g;
    private final CronetUrlRequestContext h;
    private final Executor i;
    private final List<String> j;
    private final x k;
    private final String l;
    private final int m;
    private final int n;
    private String o;
    private final HeadersList p;
    private final Collection<Object> q;
    private final boolean r;
    private final boolean s;
    private final boolean t;
    private final int u;
    private final boolean v;
    private final int w;
    private final v x;
    private CronetUploadDataStream y;
    private n z;

    private static final class HeadersList extends ArrayList<Map.Entry<String, String>> {
        private HeadersList() {
        }

        /* synthetic */ HeadersList(a r1) {
            this();
        }
    }

    class a implements Runnable {
        final /* synthetic */ CronetUrlRequest a;

        a(CronetUrlRequest r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.v(this.a).s();
            Object r0 = CronetUrlRequest.k(this.a);
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L5:
            if (CronetUrlRequest.q(this.a) == false) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L11
            return;
        L8:
            CronetUrlRequest.v(this.a).n(CronetUrlRequest.w(this.a));     // Catch: Throwable -> L11
            CronetUrlRequest.x(this.a);     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
        }
    }

    class b implements Runnable {
        final /* synthetic */ n a;
        final /* synthetic */ String b;
        final /* synthetic */ CronetUrlRequest c;

        b(CronetUrlRequest r1, n r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.y();
            Object r0 = CronetUrlRequest.k(this.c);
            monitor-enter(r0);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (CronetUrlRequest.q(this.c) == false) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L15
            return;
        L8:
            CronetUrlRequest.l(this.c, true);     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            CronetUrlRequest.t(this.c).d(this.c, this.a, this.b);     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            CronetUrlRequest.u(this.c, e);
        }
    }

    class c implements Runnable {
        final /* synthetic */ CronetUrlRequest a;

        c(CronetUrlRequest r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.y();
            Object r0 = CronetUrlRequest.k(this.a);
            monitor-enter(r0);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (CronetUrlRequest.q(this.a) == false) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L15
            return;
        L8:
            CronetUrlRequest.r(this.a, true);     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            x r1 = CronetUrlRequest.t(this.a);     // Catch: Exception -> L12
            CronetUrlRequest r2 = this.a;     // Catch: Exception -> L12
            r1.e(r2, CronetUrlRequest.s(r2));     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            CronetUrlRequest.u(this.a, e);
        }
    }

    class d implements Runnable {
        final /* synthetic */ CronetUrlRequest a;

        d(CronetUrlRequest r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = CronetUrlRequest.k(this.a);
            monitor-enter(r0);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (CronetUrlRequest.q(this.a) == false) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L15
            return;
        L8:
            CronetUrlRequest.m(this.a, 0);     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            x r1 = CronetUrlRequest.t(this.a);     // Catch: Exception -> L12
            CronetUrlRequest r2 = this.a;     // Catch: Exception -> L12
            r1.f(r2, CronetUrlRequest.s(r2));     // Catch: Exception -> L12
            CronetUrlRequest.n(this.a);     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception in onSucceeded method", new Object[]{e});
        }
    }

    class e implements Runnable {
        final /* synthetic */ CronetUrlRequest a;

        e(CronetUrlRequest r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            x r0 = CronetUrlRequest.t(this.a);     // Catch: Exception -> L4
            CronetUrlRequest r1 = this.a;     // Catch: Exception -> L4
            r0.a(r1, CronetUrlRequest.s(r1));     // Catch: Exception -> L4
            CronetUrlRequest.n(this.a);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception in onCanceled method", new Object[]{e});
        }
    }

    class f implements Runnable {
        final /* synthetic */ VersionSafeCallbacks$UrlRequestStatusListener a;
        final /* synthetic */ int b;
        final /* synthetic */ CronetUrlRequest c;

        f(CronetUrlRequest r1, VersionSafeCallbacks$UrlRequestStatusListener r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(UrlRequestBase.h(this.b));
        }
    }

    class g implements Runnable {
        final /* synthetic */ CronetUrlRequest a;

        g(CronetUrlRequest r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            x r0 = CronetUrlRequest.t(this.a);     // Catch: Exception -> L4
            CronetUrlRequest r1 = this.a;     // Catch: Exception -> L4
            r0.b(r1, CronetUrlRequest.s(r1), CronetUrlRequest.o(this.a));     // Catch: Exception -> L4
            CronetUrlRequest.n(this.a);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception in onFailed method", new Object[]{e});
        }
    }

    class h implements Runnable {
        final /* synthetic */ org.chromium.net.x a;
        final /* synthetic */ CronetUrlRequest b;

        h(CronetUrlRequest r1, org.chromium.net.x r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.p(this.b).b(this.a);
        }
    }

    interface i {
        @NativeClassQualifiedName
        boolean a(long r1, CronetUrlRequest r3, String r4);

        @NativeClassQualifiedName
        boolean b(long r1, CronetUrlRequest r3, String r4, String r5);

        @NativeClassQualifiedName
        void c(long r1, CronetUrlRequest r3);

        long d(CronetUrlRequest r1, long r2, String r4, int r5, boolean r6, boolean r7, boolean r8, boolean r9, int r10, boolean r11, int r12, int r13);

        @NativeClassQualifiedName
        void e(long r1, CronetUrlRequest r3, boolean r4);

        @NativeClassQualifiedName
        boolean f(long r1, CronetUrlRequest r3, ByteBuffer r4, int r5, int r6);

        @NativeClassQualifiedName
        void g(long r1, CronetUrlRequest r3);
    }

    private final class j implements Runnable {
        ByteBuffer a;
        final /* synthetic */ CronetUrlRequest b;

        private j(CronetUrlRequest r1) {
            this.b = r1;
        }

        /* synthetic */ j(CronetUrlRequest r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.y();
            ByteBuffer r0 = this.a;
            this.a = null;
            Object r1 = CronetUrlRequest.k(this.b);     // Catch: Exception -> L16
            monitor-enter(r1);     // Catch: Exception -> L16
        L13:
            th = move-exception;
            throw th;     // Catch: Exception -> L16
        L6:
            if (CronetUrlRequest.q(this.b) == false) goto L9;
            monitor-exit(r1);     // Catch: Throwable -> L13
            return;
        L9:
            CronetUrlRequest.r(this.b, true);     // Catch: Throwable -> L13
            monitor-exit(r1);     // Catch: Throwable -> L13
            x r2 = CronetUrlRequest.t(this.b);     // Catch: Exception -> L16
            CronetUrlRequest r3 = this.b;     // Catch: Exception -> L16
            r2.c(r3, CronetUrlRequest.s(r3), r0);     // Catch: Exception -> L16
            return;
        L16:
            e = move-exception;
            CronetUrlRequest.u(this.b, e);
        }
    }

    static {
    }

    /* JADX WARN: Multi-variable type inference failed */
    CronetUrlRequest(CronetUrlRequestContext r9, String r10, int r11, d0.b r12, Executor r13, Collection<Object> r14, boolean r15, boolean r16, boolean r17, boolean r18, int r19, boolean r20, int r21, org.chromium.net.x.a r22, int r23) {
        this.g = new Object();
        ArrayList r5 = new ArrayList();
        this.j = r5;
        v r7 = null;
        this.p = new HeadersList(0 == true ? 1 : 0);
        if (r10 == null) goto L16;
        if (r12 == null) goto L14;
        if (r13 == null) goto L12;
        this.b = r17;
        this.h = r9;
        this.l = r10;
        r5.add(r10);
        this.m = B(r11);
        this.k = new x(r12);
        this.i = r13;
        this.q = r14;
        this.r = r15;
        this.s = r16;
        this.t = r18;
        this.u = r19;
        this.v = r20;
        this.w = r21;
        if (r22 == null) goto L9;
        r7 = new v(r22);
    L9:
        this.x = r7;
        this.n = A(r23);
        return;
    L12:
        throw new NullPointerException("Executor is required");
    L14:
        throw new NullPointerException("Listener is required");
    L16:
        throw new NullPointerException("URL is required");
    }

    private static int A(int r1) {
        int r0 = 1;
        if (r1 == 1) goto L8;
        r0 = 2;
        if (r1 == 2) goto L8;
        return 0;
    L8:
        return r0;
    }

    private static int B(int r2) {
        if (r2 != 0) goto L5;
        return 1;
    L5:
        if (r2 == 1) goto L14;
        if (r2 != 2) goto L8;
        return 3;
    L8:
        if (r2 == 4) goto L10;
        return 4;
    L10:
        return 5;
    L14:
        return 2;
    }

    @GuardedBy
    private void C(int r7) {
        this.A = r7;
        if (this.c != 0) goto L5;
        return;
    L5:
        this.h.w();
        i r0 = org.chromium.net.impl.g.h();
        long r4 = this.c;
        if (r7 != 2) goto L8;
        boolean r8 = true;
    L9:
        r0.e(r4, this, r8);
        this.c = 0;
        return;
    L8:
        r8 = false;
        goto L9
    }

    private void D(CronetException r3) {
        Object r0 = this.g;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (E() == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        this.B = r3;     // Catch: Throwable -> L11
        C(1);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    @GuardedBy
    private boolean E() {
        if (this.d == true) goto L5;
    L7:
        return false;
    L5:
        if (this.c != 0) goto L7;
        return true;
    }

    private int F(int r4) {
        switch(r4) {
            case 1: goto L25;
            case 2: goto L23;
            case 3: goto L21;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L15;
            case 7: goto L13;
            case 8: goto L11;
            case 9: goto L9;
            case 10: goto L7;
            case 11: goto L5;
            default: goto L3;
        };
    L3:
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Unknown error code: " + r4, new Object[0]);
        return r4;
    L5:
        return 11;
    L7:
        return 10;
    L9:
        return 9;
    L11:
        return 8;
    L13:
        return 7;
    L15:
        return 6;
    L17:
        return 5;
    L19:
        return 4;
    L21:
        return 3;
    L23:
        return 2;
    L25:
        return 1;
    }

    private void G() {
        if (this.C == null) goto L6;
        H();
        return;
    }

    private void H() {
        RequestFinishedInfoImpl r8 = new RequestFinishedInfoImpl(this.l, this.q, this.C, this.A, this.z, this.B, d());
        this.h.B(r8);
        v r0 = this.x;
        if (r0 == null) goto L11;
        r0.a().execute(new h(this, r8));     // Catch: RejectedExecutionException -> L6
        return;
    L6:
        e = move-exception;
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception posting task to executor", new Object[]{e});
        return;
    }

    private void I(Exception r5) {
        CallbackExceptionImpl r0 = new CallbackExceptionImpl("Exception received from UrlRequest.Callback", r5);
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception in CalledByNative method", new Object[]{r5});
        D(r0);
    }

    private void K(Runnable r4) {
        this.i.execute(r4);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception posting task to executor", new Object[]{e});
        D(new CronetExceptionImpl("Exception posting task to executor", e));
    }

    private n L(int r13, String r14, String[] r15, boolean r16, String r17, String r18, long r19) {
        HeadersList r4 = new HeadersList(null);
        int r1 = 0;
    L4:
        if (r1 >= r15.length) goto L7;
        r4.add(new AbstractMap.SimpleImmutableEntry(r15[r1], r15[r1 + 1]));
        r1 = r1 + 2;
        goto L4
    L7:
        return new n(new ArrayList(this.j), r13, r14, r4, r16, r17, r18, r19);
    }

    @GuardedBy
    private void M() {
        org.chromium.net.impl.g.h().c(this.c, this);
    }

    static /* synthetic */ Object k(CronetUrlRequest r0) {
        return r0.g;
    }

    static /* synthetic */ boolean l(CronetUrlRequest r0, boolean r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ void m(CronetUrlRequest r0, int r1) {
        r0.C(r1);
    }

    static /* synthetic */ void n(CronetUrlRequest r0) {
        r0.G();
    }

    static /* synthetic */ CronetException o(CronetUrlRequest r0) {
        return r0.B;
    }

    @CalledByNative
    private void onCanceled() {
        K(new e(this));
    }

    @CalledByNative
    private void onError(int r2, int r3, int r4, String r5, long r6, String r8) {
        n r0 = this.z;
        if (r0 == null) goto L6;
        r0.l(r6);
        this.z.m(r8);
    L6:
        if (r2 != 10) goto L8;
    L11:
        D(new QuicExceptionImpl("Exception in CronetUrlRequest: " + r5, r2, r3, r4));
        return;
    L8:
        if (r2 == 3) goto L11;
        D(new NetworkExceptionImpl("Exception in CronetUrlRequest: " + r5, F(r2), r3));
    }

    @CalledByNative
    private void onMetricsCollected(long r37, long r39, long r41, long r43, long r45, long r47, long r49, long r51, long r53, long r55, long r57, long r59, long r61, boolean r63, long r64, long r66, String r68) {
        Object r2 = this.g;
        monitor-enter(r2);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.C != null) goto L10;
        this.C = new org.chromium.net.impl.d(r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r64, r66, r68);     // Catch: Throwable -> L11
        monitor-exit(r2);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalStateException("Metrics collection should only happen once.");     // Catch: Throwable -> L11
    }

    @CalledByNative
    private void onNativeAdapterDestroyed() {
        Object r0 = this.g;
        monitor-enter(r0);
        Runnable r1 = this.E;     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        r1.run();     // Catch: Throwable -> L18
    L8:
        if (this.B != null) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L18
        this.i.execute(new g(this));     // Catch: RejectedExecutionException -> L15
        return;
    L15:
        e = move-exception;
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception posting task to executor", new Object[]{e});
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private void onReadCompleted(ByteBuffer r2, int r3, int r4, int r5, long r6, String r8) {
        this.z.l(r6);
        this.z.m(r8);
        a r7 = null;
        if (r2.position() == r4) goto L5;
    L12:
        D(new CronetExceptionImpl("ByteBuffer modified externally during read", null));
        return;
    L5:
        if (r2.limit() != r5) goto L12;
        if (this.D != null) goto L10;
        this.D = new j(this, r7);
    L10:
        r2.position(r4 + r3);
        j r9 = this.D;
        r9.a = r2;
        K(r9);
    }

    @CalledByNative
    private void onRedirectReceived(String r12, int r13, String r14, String[] r15, boolean r16, String r17, String r18, long r19, String r21) {
        n r0 = L(r13, r14, r15, r16, r17, r18, r19);
        r0.m(r21);
        this.j.add(r12);
        K(new b(this, r0, r12));
    }

    @CalledByNative
    private void onResponseStarted(int r1, String r2, String[] r3, boolean r4, String r5, String r6, long r7, String r9) {
        n r8 = L(r1, r2, r3, r4, r5, r6, r7);
        this.z = r8;
        r8.m(r9);
        K(new c(this));
    }

    @CalledByNative
    private void onStatus(VersionSafeCallbacks$UrlRequestStatusListener r2, int r3) {
        K(new f(this, r2, r3));
    }

    @CalledByNative
    private void onSucceeded(long r2, String r4) {
        this.z.l(r2);
        this.z.m(r4);
        K(new d(this));
    }

    static /* synthetic */ v p(CronetUrlRequest r0) {
        return r0.x;
    }

    static /* synthetic */ boolean q(CronetUrlRequest r0) {
        return r0.E();
    }

    static /* synthetic */ boolean r(CronetUrlRequest r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ n s(CronetUrlRequest r0) {
        return r0.z;
    }

    static /* synthetic */ x t(CronetUrlRequest r0) {
        return r0.k;
    }

    static /* synthetic */ void u(CronetUrlRequest r0, Exception r1) {
        r0.I(r1);
    }

    static /* synthetic */ CronetUploadDataStream v(CronetUrlRequest r0) {
        return r0.y;
    }

    static /* synthetic */ long w(CronetUrlRequest r2) {
        return r2.c;
    }

    static /* synthetic */ void x(CronetUrlRequest r0) {
        r0.M();
    }

    private void z() {
        Object r0 = this.g;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.d == true) goto L11;
        if (E() == true) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L11:
        throw new IllegalStateException("Request is already started.");     // Catch: Throwable -> L12
    }

    void J(Throwable r5) {
        CallbackExceptionImpl r0 = new CallbackExceptionImpl("Exception received from UploadDataProvider", r5);
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception in upload method", new Object[]{r5});
        D(r0);
    }

    @Override // org.chromium.net.d0
    public void a() {
        Object r0 = this.g;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (E() == false) goto L7;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L7:
        if (this.d == false) goto L12;
        C(2);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // org.chromium.net.d0
    public void b() {
        Object r0 = this.g;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (E() == false) goto L7;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L7:
        if (this.d == false) goto L12;
        C(3);     // Catch: Throwable -> L14
        H();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // org.chromium.net.d0
    public void c() {
        Object r0 = this.g;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.e == false) goto L14;
        this.e = false;     // Catch: Throwable -> L15
        if (E() == false) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L10:
        org.chromium.net.impl.g.h().g(this.c, this);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L14:
        throw new IllegalStateException("No redirect to follow.");     // Catch: Throwable -> L15
    }

    @Override // org.chromium.net.d0
    public void e(ByteBuffer r9) {
        l.b(r9);
        l.a(r9);
        Object r0 = this.g;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.f == false) goto L17;
        this.f = false;     // Catch: Throwable -> L18
        if (E() == false) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L11:
        if (org.chromium.net.impl.g.h().f(this.c, this, r9, r9.position(), r9.limit()) == false) goto L14;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L14:
        this.f = true;     // Catch: Throwable -> L18
        throw new IllegalArgumentException("Unable to call native read");     // Catch: Throwable -> L18
    L17:
        throw new IllegalStateException("Unexpected read attempt.");     // Catch: Throwable -> L18
    }

    @Override // org.chromium.net.d0
    public void f() {
        Object r14 = this.g;
        monitor-enter(r14);
        z();     // Catch: Throwable -> L57
        i r1 = org.chromium.net.impl.g.h();     // Catch: RuntimeException -> L52 Throwable -> L57
        long r3 = this.h.q();     // Catch: RuntimeException -> L52 Throwable -> L57
        String r5 = this.l;     // Catch: RuntimeException -> L52 Throwable -> L57
        int r6 = this.m;     // Catch: RuntimeException -> L52 Throwable -> L57
        boolean r7 = this.r;     // Catch: RuntimeException -> L52 Throwable -> L57
        boolean r8 = this.s;     // Catch: RuntimeException -> L52 Throwable -> L57
        if (this.h.s() == false) goto L9;
    L12:
        boolean r9 = true;
    L13:
    L67:
        this.c = r1.d(this, r3, r5, r6, r7, r8, r9, this.t, this.u, this.v, this.w, this.n);     // Catch: RuntimeException -> L50 Throwable -> L61
        this.h.x();     // Catch: RuntimeException -> L50 Throwable -> L61
        if (this.o != null) goto L18;
    L22:
        Iterator<Map.Entry<String, String>> r0 = this.p.iterator();     // Catch: RuntimeException -> L50 Throwable -> L61
        boolean r13 = false;
    L24:
        if (r0.hasNext() == false) goto L35;
        Map.Entry<String, String> r10 = r0.next();     // Catch: RuntimeException -> L50 Throwable -> L61
        if (r10.getKey().equalsIgnoreCase("Content-Type") == false) goto L31;
        if (r10.getValue().isEmpty() == true) goto L31;
        r13 = true;
    L31:
        if (org.chromium.net.impl.g.h().b(this.c, this, r10.getKey(), r10.getValue()) == true) goto L24;
        throw new IllegalArgumentException("Invalid header " + r10.getKey() + ContainerUtils.KEY_VALUE_DELIMITER + r10.getValue());     // Catch: RuntimeException -> L50 Throwable -> L61
    L35:
        CronetUploadDataStream r2 = this.y;     // Catch: RuntimeException -> L50 Throwable -> L61
        if (r2 == null) goto L47;
        int r4 = 1;
        if (r13 == false) goto L45;
        this.d = true;     // Catch: RuntimeException -> L42 Throwable -> L61
        r2.u(new a(this));     // Catch: RuntimeException -> L42 Throwable -> L61
        monitor-exit(r14);     // Catch: Throwable -> L61
        return;
    L45:
        throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");     // Catch: RuntimeException -> L42 Throwable -> L61
    L42:
        e = e;
    L55:
        C(r4);     // Catch: Throwable -> L61
        throw e;     // Catch: Throwable -> L61
    L47:
        this.d = true;     // Catch: Throwable -> L61
        M();     // Catch: Throwable -> L61
        monitor-exit(r14);     // Catch: Throwable -> L61
        return;
    L18:
        if (org.chromium.net.impl.g.h().a(this.c, this, this.o) == true) goto L22;
        throw new IllegalArgumentException("Invalid http method " + this.o);     // Catch: RuntimeException -> L50 Throwable -> L61
    L50:
        e = e;
    L54:
        r4 = 1;
        goto L55
    L9:
        if (this.x != null) goto L12;
        r9 = false;
    L52:
        e = e;
    L61:
        th = th;
    L59:
        monitor-exit(r14);     // Catch: Throwable -> L61
        throw th;
    L57:
        th = th;
        goto L59
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void g(String r3, String r4) {
        z();
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        this.p.add(new AbstractMap.SimpleImmutableEntry(r3, r4));
        return;
    L8:
        throw new NullPointerException("Invalid header value.");
    L10:
        throw new NullPointerException("Invalid header name.");
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void i(String r2) {
        z();
        if (r2 == null) goto L7;
        this.o = r2;
        return;
    L7:
        throw new NullPointerException("Method is required.");
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void j(z r2, Executor r3) {
        if (r2 == null) goto L9;
        if (this.o != null) goto L6;
        this.o = "POST";
    L6:
        this.y = new CronetUploadDataStream(r2, r3, this);
        return;
    L9:
        throw new NullPointerException("Invalid UploadDataProvider.");
    }

    void y() {
        if (this.b == false) goto L5;
        return;
    L5:
        if (this.h.v(Thread.currentThread()) == true) goto L8;
        return;
    L8:
        throw new InlineExecutionProhibitedException();
    }
}
