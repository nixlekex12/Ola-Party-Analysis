package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes10.dex */
class DiffBuilder$2 extends Diff<Boolean[]> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ b this$0;
    final /* synthetic */ boolean[] val$lhs;
    final /* synthetic */ boolean[] val$rhs;

    DiffBuilder$2(b r1, String r2, boolean[] r3, boolean[] r4) {
        this.val$lhs = r3;
        this.val$rhs = r4;
        super(r2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getLeft() {
        return getLeft();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Boolean[] getLeft() {
        return org.apache.commons.lang3.a.c(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getRight() {
        return getRight();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Boolean[] getRight() {
        return org.apache.commons.lang3.a.c(this.val$rhs);
    }
}
