package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes10.dex */
class DiffBuilder$16 extends Diff<Short[]> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ b this$0;
    final /* synthetic */ short[] val$lhs;
    final /* synthetic */ short[] val$rhs;

    DiffBuilder$16(b r1, String r2, short[] r3, short[] r4) {
        this.val$lhs = r3;
        this.val$rhs = r4;
        super(r2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getLeft() {
        return getLeft();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Short[] getLeft() {
        return org.apache.commons.lang3.a.j(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getRight() {
        return getRight();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Short[] getRight() {
        return org.apache.commons.lang3.a.j(this.val$rhs);
    }
}
