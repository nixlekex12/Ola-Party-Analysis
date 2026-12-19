package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes10.dex */
class DiffBuilder$1 extends Diff<Boolean> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ b this$0;
    final /* synthetic */ boolean val$lhs;
    final /* synthetic */ boolean val$rhs;

    DiffBuilder$1(b r1, String r2, boolean r3, boolean r4) {
        this.val$lhs = r3;
        this.val$rhs = r4;
        super(r2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Boolean getLeft() {
        return Boolean.valueOf(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getLeft() {
        return getLeft();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Boolean getRight() {
        return Boolean.valueOf(this.val$rhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getRight() {
        return getRight();
    }
}
