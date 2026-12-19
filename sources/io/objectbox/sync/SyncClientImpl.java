package io.objectbox.sync;

import io.objectbox.BoxStore;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.e;
import io.objectbox.sync.listener.SyncChangeListener;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public class SyncClientImpl implements a {

    @Nullable
    private BoxStore a;
    private volatile long b;

    private class InternalSyncClientListener {
    }

    private native boolean nativeCancelUpdates(long r1);

    private static native long nativeCreate(long r0, String r2, @Nullable String[] r3);

    private native void nativeDelete(long r1);

    private native int nativeGetState(long r1);

    private native void nativeObjectsMessageAddBytes(long r1, long r3, byte[] r5, boolean r6);

    private native void nativeObjectsMessageAddString(long r1, long r3, String r5);

    private native boolean nativeObjectsMessageSend(long r1, long r3);

    private native long nativeObjectsMessageStart(long r1, @Nullable String r3);

    private native boolean nativeRequestFullSync(long r1, boolean r3);

    private native boolean nativeRequestUpdates(long r1, boolean r3);

    private native long nativeRoundtripTime(long r1);

    private native long nativeServerTime(long r1);

    private native long nativeServerTimeDiff(long r1);

    private native void nativeSetListener(long r1, @Nullable InternalSyncClientListener r3);

    private native void nativeSetLoginInfo(long r1, long r3, @Nullable byte[] r5);

    private native void nativeSetRequestUpdatesMode(long r1, boolean r3, boolean r4);

    private native void nativeSetSyncChangesListener(long r1, @Nullable SyncChangeListener r3);

    private native void nativeSetUncommittedAcks(long r1, boolean r3);

    private native void nativeStart(long r1);

    private native void nativeStop(long r1);

    private native boolean nativeTriggerReconnect(long r1);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        monitor-enter(this);
        BoxStore r0 = this.a;     // Catch: Throwable -> L17
        if (r0 != null) goto L6;
    L9:
        long r1 = this.b;     // Catch: Throwable -> L17
        this.b = 0;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        if (r1 == 0) goto L21;
        nativeDelete(r1);
        return;
    L21:
        return;
    L6:
        if (r0.Q() != this) goto L8;
        e.c(r0, null);     // Catch: Throwable -> L17
    L8:
        this.a = null;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    protected void finalize() throws Throwable {
        close();
        super.finalize();
    }
}
