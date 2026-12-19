package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes10.dex */
class DiffBuilder$5 extends Diff<Character> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ b this$0;
    final /* synthetic */ char val$lhs;
    final /* synthetic */ char val$rhs;

    DiffBuilder$5(b r1, String r2, char r3, char r4) {
        this.val$lhs = r3;
        this.val$rhs = r4;
        super(r2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Character getLeft() {
        return Character.valueOf(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getLeft() {
        return getLeft();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Character getRight() {
        return Character.valueOf(this.val$rhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public /* bridge */ /* synthetic */ Object getRight() {
        return getRight();
    }
}
