package com.google.common.hash;

import com.google.common.base.o;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
@ElementTypesAreNonnullByDefault
abstract class d extends c {
    private final ByteBuffer a;
    private final int b;
    private final int c;

    protected d(int r1) {
        this(r1, r1);
    }

    protected d(int r3, int r4) {
        if ((r4 % r3) != 0) goto L5;
        boolean r0 = true;
    L6:
        o.d(r0);
        this.a = ByteBuffer.allocate(r4 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.b = r4;
        this.c = r3;
        return;
    L5:
        r0 = false;
        goto L6
    }

    private void m() {
        h.b(this.a);
    L4:
        if (this.a.remaining() < this.c) goto L6;
        o(this.a);
        goto L4
    L6:
        this.a.compact();
    }

    private void n() {
        if (this.a.remaining() >= 8) goto L6;
        m();
        return;
    }

    private f q(ByteBuffer r5) {
        if (r5.remaining() > this.a.remaining()) goto L6;
        this.a.put(r5);
        n();
        return this;
    L6:
        int r0 = this.b - this.a.position();
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L9;
        this.a.put(r5.get());
        r1 = r1 + 1;
        goto L7
    L9:
        m();
    L11:
        if (r5.remaining() < this.c) goto L13;
        o(r5);
        goto L11
    L13:
        this.a.put(r5);
        return this;
    }

    @Override // com.google.common.hash.f, com.google.common.hash.k
    public final f b(int r2) {
        this.a.putInt(r2);
        n();
        return this;
    }

    @Override // com.google.common.hash.k
    public /* bridge */ /* synthetic */ k b(int r1) {
        return b(r1);
    }

    @Override // com.google.common.hash.f, com.google.common.hash.k
    public final f c(long r2) {
        this.a.putLong(r2);
        n();
        return this;
    }

    @Override // com.google.common.hash.k
    public /* bridge */ /* synthetic */ k c(long r1) {
        return c(r1);
    }

    @Override // com.google.common.hash.f
    public final HashCode f() {
        m();
        h.b(this.a);
        if (this.a.remaining() <= 0) goto L6;
        p(this.a);
        ByteBuffer r0 = this.a;
        h.c(r0, r0.limit());
    L6:
        return l();
    }

    @Override // com.google.common.hash.c, com.google.common.hash.f
    public final f h(byte[] r1, int r2, int r3) {
        return q(ByteBuffer.wrap(r1, r2, r3).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // com.google.common.hash.f
    public final f i(ByteBuffer r3) {
        ByteOrder r0 = r3.order();
        r3.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L6
        f r1 = q(r3);     // Catch: Throwable -> L6
        r3.order(r0);
        return r1;
    L6:
        th = move-exception;
        r3.order(r0);
        throw th;
    }

    @Override // com.google.common.hash.c
    public final f k(char r2) {
        this.a.putChar(r2);
        n();
        return this;
    }

    protected abstract HashCode l();

    protected abstract void o(ByteBuffer r1);

    protected abstract void p(ByteBuffer r1);
}
