package org.apache.commons.lang3.tuple;

/* JADX INFO: loaded from: classes10.dex */
public class MutablePair<L, R> extends Pair<L, R> {
    private static final long serialVersionUID = 4954918890077093841L;
    public L left;
    public R right;

    public MutablePair() {
    }

    public MutablePair(L r1, R r2) {
        this.left = r1;
        this.right = r2;
    }

    public static <L, R> MutablePair<L, R> of(L r1, R r2) {
        return new MutablePair(r1, r2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public L getLeft() {
        return this.left;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public R getRight() {
        return this.right;
    }

    public void setLeft(L r1) {
        this.left = r1;
    }

    public void setRight(R r1) {
        this.right = r1;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r2) {
        R r0 = getRight();
        setRight(r2);
        return r0;
    }
}
