package io.objectbox.sync.server;

import io.objectbox.annotation.apihint.Internal;
import io.objectbox.sync.listener.SyncChangeListener;
import java.io.Closeable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public class SyncServerImpl implements Closeable {
    private volatile long a;

    private native void nativeAddPeer(long r1, String r3, long r4, @Nullable byte[] r6);

    private static native long nativeCreate(long r0, String r2, @Nullable String r3);

    private native void nativeDelete(long r1);

    private native int nativeGetPort(long r1);

    private native String nativeGetStatsString(long r1);

    private native boolean nativeIsRunning(long r1);

    private native void nativeSetAuthenticator(long r1, long r3, @Nullable byte[] r5);

    private native void nativeSetSyncChangesListener(long r1, @Nullable SyncChangeListener r3);

    private native void nativeStart(long r1);

    private native void nativeStop(long r1);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long r0 = this.a;
        this.a = 0;
        if (r0 == 0) goto L6;
        nativeDelete(r0);
        return;
    }

    protected void finalize() throws Throwable {
        close();
        super.finalize();
    }
}
