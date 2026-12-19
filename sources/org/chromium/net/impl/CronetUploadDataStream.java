package org.chromium.net.impl;

import android.annotation.SuppressLint;
import androidx.annotation.VisibleForTesting;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;
import org.chromium.net.c0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@VisibleForTesting
public final class CronetUploadDataStream extends c0 {
    private static final String n = "CronetUploadDataStream";
    private final Executor a;
    private final w b;
    private final CronetUrlRequest c;
    private long d;
    private long e;
    private long f;
    private final Runnable g;
    private ByteBuffer h;
    private final Object i;

    @GuardedBy
    private long j;

    @GuardedBy
    private int k;

    @GuardedBy
    private boolean l;
    private Runnable m;

    @Retention(RetentionPolicy.SOURCE)
    private @interface UserCallback {
    }

    class a implements Runnable {
        final /* synthetic */ CronetUploadDataStream a;

        static {
        }

        a(CronetUploadDataStream r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = CronetUploadDataStream.e(this.a);
            monitor-enter(r0);
        L19:
            th = move-exception;
            throw th;
        L5:
            if (CronetUploadDataStream.f(this.a) != 0) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L19
            return;
        L8:
            CronetUploadDataStream.g(this.a, 3);     // Catch: Throwable -> L19
            if (CronetUploadDataStream.h(this.a) == null) goto L18;
            CronetUploadDataStream.i(this.a, 0);     // Catch: Throwable -> L19
            monitor-exit(r0);     // Catch: Throwable -> L19
            CronetUploadDataStream.j(this.a);     // Catch: Exception -> L14
            w r1 = CronetUploadDataStream.k(this.a);     // Catch: Exception -> L14
            CronetUploadDataStream r2 = this.a;     // Catch: Exception -> L14
            r1.b(r2, CronetUploadDataStream.h(r2));     // Catch: Exception -> L14
            return;
        L14:
            e = move-exception;
            CronetUploadDataStream.l(this.a, e);
            return;
        L18:
            throw new IllegalStateException("Unexpected readData call. Buffer is null");     // Catch: Throwable -> L19
        }
    }

    class b implements Runnable {
        final /* synthetic */ CronetUploadDataStream a;

        b(CronetUploadDataStream r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = CronetUploadDataStream.e(this.a);
            monitor-enter(r0);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (CronetUploadDataStream.f(this.a) != 0) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L15
            return;
        L8:
            CronetUploadDataStream.g(this.a, 3);     // Catch: Throwable -> L15
            CronetUploadDataStream.i(this.a, 1);     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            CronetUploadDataStream.j(this.a);     // Catch: Exception -> L12
            CronetUploadDataStream.k(this.a).c(this.a);     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            CronetUploadDataStream.l(this.a, e);
        }
    }

    class c implements Runnable {
        final /* synthetic */ CronetUploadDataStream a;

        c(CronetUploadDataStream r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetUploadDataStream.j(this.a);     // Catch: Exception -> L4
            CronetUploadDataStream.k(this.a).close();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            org.chromium.base.h.a(CronetUploadDataStream.m(), "Exception thrown when closing", new Object[]{e});
        }
    }

    interface d {
        @NativeClassQualifiedName
        void a(long r1);

        long b(CronetUploadDataStream r1, long r2, long r4);

        @NativeClassQualifiedName
        void c(long r1, CronetUploadDataStream r3, int r4, boolean r5);

        @NativeClassQualifiedName
        void d(long r1, CronetUploadDataStream r3);
    }

    static {
    }

    public CronetUploadDataStream(z r2, Executor r3, CronetUrlRequest r4) {
        this.g = new a(this);
        this.i = new Object();
        this.k = 3;
        this.a = r3;
        this.b = new w(r2);
        this.c = r4;
    }

    static /* synthetic */ Object e(CronetUploadDataStream r0) {
        return r0.i;
    }

    static /* synthetic */ long f(CronetUploadDataStream r2) {
        return r2.j;
    }

    static /* synthetic */ void g(CronetUploadDataStream r0, int r1) {
        r0.p(r1);
    }

    static /* synthetic */ ByteBuffer h(CronetUploadDataStream r0) {
        return r0.h;
    }

