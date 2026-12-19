package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class o0<K> extends n0<K> {

    @VisibleForTesting
    transient long[] i;
    private transient int j;
    private transient int k;

    o0(int r2) {
        this(r2, 1.0f);
    }

    o0(int r1, float r2) {
        super(r1, r2);
    }

    private int E(int r4) {
        return (int) (this.i[r4] >>> 32);
    }

    private int F(int r4) {
        return (int) this.i[r4];
    }

    private void G(int r6, int r7) {
        long[] r0 = this.i;
        r0[r6] = (r0[r6] & 4294967295L) | (((long) r7) << 32);
    }

    private void H(int r2, int r3) {
        if (r2 != (-2)) goto L5;
        this.j = r3;
    L6:
        if (r3 != (-2)) goto L8;
        this.k = r2;
        return;
    L8:
        G(r3, r2);
        return;
    L5:
        I(r2, r3);
        goto L6
    }

    private void I(int r8, int r9) {
        long[] r0 = this.i;
        r0[r8] = (r0[r8] & (-4294967296L)) | (((long) r9) & 4294967295L);
    }

    @Override // com.google.common.collect.n0
    public void a() {
        super.a();
        this.j = -2;
        this.k = -2;
    }

    @Override // com.google.common.collect.n0
    int e() {
        int r0 = this.j;
        if (r0 != (-2)) goto L6;
        return -1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.n0
    void n(int r3, float r4) {
        super.n(r3, r4);
        this.j = -2;
        this.k = -2;
        long[] r5 = new long[r3];
        this.i = r5;
        Arrays.fill(r5, -1);
    }

    @Override // com.google.common.collect.n0
    void o(int r1, @ParametricNullness K r2, int r3, int r4) {
        super.o(r1, r2, r3, r4);
        H(this.k, r1);
        H(r1, -2);
    }

    @Override // com.google.common.collect.n0
    void p(int r4) {
        int r0 = C() - 1;
        H(E(r4), F(r4));
        if (r4 >= r0) goto L5;
        H(E(r0), r4);
        H(r4, F(r0));
    L5:
        super.p(r4);
    }

    @Override // com.google.common.collect.n0
    int s(int r2) {
        int r3 = F(r2);
        if (r3 != (-2)) goto L6;
        return -1;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.n0
    int t(int r2, int r3) {
        if (r2 == C()) goto L5;
        return r2;
    L5:
        return r3;
    }

    @Override // com.google.common.collect.n0
    void y(int r5) {
        super.y(r5);
        long[] r0 = this.i;
        int r1 = r0.length;
        long[] r2 = Arrays.copyOf(r0, r5);
        this.i = r2;
        Arrays.fill(r2, r1, r5, -1);
    }
}
