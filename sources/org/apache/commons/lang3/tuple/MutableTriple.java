package org.apache.commons.lang3.tuple;

/* JADX INFO: loaded from: classes10.dex */
public class MutableTriple<L, M, R> extends Triple<L, M, R> {
    private static final long serialVersionUID = 1;
    public L left;
    public M middle;
    public R right;

    public MutableTriple() {
    }

    public MutableTriple(L r1, M r2, R r3) {
        this.left = r1;
        this.middle = r2;
        this.right = r3;
    }

    public static <L, M, R> MutableTriple<L, M, R> of(L r1, M r2, R r3) {
        return new MutableTriple(r1, r2, r3);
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

    public void setLeft(L r1) {
        this.left = r1;
    }

    public void setMiddle(M r1) {
        this.middle = r1;
    }

    public void setRight(R r1) {
        this.right = r1;
    }
}
