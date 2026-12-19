package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes10.dex */
class DiffBuilder$7 extends Diff<Double> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ b this$0;
    final /* synthetic */ double val$lhs;
    final /* synthetic */ double val$rhs;

    DiffBuilder$7(b r1, String r2, double r3, double r5) {
        this.val$lhs = r3;
        this.val$rhs = r5;
        super(r2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Double getLeft() {
        return Double.valueOf(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getLeft() {
        return getLeft();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Double getRight() {
        return Double.valueOf(this.val$rhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getRight() {
        return getRight();
    }
}
