package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes10.dex */
class DiffBuilder$8 extends Diff<Double[]> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ b this$0;
    final /* synthetic */ double[] val$lhs;
    final /* synthetic */ double[] val$rhs;

    DiffBuilder$8(b r1, String r2, double[] r3, double[] r4) {
        this.val$lhs = r3;
        this.val$rhs = r4;
        super(r2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getLeft() {
        return getLeft();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Double[] getLeft() {
        return org.apache.commons.lang3.a.f(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getRight() {
        return getRight();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Double[] getRight() {
        return org.apache.commons.lang3.a.f(this.val$rhs);
    }
}
