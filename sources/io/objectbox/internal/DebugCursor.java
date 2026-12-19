package io.objectbox.internal;

import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Beta;
import java.io.Closeable;

/* JADX INFO: loaded from: classes10.dex */
@Beta
public class DebugCursor implements Closeable {
    private final Transaction a;
    private final long b;
    private boolean c;

    static native long nativeCreate(long r0);

    static native void nativeDestroy(long r0);

    static native byte[] nativeGet(long r0, byte[] r2);

    static native byte[] nativeSeekOrNext(long r0, byte[] r2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.c == true) goto L10;
        this.c = true;     // Catch: Throwable -> L12
        Transaction r0 = this.a;     // Catch: Throwable -> L12
        if (r0 == null) goto L10;
        if (r0.e().isClosed() == true) goto L10;
        nativeDestroy(this.b);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
    }

    protected void finalize() throws Throwable {
        if (this.c == true) goto L6;
        close();
        super.finalize();
        return;
    }
}
