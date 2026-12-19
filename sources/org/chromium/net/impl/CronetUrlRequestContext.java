package org.chromium.net.impl;

import android.os.ConditionVariable;
import androidx.annotation.VisibleForTesting;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;
import org.chromium.base.annotations.UsedByReflection;
import org.chromium.net.d0;
import org.chromium.net.f0;

/* JADX INFO: loaded from: classes10.dex */
@UsedByReflection
@JNINamespace
@VisibleForTesting
public class CronetUrlRequestContext extends CronetEngineBase {

    @GuardedBy
    private static final HashSet<String> A = null;
    static final String z = "CronetUrlRequestContext";
    private final Object b;
    private final ConditionVariable c;
    private final AtomicInteger d;

    @GuardedBy
    private long e;
    private Thread f;
    private final boolean g;
    private final Object h;
    private final Object i;

    @GuardedBy
    private int j;

    @GuardedBy
    private int k;

    @GuardedBy
    private int l;

    @GuardedBy
    private int m;

    @GuardedBy
    private final org.chromium.base.k<s> n;

    @GuardedBy
    private final org.chromium.base.k<t> o;

    @GuardedBy
    private final org.chromium.base.k<u> p;

    @GuardedBy
    private final Map<org.chromium.net.x.a, v> q;
    private volatile ConditionVariable r;
    private final String s;
    private final AtomicBoolean t;
    private org.chromium.net.i u;
    private int v;
    private final int w;
    private org.chromium.net.j x;
    private CronetHostVerifier y;

    class a implements org.chromium.net.i {
        final /* synthetic */ CronetUrlRequestContext a;

        a(CronetUrlRequestContext r1) {
            this.a = r1;
        }

        @Override // org.chromium.net.i
        public List<InetAddress> resolve(String r1) {
            return Collections.emptyList();
        }
    }

    class b implements Runnable {
        final /* synthetic */ CronetUrlRequestContext a;

        b(CronetUrlRequestContext r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetLibraryLoader.b();
            Object r0 = CronetUrlRequestContext.j(this.a);
            monitor-enter(r0);
            org.chromium.net.impl.f.j().e(CronetUrlRequestContext.k(this.a), this.a);     // Catch: Throwable -> L7
            CronetUrlRequestContext.l(this.a, "cronet url request context call init");     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    class c implements Runnable {
        final /* synthetic */ s a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ CronetUrlRequestContext f;

        c(CronetUrlRequestContext r1, s r2, int r3, long r4, int r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b, this.c, this.d);
        }
    }

    class d implements Runnable {
        final /* synthetic */ t a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ CronetUrlRequestContext f;

        d(CronetUrlRequestContext r1, t r2, int r3, long r4, int r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b, this.c, this.d);
        }
    }

    class e implements Runnable {
        final /* synthetic */ v a;
        final /* synthetic */ org.chromium.net.x b;
        final /* synthetic */ CronetUrlRequestContext c;

