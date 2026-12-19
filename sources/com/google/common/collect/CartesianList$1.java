package com.google.common.collect;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class CartesianList$1 extends ImmutableList<Object> {
    final /* synthetic */ l this$0;
    final /* synthetic */ int val$index;

    CartesianList$1(l r1, int r2) {
        this.val$index = r2;
    }

    @Override // java.util.List
    public Object get(int r3) {
        com.google.common.base.o.n(r3, size());
        int r0 = l.b(null, this.val$index, r3);
        return ((List) l.a(null).get(r3)).get(r0);
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return l.a(null).size();
    }
}
