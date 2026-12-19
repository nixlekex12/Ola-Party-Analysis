package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class vf extends tg implements Serializable {
    static final vf a = null;

    static {
        a = new vf();
    }

    private vf() {
    }

    public int a(Comparable r1, Comparable r2) {
        Preconditions.checkNotNull(r1);
        Preconditions.checkNotNull(r2);
        return r1.compareTo(r2);
    }

    @Override // com.applovin.impl.tg
    public tg c() {
        return si.a;
    }

    @Override // com.applovin.impl.tg, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object r1, Object r2) {
        return a((Comparable) r1, (Comparable) r2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
