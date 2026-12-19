package io.objectbox;

import io.objectbox.annotation.apihint.Internal;
import io.objectbox.exception.DbException;
import java.io.Closeable;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes10.dex */
@Internal
@NotThreadSafe
public class Transaction implements Closeable {

    @Internal
    static boolean h;
    private final long a;
    private final BoxStore b;
    private final boolean c;
    private final Throwable d;
    private int f;
    private volatile boolean g;

    public Transaction(BoxStore r1, long r2, int r4) {
        this.b = r1;
        this.a = r2;
        this.f = r4;
        this.c = nativeIsReadOnly(r2);
        if (h == false) goto L5;
        Throwable r3 = new Throwable();
    L6:
        this.d = r3;
        return;
    L5:
        r3 = null;
        goto L6
    }

    public void a() {
        b();
        nativeAbort(this.a);
    }

    void b() {
        if (this.g == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Transaction is closed");
    }

    public void c() {
        commit();
        close();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (this.g == true) goto L21;
        this.g = true;     // Catch: Throwable -> L23
        this.b.l0(this);     // Catch: Throwable -> L23
        if (nativeIsOwnerThread(this.a) == true) goto L19;
        boolean r0 = nativeIsActive(this.a);     // Catch: Throwable -> L23
        boolean r1 = nativeIsRecycled(this.a);     // Catch: Throwable -> L23
        if (r0 == true) goto L10;
        if (r1 == false) goto L19;
    L10:
        String r2 = " (initial commit count: " + this.f + ").";     // Catch: Throwable -> L23
        if (r0 == false) goto L13;
        System.err.println("Transaction is still active" + r2);     // Catch: Throwable -> L23
    L15:
        if (this.d == null) goto L17;
        System.err.println("Transaction was initially created here:");     // Catch: Throwable -> L23
    L17:
        System.err.flush();     // Catch: Throwable -> L23
        goto L19
    L13:
        System.out.println("Hint: use closeThreadResources() to avoid finalizing recycled transactions" + r2);     // Catch: Throwable -> L23
        System.out.flush();     // Catch: Throwable -> L23
    L19:
        if (this.b.isClosed() == true) goto L21;
        nativeDestroy(this.a);     // Catch: Throwable -> L23
    L21:
        monitor-exit(this);
    }

    public void commit() {
        b();
        int[] r0 = nativeCommit(this.a);
        this.b.k0(this, r0);
    }

    public <T> Cursor<T> d(Class<T> r7) {
        b();
        EntityInfo<T> r0 = this.b.C(r7);
        io.objectbox.internal.b<T> r1 = r0.getCursorFactory();
        long r2 = nativeCreateCursor(this.a, r0.getDbName(), r7);
        if (r2 == 0) goto L7;
        return r1.a(this, r2, this.b);
    L7:
        throw new DbException("Could not create native cursor");
    }

    public BoxStore e() {
        return this.b;
    }

    protected void finalize() throws Throwable {
        close();
        super.finalize();
    }

    public boolean g() {
        b();
        return nativeIsRecycled(this.a);
    }

    public void h() {
        b();
        nativeRecycle(this.a);
    }

    public void i() {
        b();
        this.f = this.b.t;
        nativeRenew(this.a);
    }

    public boolean isClosed() {
        return this.g;
    }

    public boolean isReadOnly() {
        return this.c;
    }

    native void nativeAbort(long r1);

    native int[] nativeCommit(long r1);

    native long nativeCreateCursor(long r1, String r3, Class<?> r4);

    native long nativeCreateKeyValueCursor(long r1);

    native void nativeDestroy(long r1);

    native boolean nativeIsActive(long r1);

    native boolean nativeIsOwnerThread(long r1);

    native boolean nativeIsReadOnly(long r1);

    native boolean nativeIsRecycled(long r1);

    native void nativeRecycle(long r1);

    native void nativeRenew(long r1);

    native void nativeReset(long r1);

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("TX ");
        r0.append(Long.toString(this.a, 16));
        r0.append(" (");
        if (this.c == false) goto L5;
        String r1 = "read-only";
    L6:
        r0.append(r1);
        r0.append(", initialCommitCount=");
        r0.append(this.f);
        r0.append(")");
        return r0.toString();
    L5:
        r1 = "write";
        goto L6
    }
}
