package org.chromium.net.impl;

import androidx.annotation.VisibleForTesting;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;
import org.chromium.net.CronetException;
import org.chromium.net.e0;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@VisibleForTesting
public class CronetBidirectionalStream extends org.chromium.net.f {
    private final CronetUrlRequestContext a;
    private final Executor b;
    private final String c;
    private final String d;
    private final Collection<Object> e;
    private CronetException f;
    private final Object g;

    @GuardedBy
    private LinkedList<ByteBuffer> h;

    @GuardedBy
    private LinkedList<ByteBuffer> i;

    @GuardedBy
    private boolean j;

    @GuardedBy
    private boolean k;

    @GuardedBy
    private org.chromium.net.x.b l;

    @GuardedBy
    private long m;

    @GuardedBy
    private int n;

    @GuardedBy
    private int o;
    private n p;
    private Runnable q;

    @Retention(RetentionPolicy.SOURCE)
    private @interface State {
    }

    class a implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ CronetBidirectionalStream b;

        a(CronetBidirectionalStream r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = CronetBidirectionalStream.a(this.b);
            monitor-enter(r0);
        L20:
            th = move-exception;
            throw th;
        L5:
            if (CronetBidirectionalStream.b(this.b) == false) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L20
            return;
        L8:
            CronetBidirectionalStream.m(this.b, this.a);     // Catch: Throwable -> L20
            CronetBidirectionalStream.g(this.b, 2);     // Catch: Throwable -> L20
            if (CronetBidirectionalStream.d(CronetBidirectionalStream.c(this.b)) == false) goto L11;
        L13:
            CronetBidirectionalStream.h(this.b, 8);     // Catch: Throwable -> L20
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L20
            CronetBidirectionalStream.j(this.b);     // Catch: Exception -> L17
            throw null;     // Catch: Exception -> L17
        L17:
            e = move-exception;
            CronetBidirectionalStream.k(this.b, e);
            return;
        L11:
            if (CronetBidirectionalStream.l(this.b) == false) goto L13;
            CronetBidirectionalStream.h(this.b, 10);     // Catch: Throwable -> L20
            goto L14
        }
    }

    class b implements Runnable {
        final /* synthetic */ CronetBidirectionalStream a;

        b(CronetBidirectionalStream r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = CronetBidirectionalStream.a(this.a);
            monitor-enter(r0);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (CronetBidirectionalStream.b(this.a) == false) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L15
            return;
        L8:
            CronetBidirectionalStream.g(this.a, 2);     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            CronetBidirectionalStream.j(this.a);     // Catch: Exception -> L12
            CronetBidirectionalStream.i(this.a);     // Catch: Exception -> L12
            throw null;     // Catch: Exception -> L12
        L12:
            e = move-exception;
            CronetBidirectionalStream.k(this.a, e);
        }
    }

    class c implements Runnable {
        final /* synthetic */ e0.a a;
        final /* synthetic */ CronetBidirectionalStream b;

        c(CronetBidirectionalStream r1, e0.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = CronetBidirectionalStream.a(this.b);
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L5:
            if (CronetBidirectionalStream.b(this.b) == false) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L14
            return;
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L14
            CronetBidirectionalStream.j(this.b);     // Catch: Exception -> L11
            CronetBidirectionalStream.i(this.b);     // Catch: Exception -> L11
            throw null;     // Catch: Exception -> L11
        L11:
            e = move-exception;
            CronetBidirectionalStream.k(this.b, e);
        }
    }

    class d implements Runnable {
        final /* synthetic */ CronetBidirectionalStream a;

        d(CronetBidirectionalStream r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetBidirectionalStream.j(this.a);     // Catch: Exception -> L4
            CronetBidirectionalStream.i(this.a);     // Catch: Exception -> L4
            throw null;     // Catch: Exception -> L4
        L4:
            e = move-exception;
            org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception in onCanceled method", new Object[]{e});
        }
    }

    class e implements Runnable {
        final /* synthetic */ CronetException a;
        final /* synthetic */ CronetBidirectionalStream b;

        e(CronetBidirectionalStream r1, CronetException r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetBidirectionalStream.e(this.b, this.a);
        }
    }

    interface f {
        @NativeClassQualifiedName
        boolean a(long r1, CronetBidirectionalStream r3, ByteBuffer[] r4, int[] r5, int[] r6, boolean r7);

        @NativeClassQualifiedName
        void b(long r1, CronetBidirectionalStream r3, boolean r4);
    }

    private final class g implements Runnable {
        private ByteBuffer a;
        private final boolean b;
        final /* synthetic */ CronetBidirectionalStream c;

        g(CronetBidirectionalStream r1, ByteBuffer r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a = null;     // Catch: Exception -> L18
            Object r1 = CronetBidirectionalStream.a(this.c);     // Catch: Exception -> L18
            monitor-enter(r1);     // Catch: Exception -> L18
        L15:
            th = move-exception;
            throw th;     // Catch: Exception -> L18
        L6:
            if (CronetBidirectionalStream.b(this.c) == false) goto L10;
            monitor-exit(r1);     // Catch: Throwable -> L15
            return;
        L10:
            if (this.b == false) goto L12;
            CronetBidirectionalStream.h(this.c, 10);     // Catch: Throwable -> L15
            CronetBidirectionalStream.f(this.c);     // Catch: Throwable -> L15
        L12:
            monitor-exit(r1);     // Catch: Throwable -> L15
            CronetBidirectionalStream.j(this.c);     // Catch: Exception -> L18
            CronetBidirectionalStream.i(this.c);     // Catch: Exception -> L18
            throw null;     // Catch: Exception -> L18
        L18:
            e = move-exception;
            CronetBidirectionalStream.k(this.c, e);
        }
    }

    static {
    }

    static /* synthetic */ Object a(CronetBidirectionalStream r0) {
        return r0.g;
    }

    static /* synthetic */ boolean b(CronetBidirectionalStream r0) {
        return r0.s();
    }

    static /* synthetic */ String c(CronetBidirectionalStream r0) {
        return r0.d;
    }

    static /* synthetic */ boolean d(String r0) {
        return o(r0);
    }

    static /* synthetic */ void e(CronetBidirectionalStream r0, CronetException r1) {
        r0.q(r1);
    }

    static /* synthetic */ int f(CronetBidirectionalStream r0) {
        return r0.n;
    }

    static /* synthetic */ int g(CronetBidirectionalStream r0, int r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ int h(CronetBidirectionalStream r0, int r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ n i(CronetBidirectionalStream r0) {
        return r0.p;
    }

    static /* synthetic */ p j(CronetBidirectionalStream r0) {
        r0.getClass();
        return null;
    }

    static /* synthetic */ void k(CronetBidirectionalStream r0, Exception r1) {
        r0.t(r1);
    }

    static /* synthetic */ boolean l(CronetBidirectionalStream r0) {
        return r0.k;
    }

    static /* synthetic */ boolean m(CronetBidirectionalStream r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    @GuardedBy
    private void n(boolean r7) {
        org.chromium.base.h.e(CronetUrlRequestContext.z, "destroyNativeStreamLocked " + toString(), new Object[0]);
        if (this.m != 0) goto L5;
        return;
    L5:
        org.chromium.net.impl.a.c().b(this.m, this, r7);
        this.a.w();
        this.m = 0;
        Runnable r8 = this.q;
        if (r8 == null) goto L9;
        r8.run();
        return;
    }

    private static boolean o(String r1) {
        if (r1.equals("GET") == false) goto L5;
    L7:
        return false;
    L5:
        if (r1.equals("HEAD") == true) goto L7;
        return true;
    }

    @CalledByNative
    private void onCanceled() {
        u(new d(this));
    }

    @CalledByNative
    private void onError(int r2, int r3, int r4, String r5, long r6) {
        n r0 = this.p;
        if (r0 == null) goto L6;
        r0.l(r6);
    L6:
        if (r2 != 10) goto L8;
    L11:
        p(new QuicExceptionImpl("Exception in BidirectionalStream: " + r5, r2, r3, r4));
        return;
    L8:
        if (r2 == 3) goto L11;
        p(new BidirectionalStreamNetworkException("Exception in BidirectionalStream: " + r5, r2, r3));
    }

    @CalledByNative
    private void onMetricsCollected(long r37, long r39, long r41, long r43, long r45, long r47, long r49, long r51, long r53, long r55, long r57, long r59, long r61, boolean r63, long r64, long r66, String r68) {
        Object r2 = this.g;
        monitor-enter(r2);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.l != null) goto L17;
        org.chromium.net.impl.d r0 = new org.chromium.net.impl.d(r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r64, r66, r68);     // Catch: Throwable -> L18
        this.l = r0;     // Catch: Throwable -> L18
        int r3 = this.n;     // Catch: Throwable -> L18
        if (r3 != 7) goto L10;
        int r4 = 0;
    L13:
        int r42 = r4;
        RequestFinishedInfoImpl r5 = new RequestFinishedInfoImpl(this.c, this.e, r0, r42, this.p, this.f, this);     // Catch: Throwable -> L18
        this.a.B(r5);     // Catch: Throwable -> L18
        monitor-exit(r2);     // Catch: Throwable -> L18
        return;
    L10:
        if (r3 != 5) goto L12;
        r4 = 2;
        goto L13
    L12:
        r4 = 1;
        goto L13
    L17:
        throw new IllegalStateException("Metrics collection should only happen once.");     // Catch: Throwable -> L18
    }

    @CalledByNative
    private void onReadCompleted(ByteBuffer r2, int r3, int r4, int r5, long r6) {
        this.p.l(r6);
        if (r2.position() == r4) goto L5;
    L16:
        CronetExceptionImpl r7 = new CronetExceptionImpl("ByteBuffer modified externally during read", null);
    L14:
        p(r7);
        return;
    L5:
        if (r2.limit() != r5) goto L16;
        if (r3 < 0) goto L13;
        int r8 = r4 + r3;
        if (r8 > r5) goto L13;
        r2.position(r8);
        throw null;
    L13:
        r7 = new CronetExceptionImpl("Invalid number of bytes read", null);
        goto L14
    }

    @CalledByNative
    private void onResponseHeadersReceived(int r1, String r2, String[] r3, long r4) {
        this.p = v(r1, r2, r3, r4);     // Catch: Exception -> L5
        u(new b(this));
        return;
    L5:
        p(new CronetExceptionImpl("Cannot prepare ResponseInfo", null));
    }

    @CalledByNative
    private void onResponseTrailersReceived(String[] r2) {
        u(new c(this, new n.a(r(r2))));
    }

    @CalledByNative
    private void onStreamReady(boolean r2) {
        u(new a(this, r2));
    }

    @CalledByNative
    private void onWritevCompleted(ByteBuffer[] r7, int[] r8, int[] r9, boolean r10) {
        Object r0 = this.g;
        monitor-enter(r0);
    L29:
        th = move-exception;
        throw th;
    L5:
        if (s() == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L29
        return;
    L8:
        this.o = 8;     // Catch: Throwable -> L29
        if (this.i.isEmpty() == true) goto L11;
        w();     // Catch: Throwable -> L29
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L29
        int r1 = 0;
    L14:
        if (r1 >= r7.length) goto L38;
        ByteBuffer r2 = r7[r1];
        if (r2.position() != r8[r1]) goto L27;
        if (r2.limit() != r9[r1]) goto L27;
        r2.position(r2.limit());
        boolean r4 = true;
        if (r10 == true) goto L23;
    L25:
        r4 = false;
    L26:
        u(new g(this, r2, r4));
        r1 = r1 + 1;
        goto L14
    L23:
        if (r1 != (r7.length - 1)) goto L25;
    L27:
        p(new CronetExceptionImpl("ByteBuffer modified externally during write", null));
        return;
    }

    private void p(CronetException r2) {
        u(new e(this, r2));
    }

    private void q(CronetException r5) {
        this.f = r5;
        Object r6 = this.g;
        monitor-enter(r6);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (s() == false) goto L8;
        monitor-exit(r6);     // Catch: Throwable -> L15
        return;
    L8:
        this.o = 6;     // Catch: Throwable -> L15
        this.n = 6;     // Catch: Throwable -> L15
        n(false);     // Catch: Throwable -> L15
        monitor-exit(r6);     // Catch: Throwable -> L15
        throw null;     // Catch: Exception -> L12
    L12:
        e = move-exception;
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception notifying of failed request", new Object[]{e});
    }

    private static ArrayList<Map.Entry<String, String>> r(String[] r5) {
        ArrayList<Map.Entry<String, String>> r0 = new ArrayList(r5.length / 2);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L6;
        r0.add(new AbstractMap.SimpleImmutableEntry(r5[r1], r5[r1 + 1]));
        r1 = r1 + 2;
        goto L4
    L6:
        return r0;
    }

    @GuardedBy
    private boolean s() {
        if (this.n != 0) goto L5;
    L7:
        return false;
    L5:
        if (this.m != 0) goto L7;
        return true;
    }

    private void t(Exception r5) {
        CallbackExceptionImpl r0 = new CallbackExceptionImpl("CalledByNative method has thrown an exception", r5);
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception in CalledByNative method", new Object[]{r5});
        q(r0);
    }

    private void u(Runnable r5) {
        this.b.execute(r5);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        org.chromium.base.h.a(CronetUrlRequestContext.z, "Exception posting task to executor", new Object[]{e});
        monitor-enter(this.g);
        this.o = 6;     // Catch: Throwable -> L11
        this.n = 6;     // Catch: Throwable -> L11
        n(false);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private n v(int r13, String r14, String[] r15, long r16) {
        return new n(Arrays.asList(new String[]{this.c}), r13, "", r(r15), false, r14, null, r16);
    }

    private void w() {
        int r0 = this.i.size();
        ByteBuffer[] r5 = new ByteBuffer[r0];
        int[] r6 = new int[r0];
        int[] r7 = new int[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        ByteBuffer r3 = this.i.poll();
        r5[r2] = r3;
        r6[r2] = r3.position();
        r7[r2] = r3.limit();
        r2 = r2 + 1;
        goto L3
    L5:
        this.o = 9;
        this.k = true;
        f r4 = org.chromium.net.impl.a.c();
        long r8 = this.m;
        if (this.j == true) goto L8;
    L10:
        boolean r9 = false;
    L12:
        if (r4.a(r8, this, r5, r6, r7, r9) == false) goto L14;
        return;
    L14:
        this.o = 8;
        throw new IllegalArgumentException("Unable to call native writev.");
    L8:
        if (this.h.isEmpty() == false) goto L10;
        r9 = true;
        goto L12
    }
}