    static /* synthetic */ int i(CronetUploadDataStream r0, int r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ void j(CronetUploadDataStream r0) {
        r0.o();
    }

    static /* synthetic */ w k(CronetUploadDataStream r0) {
        return r0.b;
    }

    static /* synthetic */ void l(CronetUploadDataStream r0, Throwable r1) {
        r0.t(r1);
    }

    static /* synthetic */ String m() {
        return n;
    }

    private void o() {
        this.c.y();
    }

    @GuardedBy
    private void p(int r4) {
        if (this.k != r4) goto L6;
        return;
    L6:
        throw new IllegalStateException("Expected " + r4 + ", but was " + this.k);
    }

    private void q() {
        Object r0 = this.i;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (this.k != 0) goto L10;
        this.l = true;     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L10:
        if (this.j != 0) goto L13;
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L13:
        e.e().a(this.j);     // Catch: Throwable -> L19
        this.j = 0;     // Catch: Throwable -> L19
        Runnable r1 = this.m;     // Catch: Throwable -> L19
        if (r1 == null) goto L16;
        r1.run();     // Catch: Throwable -> L19
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L19
        u(new c(this));
    }

    private void r() {
        Object r0 = this.i;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.k == 0) goto L12;
        if (this.l == false) goto L9;
        q();     // Catch: Throwable -> L13
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L12:
        throw new IllegalStateException("Method should not be called when read has not completed.");     // Catch: Throwable -> L13
    }

    private void t(Throwable r7) {
        Object r0 = this.i;
        monitor-enter(r0);
        int r1 = this.k;     // Catch: Throwable -> L21
        if (r1 == 3) goto L20;
        if (r1 != 2) goto L9;
        boolean r2 = true;
    L10:
        this.k = 3;     // Catch: Throwable -> L21
        this.h = null;     // Catch: Throwable -> L21
        r();     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        if (r2 == true) goto L25;
    L17:
        this.c.J(r7);
        return;
    L25:
        this.b.close();     // Catch: Exception -> L15
    L15:
        e = move-exception;
        org.chromium.base.h.a(n, "Failure closing data provider", new Object[]{e});
        goto L17
    L9:
        r2 = false;
        goto L10
    L20:
        throw new IllegalStateException("There is no read or rewind or length check in progress.");     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.c0
    public void a(Exception r3) {
        Object r0 = this.i;
        monitor-enter(r0);
        p(0);     // Catch: Throwable -> L8
        t(r3);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.c0
    @SuppressLint({"DefaultLocale"})
    public void b(boolean r12) {
        Object r0 = this.i;
        monitor-enter(r0);
        p(0);     // Catch: Throwable -> L30
        if (this.f != this.h.limit()) goto L29;
        if (r12 == true) goto L10;
    L14:
        int r9 = this.h.position();     // Catch: Throwable -> L30
        long r4 = this.e - ((long) r9);     // Catch: Throwable -> L30
        this.e = r4;     // Catch: Throwable -> L30
        if (r4 < 0) goto L17;
    L21:
        this.h.position(0);     // Catch: Throwable -> L30
        this.h = null;     // Catch: Throwable -> L30
        this.k = 3;     // Catch: Throwable -> L30
        r();     // Catch: Throwable -> L30
        if (this.j != 0) goto L25;
        monitor-exit(r0);     // Catch: Throwable -> L30
        return;
    L25:
        e.e().c(this.j, this, r9, r12);     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        return;
    L17:
        if (this.d < 0) goto L21;
        throw new IllegalArgumentException(String.format("Read upload data length %d exceeds expected length %d", new Object[]{Long.valueOf(this.d - this.e), Long.valueOf(this.d)}));     // Catch: Throwable -> L30
    L10:
        if (this.d < 0) goto L14;
        throw new IllegalArgumentException("Non-chunked upload can't have last chunk");     // Catch: Throwable -> L30
    L29:
        throw new IllegalStateException("ByteBuffer limit changed");     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.c0
    public void c(Exception r3) {
        Object r0 = this.i;
        monitor-enter(r0);
        p(1);     // Catch: Throwable -> L8
        t(r3);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.c0
    public void d() {
        Object r0 = this.i;
        monitor-enter(r0);
        p(1);     // Catch: Throwable -> L12
        this.k = 3;     // Catch: Throwable -> L12
        this.e = this.d;     // Catch: Throwable -> L12
        if (this.j != 0) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        e.e().d(this.j, this);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    void n(long r8) {
        Object r0 = this.i;
        monitor-enter(r0);
        this.j = e.e().b(this, r8, this.d);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    void onUploadDataStreamDestroyed() {
        q();
    }

    @CalledByNative
    void readData(ByteBuffer r3) {
        this.h = r3;
        this.f = r3.limit();
        u(this.g);
    }

    @CalledByNative
    void rewind() {
        u(new b(this));
    }

    void s() {
        Object r0 = this.i;
        monitor-enter(r0);
        this.k = 2;     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        this.c.y();     // Catch: Throwable -> L9
        long r1 = this.b.a();     // Catch: Throwable -> L9
        this.d = r1;     // Catch: Throwable -> L9
        this.e = r1;     // Catch: Throwable -> L9
    L11:
        Object r2 = this.i;
        monitor-enter(r2);
        this.k = 3;     // Catch: Throwable -> L17
        monitor-exit(r2);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    L9:
        th = move-exception;
        t(th);
    L20:
        th = move-exception;
        throw th;
    }

    void u(Runnable r2) {
        this.a.execute(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        this.c.J(th);
    }
}
