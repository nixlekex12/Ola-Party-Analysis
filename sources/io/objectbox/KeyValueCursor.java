package io.objectbox;

import java.io.Closeable;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes10.dex */
@NotThreadSafe
public class KeyValueCursor implements Closeable {
    private final long a;

    static native void nativeDestroy(long r0);

    static native byte[] nativeGetCurrent(long r0);

    static native byte[] nativeGetEqualOrGreater(long r0, long r2);

    static native byte[] nativeGetFirst(long r0);

    static native long nativeGetKey(long r0);

    static native void nativeGetKey(long r0, long r2);

    static native byte[] nativeGetLast(long r0);

    static native byte[] nativeGetLongKey(long r0, long r2);

    static native byte[] nativeGetNext(long r0);

    static native byte[] nativeGetPrev(long r0);

    static native void nativePutLongKey(long r0, long r2, byte[] r4);

    static native boolean nativeRemoveAt(long r0, long r2);

    static native boolean nativeSeek(long r0, long r2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        nativeDestroy(this.a);
    }
}
