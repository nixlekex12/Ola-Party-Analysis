package io.objectbox.tree;

import io.objectbox.annotation.apihint.Experimental;
import java.io.Closeable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Experimental
public class Tree implements Closeable {
    private long a;

    static native long nativeCreate(long r0, long r2);

    static native long nativeCreateWithUid(long r0, String r2);

    static native void nativeDelete(long r0);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        nativeDelete(this.a);
        this.a = 0;
    }

    native void nativeClearTransaction(long r1);

    native LeafNode nativeGetLeafById(long r1, long r3);

    native long nativeGetRootId(long r1);

    native long nativePutBranch(long r1, long r3, long r5, long r7, @Nullable String r9);

    native long nativePutMetaBranch(long r1, long r3, long r5, String r7, @Nullable String r8);

    native long[] nativePutMetaBranches(long r1, long r3, String[] r5);

    native long nativePutMetaLeaf(long r1, long r3, long r5, String r7, short r8, boolean r9, @Nullable String r10);

    native long nativePutValueFP(long r1, long r3, long r5, long r7, double r9);

    native long nativePutValueInteger(long r1, long r3, long r5, long r7, long r9);

    native long nativePutValueString(long r1, long r3, long r5, long r7, @Nullable String r9);

    native boolean nativeSetTransaction(long r1, long r3);
}
