package org.apache.commons.lang3.tuple;

/* JADX INFO: loaded from: classes10.dex */
public final class ImmutableTriple<L, M, R> extends Triple<L, M, R> {
    private static final long serialVersionUID = 1;
    public final L left;
    public final M middle;
    public final R right;

    public ImmutableTriple(L r1, M r2, R r3) {
        this.left = r1;
        this.middle = r2;
        this.right = r3;
    }

    public static <L, M, R> ImmutableTriple<L, M, R> of(L r1, M r2, R r3) {
        return new ImmutableTriple(r1, r2, r3);
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    public L getLeft() {
        return this.left;
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    public M getMiddle() {
        return this.middle;
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    public R getRight() {
        return this.right;
    }
}
