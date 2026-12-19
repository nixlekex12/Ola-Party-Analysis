package org.conscrypt;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AllocatedBuffer {
    public AllocatedBuffer() {
    }

    public static AllocatedBuffer wrap(final ByteBuffer r1) {
        Preconditions.checkNotNull(r1, "buffer");
        return new AnonymousClass1(r1);
    }

    public abstract ByteBuffer nioBuffer();

    public abstract AllocatedBuffer release();

    @Deprecated
    public AllocatedBuffer retain() {
        return this;
    }
}