        e(CronetUrlRequestContext r1, v r2, org.chromium.net.x r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    interface f {
        long a(long r1);

        @NativeClassQualifiedName
        void b(long r1, CronetUrlRequestContext r3, boolean r4);

        void c(long r1, String r3, byte[][] r4, boolean r5, long r6);

        @NativeClassQualifiedName
        void d(long r1, CronetUrlRequestContext r3, String r4, String r5);

        @NativeClassQualifiedName
        void e(long r1, CronetUrlRequestContext r3);

        @NativeClassQualifiedName
        void f(long r1, CronetUrlRequestContext r3, int r4, String[] r5);

        void g(long r1, String r3, int r4, int r5);

        long h(String r1, String r2, boolean r3, String r4, boolean r5, boolean r6, boolean r7, int r8, long r9, String r11, boolean r12, long r13, boolean r15, boolean r16, int r17, int r18, int r19);

        int i(int r1);
    }

    static {
        A = new HashSet();
    }

    @UsedByReflection
    public CronetUrlRequestContext(CronetEngineBuilderImpl r6) {
        Object r0 = new Object();
        this.b = r0;
        this.c = new ConditionVariable(false);
        this.d = new AtomicInteger(0);
        this.h = new Object();
        this.i = new Object();
        this.j = 0;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = new org.chromium.base.k();
        this.o = new org.chromium.base.k();
        this.p = new org.chromium.base.k();
        this.q = new HashMap();
        this.t = new AtomicBoolean(false);
        this.u = new a(this);
        this.v = 3;
        this.g = r6.networkQualityEstimatorEnabled();
        CronetLibraryLoader.a(r6.getContext(), r6);
        this.x = r6.getTrustHostVerifier();
        this.u = r6.getHostResolver();
        this.v = r6.getLogLevel();
        this.w = r6.getWebSocketBuffer();
        org.chromium.net.impl.f.j().i(p());
        if (r6.httpCacheMode() != 1) goto L16;
        String r1 = r6.storagePath();
        this.s = r1;
        HashSet<String> r2 = A;
        monitor-enter(r2);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (r2.add(r1) == false) goto L11;
        monitor-exit(r2);     // Catch: Throwable -> L14
    L17:
        monitor-enter(r0);
        long r3 = org.chromium.net.impl.f.j().a(o(r6));     // Catch: Throwable -> L25
        this.e = r3;     // Catch: Throwable -> L25
        if (r3 == 0) goto L24;
        monitor-exit(r0);     // Catch: Throwable -> L25
        CronetLibraryLoader.d(new b(this));
        return;
    L24:
        throw new NullPointerException("Context Adapter creation failed.");     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L11:
        throw new IllegalStateException("Disk cache storage path already in use");     // Catch: Throwable -> L14
    L16:
        this.s = null;
        goto L17
    }

    private void A(String r4, Throwable r5) {
        if (u() == false) goto L6;
        org.chromium.base.h.a(z, r4, new Object[]{r5});
        return;
    }

    @CalledByNative
    private void initNetworkThread() {
        z("init network thread");
        this.f = Thread.currentThread();
        this.c.open();
        Thread.currentThread().setName(com.yy.base.taskexecutor.hook.f.f("ChromiumNet", "\u200borg.chromium.net.impl.CronetUrlRequestContext"));
        this.t.set(true);
        Object r0 = this.b;
        monitor-enter(r0);
        Iterator<u> r1 = this.p.iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().onFinish();     // Catch: Throwable -> L11
        goto L6
    L8:
        this.p.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ Object j(CronetUrlRequestContext r0) {
        return r0.b;
    }

    static /* synthetic */ long k(CronetUrlRequestContext r2) {
        return r2.e;
    }

    static /* synthetic */ void l(CronetUrlRequestContext r0, String r1) {
        r0.z(r1);
    }

    @GuardedBy
    private void n() throws IllegalStateException {
        if (t() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Engine is shut down.");
    }

    @VisibleForTesting
    public static long o(CronetEngineBuilderImpl r28) {
        int r0 = r28.getConnectTimeout();
        int r19 = r0 * 2;
        long r1 = org.chromium.net.impl.f.j().h(r28.getUserAgent(), r28.storagePath(), r28.quicEnabled(), r28.getDefaultQuicUserAgentId(), r28.http2Enabled(), r28.brotliEnabled(), r28.cacheDisabled(), r28.httpCacheMode(), r28.httpCacheMaxSize(), r28.experimentalOptions(), r28.isTrustAllCert(), r28.mockCertVerifier(), r28.networkQualityEstimatorEnabled(), r28.publicKeyPinningBypassForLocalTrustAnchorsEnabled(), r28.threadPriority(10), r0, r19);
        Iterator<CronetEngineBuilderImpl.b> r2 = r28.quicHints().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        CronetEngineBuilderImpl.b r3 = r2.next();
        org.chromium.net.impl.f.j().g(r1, r3.a, r3.b, r3.c);
        goto L4
    L6:
        Iterator<CronetEngineBuilderImpl.a> r4 = r28.publicKeyPins().iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        CronetEngineBuilderImpl.a r5 = r4.next();
        org.chromium.net.impl.f.j().c(r1, r5.a, r5.b, r5.c, r5.d.getTime());
        goto L8
    L10:
        return r1;
    }

    @CalledByNative
    private void onEffectiveConnectionTypeChanged(int r2) {
        Object r0 = this.h;
        monitor-enter(r0);
        this.j = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private void onRTTOrThroughputEstimatesComputed(int r2, int r3, int r4) {
        Object r0 = this.h;
        monitor-enter(r0);
        this.k = r2;     // Catch: Throwable -> L7
        this.l = r3;     // Catch: Throwable -> L7
        this.m = r4;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private void onRttObservation(int r12, long r13, int r15) {
        Object r0 = this.h;
        monitor-enter(r0);
        Iterator<s> r1 = this.n.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        s r2 = r1.next();     // Catch: Throwable -> L10
        c r10 = new c(this, r2, r12, r13, r15);     // Catch: Throwable -> L10
        y(r2.a(), r10);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private void onThroughputObservation(int r12, long r13, int r15) {
        Object r0 = this.h;
        monitor-enter(r0);
        Iterator<t> r1 = this.o.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        t r2 = r1.next();     // Catch: Throwable -> L10
        d r10 = new d(this, r2, r12, r13, r15);     // Catch: Throwable -> L10
        y(r2.a(), r10);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private String[] r(String r7) {
        z("handle host resolve: " + r7);
        org.chromium.net.i r0 = this.u;
        String[] r3 = null;
        if (r0 != null) goto L18;
    L15:
        if (r3 == null) goto L17;
        return r3;
    L17:
        return new String[0];
    L18:
        List<InetAddress> r1 = r0.resolve(r7);     // Catch: Exception -> L13
        if (r1 == null) goto L15;
        if (r1.size() <= 0) goto L15;
        r3 = new String[r1.size()];     // Catch: Exception -> L13
        int r4 = 0;
    L10:
        if (r4 >= r1.size()) goto L15;
        r3[r4] = r1.get(r4).getHostAddress().toString();     // Catch: Exception -> L13
        r4 = r4 + 1;
    L13:
        e = move-exception;
        A("handle host resolve: " + r7 + " fail", e);
        goto L15
    }

    @GuardedBy
    private boolean t() {
        if (this.e == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private static void y(Executor r2, Runnable r3) {
        r2.execute(r3);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        org.chromium.base.h.a(z, "Exception posting task to executor", new Object[]{e});
    }

    private void z(String r1) {
        u();
    }

    void B(org.chromium.net.x r4) {
        Object r0 = this.i;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.q.isEmpty() == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L8:
        ArrayList r1 = new ArrayList(this.q.values());     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        Iterator r2 = r1.iterator();
    L12:
        if (r2.hasNext() == false) goto L14;
        v r3 = (v) r2.next();
        e r5 = new e(this, r3, r4);
        y(r3.a(), r5);
        goto L12
    }

    @Override // org.chromium.net.d
    public void b(String r2) {
        c("", r2);
    }

    @Override // org.chromium.net.d
    public void c(String r7, String r8) {
        if (r7 != null) goto L4;
        r7 = "";
    L4:
        String r4 = r7;
        if (r8 != null) goto L7;
        r8 = "no reason";
    L7:
        String r5 = r8;
        Object r9 = this.b;
        monitor-enter(r9);
        n();     // Catch: Throwable -> L12
        org.chromium.net.impl.f.j().d(this.e, this, r4, r5);     // Catch: Throwable -> L12
        monitor-exit(r9);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.d
    public f0 d(String r10, f0.a r11, List<String> r12, Map<String, String> r13) {
        Object r0 = this.b;
        monitor-enter(r0);
        n();     // Catch: Throwable -> L7
        CronetWebSocket r8 = new CronetWebSocket(this, r10, r12, r13, this.w, r11);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r8;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.impl.CronetEngineBase, org.chromium.net.g, org.chromium.net.d
    public /* bridge */ /* synthetic */ d0.a e(String r1, d0.b r2, Executor r3) {
        return super.h(r1, r2, r3);
    }

    @Override // org.chromium.net.d
    public void f(int r8, String[] r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.length == 0) goto L17;
        Object r0 = this.b;
        monitor-enter(r0);
        n();     // Catch: Throwable -> L11
        org.chromium.net.impl.f.j().f(this.e, this, Math.max(1, r8), r9);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.g
    public void g(org.chromium.net.o r7) {
        if (this.g == false) goto L23;
        Object r0 = this.h;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L7:
        if (this.n.isEmpty() == false) goto L16;
        Object r1 = this.b;     // Catch: Throwable -> L19
        monitor-enter(r1);     // Catch: Throwable -> L19
        n();     // Catch: Throwable -> L13
        org.chromium.net.impl.f.j().b(this.e, this, true);     // Catch: Throwable -> L13
        monitor-exit(r1);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L16:
        this.n.e(new s(r7));     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L23:
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // org.chromium.net.impl.CronetEngineBase
    public UrlRequestBase i(String r19, d0.b r20, Executor r21, int r22, Collection<Object> r23, boolean r24, boolean r25, boolean r26, boolean r27, int r28, boolean r29, int r30, org.chromium.net.x.a r31, int r32) {
        Object r14 = this.b;
        monitor-enter(r14);
        n();     // Catch: Throwable -> L9
        CronetUrlRequest r0 = new CronetUrlRequest(this, r19, r22, r20, r21, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32);     // Catch: Throwable -> L13
        monitor-exit(r14);     // Catch: Throwable -> L13
        return r0;
    L9:
        th = th;
    L11:
        monitor-exit(r14);     // Catch: Throwable -> L13
        throw th;
    L13:
        th = th;
        goto L11
    }

    public void m(org.chromium.net.g.b r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.t.get() == false) goto L7;
        new u(r4).onFinish();
        return;
    L7:
        Object r0 = this.b;
        monitor-enter(r0);
        this.p.e(new u(r4));     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    public long onHostCertVerifier() {
        org.chromium.net.j r0 = this.x;
        if (r0 == null) goto L6;
        CronetHostVerifier r1 = new CronetHostVerifier(r0);
        this.y = r1;
        return CronetHostVerifier.b(r1);
    L6:
        return 0;
    }

    @CalledByNative
    public String[] onHostResolve(String r1) {
        return r(r1);
    }

    public int p() {
        return this.v;
    }

    @VisibleForTesting
    public long q() {
        Object r0 = this.b;
        monitor-enter(r0);
        n();     // Catch: Throwable -> L7
        long r1 = this.e;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    boolean s() {
        Object r0 = this.i;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.q.isEmpty() == true) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @CalledByNative
    public void stopNetLogCompleted() {
        this.r.open();
    }

    public boolean u() {
        if (p() == 3) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean v(Thread r2) {
        if (r2 != this.f) goto L5;
        return true;
    L5:
        return false;
    }

    void w() {
        this.d.decrementAndGet();
    }

    void x() {
        this.d.incrementAndGet();
    }
}
