package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes12.dex */
public class RefCountDelegate implements RefCounted {
    public final AtomicInteger refCount;

    @Nullable
    public final Runnable releaseCallback;

    public RefCountDelegate(@Nullable Runnable r3) {
        this.refCount = new AtomicInteger(1);
        this.releaseCallback = r3;
    }

    @Override // org.twebrtc.RefCounted
    public void release() {
        int r0 = this.refCount.decrementAndGet();
        if (r0 < 0) goto L10;
        if (r0 != 0) goto L11;
        Runnable r1 = this.releaseCallback;
        if (r1 == null) goto L12;
        r1.run();
        return;
    L12:
        return;
    L11:
        return;
    L10:
        throw new IllegalStateException("release() called on an object with refcount < 1");
    }

    @Override // org.twebrtc.RefCounted
    public void retain() {
        if (this.refCount.incrementAndGet() < 2) goto L6;
        return;
    L6:
        throw new IllegalStateException("retain() called on an object with refcount < 1");
    }

    public boolean safeRetain() {
    L2:
        int r0 = this.refCount.get();
        if (r0 == 0) goto L8;
        if (this.refCount.weakCompareAndSet(r0, r0 + 1) == false) goto L2;
        return true;
    L8:
        return false;
    }
}
