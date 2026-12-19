package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes10.dex */
class DiffBuilder$11 extends Diff<Integer> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ b this$0;
    final /* synthetic */ int val$lhs;
    final /* synthetic */ int val$rhs;

    DiffBuilder$11(b r1, String r2, int r3, int r4) {
        this.val$lhs = r3;
        this.val$rhs = r4;
        super(r2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Integer getLeft() {
        return Integer.valueOf(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getLeft() {
        return getLeft();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Integer getRight() {
        return Integer.valueOf(this.val$rhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getRight() {
        return getRight();
    }
}
