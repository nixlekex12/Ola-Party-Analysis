package com.google.common.hash;

import com.google.common.base.o;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
@ElementTypesAreNonnullByDefault
abstract class a extends c {
    private final ByteBuffer a;

    a() {
        this.a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
    }

    private f l(int r3) {
        p(this.a.array(), 0, r3);     // Catch: Throwable -> L5
        h.a(this.a);
        return this;
    L5:
        th = move-exception;
        h.a(this.a);
        throw th;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.k
    public /* bridge */ /* synthetic */ k a(byte[] r1) {
        return j(r1);
    }

    @Override // com.google.common.hash.f, com.google.common.hash.k
    public f b(int r2) {
        this.a.putInt(r2);
        return l(4);
    }

    @Override // com.google.common.hash.k
    public /* bridge */ /* synthetic */ k b(int r1) {
        return b(r1);
    }

    @Override // com.google.common.hash.f, com.google.common.hash.k
    public f c(long r2) {
        this.a.putLong(r2);
        return l(8);
    }

    @Override // com.google.common.hash.k
    public /* bridge */ /* synthetic */ k c(long r1) {
        return c(r1);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.f
    public f h(byte[] r3, int r4, int r5) {
        o.u(r4, r4 + r5, r3.length);
        p(r3, r4, r5);
        return this;
    }

    @Override // com.google.common.hash.f
    public f i(ByteBuffer r1) {
        n(r1);
        return this;
    }

    @Override // com.google.common.hash.c
    public f j(byte[] r1) {
        o.p(r1);
        o(r1);
        return this;
    }

    @Override // com.google.common.hash.c
    public f k(char r2) {
        this.a.putChar(r2);
        return l(2);
    }

    protected abstract void m(byte r1);

    protected void n(ByteBuffer r4) {
        if (r4.hasArray() == false) goto L5;
        p(r4.array(), r4.arrayOffset() + r4.position(), r4.remaining());
        h.c(r4, r4.limit());
        return;
    L5:
        int r0 = r4.remaining();
    L6:
        if (r0 <= 0) goto L10;
        m(r4.get());
        r0 = r0 - 1;
        goto L6
    }

    protected void o(byte[] r3) {
        p(r3, 0, r3.length);
    }

    protected abstract void p(byte[] r1, int r2, int r3);
}
